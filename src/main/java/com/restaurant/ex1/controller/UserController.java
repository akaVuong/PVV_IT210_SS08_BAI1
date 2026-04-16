package com.restaurant.ex1.controller;

import com.restaurant.ex1.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<?> update(
            @RequestParam String receiverName,
            @RequestParam String detailedAddress) {

        if (receiverName == null || receiverName.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Tên người nhận không được để trống");
        }

        if (detailedAddress == null || detailedAddress.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Địa chỉ không được để trống");
        }

        return ResponseEntity.ok("Cập nhật thành công!");
    }
}