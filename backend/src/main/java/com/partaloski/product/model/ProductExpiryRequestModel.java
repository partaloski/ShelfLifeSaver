package com.partaloski.product.model;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.time.LocalDate;

@RegisterForReflection
public record ProductExpiryRequestModel(String barcode, LocalDate expiryDate) {
}
