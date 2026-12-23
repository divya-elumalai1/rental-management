package com.rentalmanagement.house;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/houses")
public class HouseController {
    private final HouseService houseService;

    public HouseController(HouseService houseService) {
        this.houseService = houseService;
    }

    @GetMapping
    public List<HouseResponse> findAll() {
        return houseService.findAll();
    }

    @GetMapping("/{id}")
    public HouseResponse findById(@PathVariable Long id) {
        return houseService.findById(id);
    }
}
