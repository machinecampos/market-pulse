package com.machinecampos.marketpulse;

import java.time.Instant;

import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class RateCollector {

    private final RateStore rateStore;

    @Inject
    public RateCollector(RateStore rateStore) {
        this.rateStore = rateStore;
    }

    @Scheduled(every = "5m")
    void collect() {
        rateStore.refreshTimestamps(Instant.now());
    }
}
