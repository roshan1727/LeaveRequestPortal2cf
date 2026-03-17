# PLANNER_DOC

## CF Path Mapping Plan

{
  ".gitignore": ".gitignore",
  "mvnw": "mvnw",
  "mvnw.cmd": "mvnw.cmd",
  "pom.xml": "pom.xml",
  ".mvn/wrapper/maven-wrapper.properties": ".mvn/wrapper/maven-wrapper.properties",
  "src/main/java/com/example/application1/dao/EMFManager.java": "src/main/java/com/example/application1/dao/EMFManager.java",
  "src/main/java/com/example/application1/dao/PersonDAO.java": "src/main/java/com/example/application1/dao/PersonDAO.java",
  "src/main/java/com/example/application1/dto/ExceptionDto.java": "src/main/java/com/example/application1/dto/ExceptionDto.java",
  "src/main/java/com/example/application1/dto/UserDto.java": "src/main/java/com/example/application1/dto/UserDto.java",
  "src/main/java/com/example/application1/filter/ExceptionHandlerFilter.java": "src/main/java/com/example/application1/filter/ExceptionHandlerFilter.java",
  "src/main/java/com/example/application1/model/Person.java": "src/main/java/com/example/application1/model/Person.java",
  "src/main/java/com/example/application1/servlet/ImageServlet.java": "src/main/java/com/example/application1/servlet/ImageServlet.java",
  "src/main/java/com/example/application1/servlet/ManagementPageServlet.java": "src/main/java/com/example/application1/servlet/ManagementPageServlet.java",
  "src/main/java/com/example/application1/servlet/UserInfoServlet.java": "src/main/java/com/example/application1/servlet/UserInfoServlet.java",
  "src/main/webapp/WEB-INF/web.xml": "src/main/webapp/WEB-INF/web.xml",
  "__cf_adapt__manifest": "manifest.yml",
  "__cf_adapt__procfile": "Procfile",
  "__cf_adapt__mta": "mta.yaml"
}

## Migration Plan

