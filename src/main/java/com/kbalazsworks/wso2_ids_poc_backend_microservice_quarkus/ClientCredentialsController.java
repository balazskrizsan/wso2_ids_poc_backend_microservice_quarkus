package com.kbalazsworks.wso2_ids_poc_backend_microservice_quarkus;

import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Path("/client-credentials")
public class ClientCredentialsController
{
    @Inject
    SecurityIdentity identity;

    @GET
    @RolesAllowed("read")
    public String clientCredentialsAction()
    {
        log.info("/client-credentials called");
        log.info("Principal: {}", identity.getPrincipal().getName());
        log.info("Roles: {}", identity.getRoles());
        log.info("Credentials: {}", identity.getCredentials());
        log.info("Attributes: {}", identity.getAttributes());

        return "Quarkus OK";
    }
}
