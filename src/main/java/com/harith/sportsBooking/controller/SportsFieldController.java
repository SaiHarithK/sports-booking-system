package com.harith.sportsBooking.controller;

import com.harith.sportsBooking.dto.request.CreateSportsFieldRequest;
import com.harith.sportsBooking.dto.response.SportsFieldResponse;
import com.harith.sportsBooking.entity.SportsField;
import com.harith.sportsBooking.service.SportsFieldService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fields")
public class SportsFieldController {
    private final SportsFieldService sportsFieldService;
    public SportsFieldController(SportsFieldService sportsFieldService) {
        this.sportsFieldService = sportsFieldService;
    }

    @PostMapping
    public SportsFieldResponse saveField(@Valid @RequestBody CreateSportsFieldRequest sportsField) {
        return sportsFieldService.saveField(sportsField);
    }

    @GetMapping
    public List<SportsFieldResponse> findAll() {
        return sportsFieldService.findAllSportsField();
    }

    @GetMapping("{id}")
    public SportsFieldResponse findById(@PathVariable Long id) {
        return sportsFieldService.findSportsFieldById(id);
    }

    @DeleteMapping("{id}")
    public void deleteById(@PathVariable Long id) {

        sportsFieldService.deleteSportsFieldById(id);
    }

}
