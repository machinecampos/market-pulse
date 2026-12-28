package com.machinecampos.marketpulse;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RateStore {

    private final Map<String, Rate> rates = new ConcurrentHashMap<>();

    public RateStore() {
        seed("USD/BRL", "US Dollar to Brazilian Real", new BigDecimal("5.43"));
        seed("EUR/BRL", "Euro to Brazilian Real", new BigDecimal("5.89"));
        seed("BTC/USD", "Bitcoin to US Dollar", new BigDecimal("67250.00"));
        seed("GBP/USD", "British Pound to US Dollar", new BigDecimal("1.27"));
    }

    public Collection<Rate> all() {
        return rates.values().stream()
                .sorted(Comparator.comparing(Rate::symbol))
                .toList();
    }

    public void refreshTimestamps(Instant collectedAt) {
        rates.replaceAll((symbol, rate) ->
                new Rate(rate.symbol(), rate.name(), rate.value(), collectedAt, rate.sample()));
    }

    private void seed(String symbol, String name, BigDecimal value) {
        rates.put(symbol, new Rate(symbol, name, value, Instant.now(), true));
    }
}
