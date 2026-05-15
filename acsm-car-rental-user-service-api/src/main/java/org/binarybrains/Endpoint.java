package org.binarybrains;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/Login")
public class Endpoint {

    @GET
    public String login() {
        return "Hola bienvenido al Login de Acsm car rental App";
    }
}