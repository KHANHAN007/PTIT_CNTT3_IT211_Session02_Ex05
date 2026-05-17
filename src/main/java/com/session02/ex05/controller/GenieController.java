package com.session02.ex05.controller;

import com.session02.ex05.dto.ItemWishRequest;
import com.session02.ex05.dto.StatusWishRequest;
import com.session02.ex05.dto.WishHistory;
import com.session02.ex05.dto.WishResponse;
import com.session02.ex05.service.GenieService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/genie")
public class GenieController {

    private final GenieService genieService;

    public GenieController(GenieService genieService) {
        this.genieService = genieService;
    }

    @PostMapping("/wishes/item")
    public ResponseEntity<WishResponse> createItemWish(
            @RequestBody ItemWishRequest request
    ) {
        WishResponse response = genieService.createItem(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/wishes/status")
    public ResponseEntity<WishResponse> changeStatusWish(
            @RequestBody StatusWishRequest request
    ) {
        WishResponse response = genieService.changeStatus(request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/wishes/lucky-message")
    public ResponseEntity<WishResponse> luckyMessageWish() {
        WishResponse response = genieService.luckyMessage();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/history")
    public ResponseEntity<java.util.List<WishHistory>> getHistory() {
        return new ResponseEntity<>(genieService.getHistory(), HttpStatus.OK);
    }
}