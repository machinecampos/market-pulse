package com.machinecampos.marketpulse;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/rates")
@Produces(MediaType.APPLICATION_JSON)
public class RateResource {

    private final RateStore rateStore;

    @Inject
    public RateResource(RateStore rateStore) {
        this.rateStore = rateStore;
    }

    @GET
    public List<Rate> list() {
        return List.copyOf(rateStore.all());
    }
}
