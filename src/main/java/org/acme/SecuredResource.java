package org.acme;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import io.quarkus.security.Authenticated;

@Path("/secure")
public class SecuredResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Authenticated
    public String helloSecure() {
        return "Ви увійшли в систему!";
    }
}