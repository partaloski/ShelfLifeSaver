package com.partaloski.product.model;

import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.Builder;

@RegisterForReflection
@Builder
public record ProductWishlistRequestModel(String barcode, Integer quantity) {}
