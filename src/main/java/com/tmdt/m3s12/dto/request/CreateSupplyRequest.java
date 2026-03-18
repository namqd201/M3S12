package com.tmdt.m3s12.dto.request;

import lombok.Data;

@Data
public class CreateSupplyRequest {
    private String name;
    private String specification;
    private String provider;
}