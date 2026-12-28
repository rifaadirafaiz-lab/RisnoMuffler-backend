package com.risnomuffler.backend.catalog.domain;

import java.math.BigDecimal;

public record Product(int id, String name, String type, BigDecimal price, int stock) {
}
