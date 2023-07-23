package com.partaloski.product.model;

import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.Builder;

import java.time.LocalDate;

@RegisterForReflection
@Builder
public record ProductExpiryRequestModel(String barcode, LocalDate expiryDate) {
}
