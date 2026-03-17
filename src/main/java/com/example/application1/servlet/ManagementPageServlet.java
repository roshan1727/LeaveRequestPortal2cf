package com.example.application1.servlet;

import com.example.application1.dao.PersonDAO;
import com.example.application1.model.Person;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sap.cloud.sdk.cloudplatform.connectivity.DestinationAccessor;
import com.sap.cloud.sdk.cloudplatform.connectivity.HttpDestination;
import com.sap.cloud.sdk.cloudplatform.connectivity.exception.DestinationNotFoundException;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.impl.client.BasicResponseHandler;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@MultipartConfig
public class ManagementPageServlet extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(ManagementPageServlet.class);
    private static final String DESTINATION_NAME = "application2-destination";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PersonDAO personDAO = new PersonDAO();
        List<Person> personnel = personDAO.findAll();

        String personnelJson = new ObjectMapper().writeValueAsString(personnel);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().print(personnelJson);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            doDelete(request, response);
            return;
        }

        String fname = request.getParameter("fname");
        String lname = request.getParameter("lname");

        Person person = new Person();
        person.setFirstName(fname);
        person.setLastName(lname);

        Part file = null;
        try {
            file = request.getPart("file");
        } catch (Exception e) {
            LOGGER.warn("No file part found: {}", e.getMessage());
        }

        if (file != null && file.getSize() > 0) {
            HttpDestination destination;
            try {
                destination = DestinationAccessor.getDestination(DESTINATION_NAME).asHttp();
            } catch (DestinationNotFoundException e) {
                String message = "Destination to application2 not found.";
                LOGGER.error(message);
                throw new ServletException(message);
            }

            String requestUrl = destination.getUri().toString() + "/api/documents";

            try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
                URIBuilder builder = new URIBuilder(requestUrl);
                builder.setParameter("caller", "external");
                builder.setParameter("fileName", file.getSubmittedFileName());
                URI uri = builder.build();

                HttpPost httpPost = new HttpPost(uri);
                // If destination requires authentication, set headers here
                // Example: httpPost.setHeader("Authorization", "Bearer " + token);

                HttpEntity httpEntity = MultipartEntityBuilder.create()
                        .addBinaryBody("file", file.getInputStream(), file.getContentType(), file.getSubmittedFileName())
                        .build();
                httpPost.setEntity(httpEntity);

                String documentId = httpClient.execute(httpPost, new BasicResponseHandler()).replaceAll("^\"|\\n$", "");
                person.setImageId(documentId);
            } catch (IOException | URISyntaxException e) {
                LOGGER.error("Can't establish connection with Document Storage application: {}", e.getMessage(), e);
            }
        }

        PersonDAO personDAO = new PersonDAO();
        personDAO.save(person);
        response.setStatus(HttpServletResponse.SC_CREATED);
        response.getWriter().println("Person saved successfully.");
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String personId = request.getParameter("personId");
        if (personId == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("Missing personId parameter.");
            return;
        }
        long id;
        try {
            id = Long.parseLong(personId);
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("Invalid personId parameter.");
            return;
        }
        PersonDAO personDAO = new PersonDAO();
        Person person = personDAO.findById(id);
        if (person == null) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().println("Person not found.");
            return;
        }
        String imageId = person.getImageId();

        if (imageId != null) {
            HttpDestination destination;
            try {
                destination = DestinationAccessor.getDestination(DESTINATION_NAME).asHttp();
            } catch (DestinationNotFoundException e) {
                String message = "Destination to application2 not found.";
                LOGGER.error(message);
                throw new ServletException(message);
            }

            String requestUrl = destination.getUri().toString() + "/api/documents";

            try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
                URIBuilder builder = new URIBuilder(requestUrl);
                builder.setParameter("action", "delete");
                builder.setParameter("caller", "external");
                builder.setParameter("documentId", imageId);
                URI uri = builder.build();

                HttpPost httpPost = new HttpPost(uri);
                // If destination requires authentication, set headers here
                // Example: httpPost.setHeader("Authorization", "Bearer " + token);

                httpClient.execute(httpPost, new BasicResponseHandler());
            } catch (IOException | URISyntaxException e) {
                LOGGER.error("Can't establish connection with Document Storage application: {}", e.getMessage(), e);
            }
        }

        personDAO.delete(id);
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}