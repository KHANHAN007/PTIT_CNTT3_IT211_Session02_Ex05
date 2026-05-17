package com.session02.ex05.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class WishHistory {

    private String wishType;

    private String content;

    private String result;

    private String status;

    private LocalDateTime createdAt;
}