package com.session02.ex05.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class WishResponse {

    private String message;

    private int remainingWishes;
}