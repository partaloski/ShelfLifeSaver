package com.partaloski.config.common;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

@ApplicationScoped
public class CommonInstanceConfigurator {

    @Produces
    public ObjectMapper getObjectMapper(){
        return new ObjectMapper();
    }
}
