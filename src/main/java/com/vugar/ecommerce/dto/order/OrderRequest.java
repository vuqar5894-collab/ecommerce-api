package com.vugar.ecommerce.dto.order;

import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {

    private List<OrderItemRequest> items;
}