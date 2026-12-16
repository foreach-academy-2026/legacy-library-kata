package com.legacylibrary.service;

import org.springframework.stereotype.Service;

import java.util.function.DoubleSupplier;

@Service
public class FineService {
    private static final double FINE_AMOUNT = 5.0;

    private final DoubleSupplier randomDraw;

    public FineService() {
        this(Math::random);
    }

    /** DIP : le hasard est injecté, un test peut donc le contrôler. */
    public FineService(DoubleSupplier randomDraw) {
        this.randomDraw = randomDraw;
    }

    public double computeFine() {
        return randomDraw.getAsDouble() > 0.5 ? 0.0 : FINE_AMOUNT;
    }
}
