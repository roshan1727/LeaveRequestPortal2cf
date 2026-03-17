package com.example.application1.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Singleton manager for EntityManagerFactory in Jakarta Persistence (CF/Tomcat 10+).
 * Ensures thread-safe lazy initialization and provides EntityManager instances.
 */
public class EMFManager {

    private static volatile EMFManager instance;
    private final EntityManagerFactory entityManagerFactory;

    private EMFManager() {
        // The persistence unit name must match the one defined in persistence.xml
        entityManagerFactory = Persistence.createEntityManagerFactory("application1");
    }

    /**
     * Returns the singleton instance of EMFManager.
     * Uses double-checked locking for thread safety.
     */
    public static EMFManager getInstance() {
        if (instance == null) {
            synchronized (EMFManager.class) {
                if (instance == null) {
                    instance = new EMFManager();
                }
            }
        }
        return instance;
    }

    /**
     * Provides a new EntityManager instance from the factory.
     * Throws RuntimeException if the factory is not initialized.
     */
    public EntityManager getEntityManager() {
        if (entityManagerFactory == null) {
            throw new IllegalStateException("EntityManagerFactory is not initialized.");
        }
        return entityManagerFactory.createEntityManager();
    }
}