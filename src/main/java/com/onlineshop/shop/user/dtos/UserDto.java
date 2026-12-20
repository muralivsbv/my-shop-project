package com.onlineshop.shop.user.dtos;


import com.onlineshop.shop.cartAndCheckout.dtos.CartRequestDto;
import com.onlineshop.shop.order.dtos.OrderDto;
import lombok.Data;

import java.util.List;

/**
 * Represents user details returned by the API, including associated orders and cart.
 */
@Data
public class UserDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private List<OrderDto> orders;
    private CartRequestDto cart;
}
