package com.dz.campus_product_backend.entity;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class Interaction {
    private String id;
    private String user_id;
    private String product_id;
    private String type;
    private String datetime;
}