[
  {
    "action": "copy",
    "planner": [
      {
        "summary": "The .gitignore file contains standard ignore patterns for build artifacts, IDE-specific files, and OS-specific files. These patterns are applicable for both SAP Neo and Cloud Foundry environments. No changes are required for migration, as the file does not reference any platform-specific paths or configurations. The ignore rules for Maven, IntelliJ IDEA, Eclipse, NetBeans, VS Code, and Mac OS remain relevant for Cloud Foundry development workflows. The file can be copied as-is to the target Cloud Foundry project. No transformation or adaptation is needed for this file."
      },
      {
        "dependencies": []
      }
    ],
    "file": ".gitignore",
    "target": ".gitignore"
  },
  {
    "action": "copy",
    "planner": [
      {
        "summary": "The mvnw file is the Maven Wrapper shell script used to invoke Maven builds in a platform-independent way. Its content is generic and does not reference any SAP Neo-specific paths, environment variables, or deployment mechanisms. The script is compatible with Cloud Foundry environments, as it simply ensures Maven is available and downloads the wrapper JAR if needed. No changes are required for Cloud Foundry migration. The file can be copied as-is to the target CF path. Ensure that the file retains executable permissions in the CF environment. No code or configuration modifications are necessary."
      },
      {
        "dependencies": [
          {
            "group": "org.apache.maven",
            "artifact": "maven-wrapper",
            "version": "latest",
            "reason": "Required for Maven Wrapper functionality to enable consistent Maven builds in Cloud Foundry."
          }
        ]
      }
    ],
    "file": "mvnw",
    "target": "mvnw"
  },
  {
    "action": "copy",
    "planner": [
      {
        "summary": "The mvnw.cmd file is a Windows batch script for Maven Wrapper, used to facilitate Maven builds without requiring Maven to be installed globally. The script checks for JAVA_HOME, downloads the Maven Wrapper JAR if missing, and launches Maven using the wrapper. No SAP Neo\u2013specific content or platform-dependent logic is present that would require modification for Cloud Foundry. The script is compatible with Cloud Foundry Java buildpacks, as CF supports Maven-based builds and Windows batch scripts for local development. No changes are needed to the script for migration. The file can be copied as-is to the target Cloud Foundry environment."
      },
      {
        "dependencies": [
          {
            "group": "org.apache.maven",
            "artifact": "maven-wrapper",
            "version": "latest",
            "reason": "Required for Maven Wrapper functionality as referenced by mvnw.cmd"
          },
          {
            "group": "jdk",
            "artifact": "java",
            "version": "17",
            "reason": "Cloud Foundry Java buildpack requires Java 17 for compatibility"
          }
        ]
      }
    ],
    "file": "mvnw.cmd",
    "target": "mvnw.cmd"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The pom.xml file requires several changes for migration from SAP Neo to Cloud Foundry. The Java version must be updated from 1.8 to 17, and the packaging should be reviewed for compatibility with Tomcat 10+ (Jakarta). All javax.* dependencies (such as javax.servlet-api and javax.persistence-api) must be replaced with their jakarta.* equivalents. The neo-java-web-api dependency should be removed, as it is not supported in Cloud Foundry. Consider adding the cf-tomcat-bom for Tomcat compatibility and Spring Boot dependencies if the application is to be modernized. The Maven WAR plugin configuration may need adjustment for Cloud Foundry deployment. Ensure the ngdbc driver is compatible with the target HANA database service. Update the build plugins and dependency versions as needed for Java 17 and Cloud Foundry. Review and update any other dependencies for compatibility with the new environment."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.servlet",
            "artifact": "jakarta.servlet-api",
            "version": "latest",
            "reason": "Required for Tomcat 10+ and Java 17; replaces javax.servlet-api."
          },
          {
            "group": "jakarta.persistence",
            "artifact": "jakarta.persistence-api",
            "version": "latest",
            "reason": "Required for JPA support in Java 17; replaces javax.persistence-api."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "cf-tomcat-bom",
            "version": "latest",
            "reason": "Ensures compatibility with Tomcat 10+ on Cloud Foundry."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-web",
            "version": "latest",
            "reason": "Recommended for modern Java web applications on Cloud Foundry."
          },
          {
            "group": "com.sap.cloud.db.jdbc",
            "artifact": "ngdbc",
            "version": "latest",
            "reason": "Required for SAP HANA database connectivity."
          },
          {
            "group": "org.eclipse.persistence",
            "artifact": "eclipselink",
            "version": "latest",
            "reason": "JPA implementation compatible with Jakarta APIs."
          },
          {
            "group": "org.apache.maven.plugins",
            "artifact": "maven-war-plugin",
            "version": "latest",
            "reason": "Required for WAR packaging and deployment."
          }
        ]
      }
    ],
    "file": "pom.xml",
    "target": "pom.xml"
  },
  {
    "action": "copy",
    "planner": [
      {
        "summary": "The file .mvn/wrapper/maven-wrapper.properties contains Maven wrapper configuration, specifying the Maven distribution and wrapper JAR URLs. For migration from SAP Neo to Cloud Foundry, no changes are required in this file. The Maven wrapper is fully compatible with Cloud Foundry environments and ensures consistent Maven builds. The URLs point to official Maven repositories, which are accessible from Cloud Foundry. The file should be copied as-is to the target CF path. No content transformation is needed, and the build process will continue to use the specified Maven version and wrapper JAR."
      },
      {
        "dependencies": [
          {
            "group": "org.apache.maven",
            "artifact": "apache-maven",
            "version": "3.8.5",
            "reason": "Ensures consistent Maven build environment as specified in the wrapper properties."
          },
          {
            "group": "org.apache.maven.wrapper",
            "artifact": "maven-wrapper",
            "version": "3.1.0",
            "reason": "Required for Maven wrapper functionality during build and deployment."
          }
        ]
      }
    ],
    "file": ".mvn/wrapper/maven-wrapper.properties",
    "target": ".mvn/wrapper/maven-wrapper.properties"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The file uses javax.persistence.* imports, which must be updated to jakarta.persistence.* for compatibility with Java 17 and Tomcat 10+ on Cloud Foundry. Update all references from javax.persistence to jakarta.persistence throughout the file. Ensure that the persistence unit name and configuration are compatible with the target environment. Review the EntityManagerFactory instantiation to confirm it works with the Jakarta Persistence API. Test singleton initialization and thread safety under the new API. Validate exception handling and error messages for any API changes. Rebuild and test the application after transformation to ensure correct behavior."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.persistence",
            "artifact": "jakarta.persistence-api",
            "version": "latest",
            "reason": "Required for replacing javax.persistence with jakarta.persistence in Cloud Foundry (Tomcat 10+)."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat-websocket",
            "version": "latest",
            "reason": "Ensures compatibility with Tomcat 10+ runtime on Cloud Foundry."
          },
          {
            "group": "org.cloudfoundry",
            "artifact": "cf-tomcat-bom",
            "version": "latest",
            "reason": "Provides managed dependencies for Tomcat 10+ on Cloud Foundry."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/dao/EMFManager.java",
    "target": "src/main/java/com/example/application1/dao/EMFManager.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The PersonDAO.java file uses javax.persistence APIs, which must be updated for Cloud Foundry compatibility. All imports from javax.persistence should be replaced with jakarta.persistence, as CF environments require Java 17+ and Tomcat 10+ (Jakarta EE). The EntityManager and transaction handling code should be reviewed to ensure compatibility with the Jakarta namespace. Additionally, verify that EMFManager is updated to use jakarta.persistence. Update Maven compiler properties to target Java 17. Ensure the Maven build is configured for Jakarta EE and Tomcat 10+. Test all DAO methods after migration to confirm correct behavior. Review exception handling for transaction rollback to ensure it works with Jakarta APIs. No business logic changes are needed, only namespace and dependency updates."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.persistence",
            "artifact": "jakarta.persistence-api",
            "version": "latest",
            "reason": "Required for replacing javax.persistence with jakarta.persistence for Jakarta EE compatibility."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat",
            "version": "10+",
            "reason": "Cloud Foundry uses Tomcat 10+ which requires Jakarta namespace."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-data-jpa",
            "version": "latest",
            "reason": "Recommended for JPA integration and transaction management in Cloud Foundry."
          },
          {
            "group": "org.cloudfoundry",
            "artifact": "cf-tomcat-bom",
            "version": "latest",
            "reason": "Ensures compatibility with Cloud Foundry Tomcat buildpack."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/dao/PersonDAO.java",
    "target": "src/main/java/com/example/application1/dao/PersonDAO.java"
  },
  {
    "action": "copy",
    "planner": [
      {
        "summary": "The file ExceptionDto.java is a simple Java DTO class containing a single String property with getter and setter methods. The code snippet does not reference any Java EE, servlet, or SAP Neo-specific APIs, nor does it use any javax.* imports. No changes are required for Cloud Foundry migration. The file can be copied as-is to the target Cloud Foundry project. Ensure that the overall project is updated for Java 17 and Jakarta EE if needed, but this file itself does not require modification. No package or import changes are necessary. The class remains compatible with the new environment. No refactoring or transformation is needed for this file."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.platform",
            "artifact": "jakarta.jakartaee-api",
            "version": "latest",
            "reason": "Ensures compatibility with Jakarta EE APIs if used elsewhere in the project."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat",
            "version": "10+",
            "reason": "Target runtime for Cloud Foundry deployment."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter",
            "version": "latest",
            "reason": "Recommended for modern Java web applications on Cloud Foundry."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/dto/ExceptionDto.java",
    "target": "src/main/java/com/example/application1/dto/ExceptionDto.java"
  },
  {
    "action": "copy",
    "planner": [
      {
        "summary": "The file UserDto.java is a simple Java DTO class containing only private fields, constructors, and getter/setter methods. There are no references to any platform-specific APIs, such as javax.* or jakarta.*, nor any SAP Neo-specific code. The package declaration and class structure are standard and compatible with Cloud Foundry. No code changes are required for migration. The file can be copied as-is to the Cloud Foundry environment."
      },
      {
        "dependencies": [
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat",
            "version": "10+",
            "reason": "Ensures compatibility with Cloud Foundry's Java buildpack and Jakarta EE."
          },
          {
            "group": "org.openjdk",
            "artifact": "jdk",
            "version": "17",
            "reason": "Aligns with Cloud Foundry's recommended Java version for builds and runtime."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/dto/UserDto.java",
    "target": "src/main/java/com/example/application1/dto/UserDto.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The ExceptionHandlerFilter.java file uses javax.servlet.* imports, which must be updated to jakarta.servlet.* for compatibility with Cloud Foundry's Java 17 and Tomcat 10+ environments. The class should be refactored to replace all javax references with jakarta equivalents. Ensure that the HttpFilter, HttpServletRequest, HttpServletResponse, and FilterChain imports and usages are updated accordingly. Review the ObjectMapper usage and exception handling logic for compatibility, but no changes are needed there. Update Maven compiler properties to target Java 17. Validate that the ExceptionDto and other dependencies are compatible with the new environment. Test the filter in the CF runtime to ensure proper error handling and JSON response formatting."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.servlet",
            "artifact": "jakarta.servlet-api",
            "version": "latest",
            "reason": "Required for servlet classes after migration from javax to jakarta namespace."
          },
          {
            "group": "com.fasterxml.jackson.core",
            "artifact": "jackson-databind",
            "version": "latest",
            "reason": "Used for JSON serialization of ExceptionDto."
          },
          {
            "group": "org.apache.httpcomponents",
            "artifact": "httpclient",
            "version": "latest",
            "reason": "Provides HttpStatus constants used in the filter."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat",
            "version": "10+",
            "reason": "Cloud Foundry uses Tomcat 10+ which requires jakarta namespace."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/filter/ExceptionHandlerFilter.java",
    "target": "src/main/java/com/example/application1/filter/ExceptionHandlerFilter.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The Person.java file uses javax.persistence annotations, which are not compatible with Java 17 and Tomcat 10+ on Cloud Foundry, as these require migration to jakarta.persistence. All import statements referencing javax.persistence must be updated to jakarta.persistence. The code should be reviewed for any other javax.* usages and replaced accordingly. Ensure that the Maven compiler properties are set to Java 17. Validate that the Entity, Table, Id, and GeneratedValue annotations function correctly after migration. Test the application after transformation to confirm persistence and entity mapping work as expected in the new environment."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.persistence",
            "artifact": "jakarta.persistence-api",
            "version": "latest",
            "reason": "Required for entity and persistence annotations compatible with Java 17 and Tomcat 10+."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat",
            "version": "10+",
            "reason": "Cloud Foundry Java buildpack uses Tomcat 10+, which requires jakarta namespace."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-data-jpa",
            "version": "latest",
            "reason": "Provides JPA support and integration for persistence layer."
          },
          {
            "group": "org.cloudfoundry",
            "artifact": "cf-tomcat-bom",
            "version": "latest",
            "reason": "Ensures compatibility with Cloud Foundry Tomcat runtime."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/model/Person.java",
    "target": "src/main/java/com/example/application1/model/Person.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The file uses SAP Neo-specific APIs such as com.sap.core.connectivity.api.authentication.AuthenticationHeader, AuthenticationHeaderProvider, and ConnectivityConfiguration, which are not available in Cloud Foundry. These must be replaced with the Cloud Foundry Destination and Connectivity service APIs. All javax.* imports (e.g., javax.servlet.*, javax.naming.*) must be migrated to their jakarta.* equivalents to be compatible with Tomcat 10+ and Java 17. The JNDI lookup for connectivity resources (InitialContext, ctx.lookup) must be refactored to use the Cloud Foundry environment variable/service binding approach. The servlet code should be reviewed for compatibility with the Spring Boot embedded servlet container, as direct servlet usage is discouraged in CF. Update Maven compiler properties to Java 17. Ensure the application reads destination configuration from VCAP_SERVICES and uses the SAP Java Connectivity libraries for CF. Update the build process to use Maven and include the cf-tomcat-bom and relevant SAP Cloud SDK dependencies."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.platform",
            "artifact": "jakarta.jakartaee-web-api",
            "version": "latest",
            "reason": "Required for servlet and JNDI APIs (replace javax.* with jakarta.*)."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-web",
            "version": "latest",
            "reason": "Recommended for servlet support and embedded Tomcat in Cloud Foundry."
          },
          {
            "group": "com.sap.cloud.sdk",
            "artifact": "sdk-connectivity",
            "version": "latest",
            "reason": "Provides Cloud Foundry-compatible destination and connectivity APIs."
          },
          {
            "group": "org.apache.httpcomponents.client5",
            "artifact": "httpclient5",
            "version": "latest",
            "reason": "HTTP client for outbound calls."
          },
          {
            "group": "org.slf4j",
            "artifact": "slf4j-api",
            "version": "latest",
            "reason": "Logging support."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat-embed-core",
            "version": "latest",
            "reason": "Embedded Tomcat for running servlets in CF."
          },
          {
            "group": "com.sap.cloud",
            "artifact": "cf-java-logging-support",
            "version": "latest",
            "reason": "Cloud Foundry logging integration."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/servlet/ImageServlet.java",
    "target": "src/main/java/com/example/application1/servlet/ImageServlet.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The servlet uses javax.* imports, which must be replaced with jakarta.* for compatibility with Tomcat 10+ and Java 17 in Cloud Foundry. All servlet-related classes (HttpServlet, HttpServletRequest, HttpServletResponse, Part, ServletException, MultipartConfig) need their package references updated. The servlet initialization uses JNDI lookups (InitialContext), which require adaptation since Cloud Foundry does not provide JNDI by default; consider using environment variables or Spring Boot configuration for resource injection. SAP Neo-specific APIs (com.sap.core.connectivity.api.*) must be replaced with SAP Cloud SDK equivalents or the Connectivity service in CF, and destination handling should be migrated to use the CF destination service. Logging via SLF4J remains valid. The Maven build must be updated to Java 17, and the web.xml configuration should be reviewed for servlet registration. Ensure multipart handling is compatible with Tomcat 10+. Test all HTTP client code for compatibility with the new runtime."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.servlet",
            "artifact": "jakarta.servlet-api",
            "version": "latest",
            "reason": "Required for servlet classes with jakarta.* namespace in Tomcat 10+."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat",
            "version": "10+",
            "reason": "Cloud Foundry Java buildpack uses Tomcat 10+; servlet code must be compatible."
          },
          {
            "group": "org.apache.httpcomponents",
            "artifact": "httpclient",
            "version": "latest",
            "reason": "Used for HTTP communication with external services."
          },
          {
            "group": "com.fasterxml.jackson.core",
            "artifact": "jackson-databind",
            "version": "latest",
            "reason": "Used for JSON serialization/deserialization."
          },
          {
            "group": "org.slf4j",
            "artifact": "slf4j-api",
            "version": "latest",
            "reason": "Logging framework used in the servlet."
          },
          {
            "group": "com.sap.cloud.sdk",
            "artifact": "cloud-sdk-connectivity",
            "version": "latest",
            "reason": "Required to replace SAP Neo connectivity APIs with Cloud Foundry equivalents."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/servlet/ManagementPageServlet.java",
    "target": "src/main/java/com/example/application1/servlet/ManagementPageServlet.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The servlet uses javax.servlet APIs, which must be migrated to jakarta.servlet for Cloud Foundry compatibility with Tomcat 10+. All import statements referencing javax.servlet.* should be updated to jakarta.servlet.*. Additionally, review the use of SAP-specific user management APIs (com.sap.security.um.*), as these are Neo platform services and may not be available in Cloud Foundry; consider replacing them with XSUAA or another user management mechanism. Ensure the servlet is registered correctly in web.xml or via annotations compatible with Tomcat 10+. Update Maven compiler settings to Java 17. Test the servlet thoroughly in the new environment to ensure authentication and user attribute retrieval work as expected."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.servlet",
            "artifact": "jakarta.servlet-api",
            "version": "5.0.0",
            "reason": "Required for Tomcat 10+ compatibility; replaces javax.servlet."
          },
          {
            "group": "com.fasterxml.jackson.core",
            "artifact": "jackson-databind",
            "version": "latest",
            "reason": "For JSON serialization of UserDto."
          },
          {
            "group": "org.slf4j",
            "artifact": "slf4j-api",
            "version": "latest",
            "reason": "For logging support."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat-catalina",
            "version": "10.0.0",
            "reason": "Servlet container for Cloud Foundry deployment."
          },
          {
            "group": "com.sap.cloud.security",
            "artifact": "java-security",
            "version": "latest",
            "reason": "To replace SAP Neo user management APIs with XSUAA or equivalent in Cloud Foundry."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/servlet/UserInfoServlet.java",
    "target": "src/main/java/com/example/application1/servlet/UserInfoServlet.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The web.xml file requires transformation for Cloud Foundry deployment. All servlet, filter, and resource references using javax.* must be updated to jakarta.* namespaces to be compatible with Tomcat 10+ and Java 17. Resource references for SAP-specific classes (e.g., com.sap.core.connectivity.api.*) must be replaced with Cloud Foundry service bindings, typically configured via environment variables or Spring Boot configuration. Security constraints and login-config should be migrated to Spring Security or equivalent mechanisms, as FORM authentication and role mappings are handled differently in Cloud Foundry. Remove or adapt any SAP Neo-specific resource references. Ensure servlet and filter class references are compatible with the new Jakarta EE APIs. Review and update all URL patterns and servlet mappings for compatibility. The deployment descriptor should be minimized, leveraging annotation-based configuration where possible."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.platform",
            "artifact": "jakarta.jakartaee-web-api",
            "version": "latest",
            "reason": "Required for Jakarta EE 10+ compatibility (replaces javax.* with jakarta.*)."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat-embed-core",
            "version": "latest",
            "reason": "Provides Tomcat 10+ runtime for Cloud Foundry deployment."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-web",
            "version": "latest",
            "reason": "Facilitates migration to annotation-based servlet/filter configuration and simplifies security integration."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-security",
            "version": "latest",
            "reason": "Required to implement authentication and authorization, replacing web.xml security constraints."
          },
          {
            "group": "org.cloudfoundry",
            "artifact": "cf-java-client",
            "version": "latest",
            "reason": "Enables integration with Cloud Foundry service bindings for database and connectivity resources."
          }
        ]
      }
    ],
    "file": "src/main/webapp/WEB-INF/web.xml",
    "target": "src/main/webapp/WEB-INF/web.xml"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The file '__cf_adapt__manifest' is a Neo-specific manifest placeholder and must be transformed into a valid Cloud Foundry 'manifest.yml'. This transformation involves creating a YAML file that defines the application name, memory allocation, buildpack (e.g., Java buildpack for Java apps), environment variables, and service bindings required for deployment on Cloud Foundry. The manifest should reflect the Java application's requirements, such as specifying the correct path to the JAR/WAR file, setting the appropriate Java version (Java 17), and including any necessary environment variables for database or service connectivity. Ensure the manifest aligns with Cloud Foundry conventions and the application's architecture. Review the application's dependencies and services to accurately declare them in the manifest. Validate the syntax and structure of the YAML file. Test the manifest with 'cf push' to ensure successful deployment."
      },
      {
        "dependencies": [
          {
            "group": "org.cloudfoundry",
            "artifact": "java-buildpack",
            "version": "latest",
            "reason": "Required to run Java applications on Cloud Foundry."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter",
            "version": "latest",
            "reason": "Recommended for Java application lifecycle management and dependency injection."
          },
          {
            "group": "jakarta.platform",
            "artifact": "jakarta.jakartaee-web-api",
            "version": "latest",
            "reason": "Ensures compatibility with Tomcat 10+ and Java 17 for web applications."
          }
        ]
      }
    ],
    "file": "__cf_adapt__manifest",
    "target": "manifest.yml"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The file '__cf_adapt__procfile' is a Neo-specific adaptation file and its content is not directly usable in Cloud Foundry. Since the code snippet is empty, the migration requires generating a new 'Procfile' in the target CF path. The 'Procfile' should specify the correct command to launch the Java application, typically using 'java -jar <your-app>.jar' or the appropriate Maven/Tomcat startup command. Ensure the Procfile is present at the root of the CF project. Review the build and deployment process to confirm the command matches the packaged artifact. No direct content migration is possible; manual creation and validation are required. Test the Procfile in a CF environment to ensure correct application startup. Update documentation to reflect the new startup process."
      },
      {
        "dependencies": [
          {
            "group": "org.cloudfoundry",
            "artifact": "cf-java-buildpack",
            "version": "latest",
            "reason": "Required for Java application deployment and Procfile support in Cloud Foundry."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat",
            "version": "10+",
            "reason": "Ensures compatibility with Java 17 and Jakarta EE for servlet-based applications."
          }
        ]
      }
    ],
    "file": "__cf_adapt__procfile",
    "target": "Procfile"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The file '__cf_adapt__mta' is a Neo-specific adaptation file and is being migrated to 'mta.yaml' for Cloud Foundry. Since the file snippet is empty, the migration requires generating or adapting a new 'mta.yaml' manifest suitable for Cloud Foundry deployment. This involves defining modules for Java and HTML5/UI5 applications, specifying buildpacks, services (such as xsuaa, destination, or HANA if used), and setting appropriate parameters for deployment. The structure and syntax must comply with Cloud Foundry MTA standards. Ensure all application modules, resources, and dependencies are correctly referenced. Remove any Neo-specific configuration or references. Validate the final 'mta.yaml' for syntax and completeness before deployment."
      },
      {
        "dependencies": [
          {
            "group": "org.cloudfoundry",
            "artifact": "multiapps",
            "version": "latest",
            "reason": "Required for building and deploying MTA archives on Cloud Foundry."
          },
          {
            "group": "com.sap.cloud",
            "artifact": "xsuaa",
            "version": "latest",
            "reason": "Needed if the application uses SAP Authorization and Trust Management service."
          },
          {
            "group": "com.sap.cloud",
            "artifact": "hana",
            "version": "latest",
            "reason": "Required if the application uses SAP HANA database services."
          }
        ]
      }
    ],
    "file": "__cf_adapt__mta",
    "target": "mta.yaml"
  }
]