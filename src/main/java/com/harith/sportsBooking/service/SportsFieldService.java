package com.harith.sportsBooking.service;

import com.harith.sportsBooking.dto.request.CreateSportsFieldRequest;
import com.harith.sportsBooking.dto.response.SportsFieldResponse;
import com.harith.sportsBooking.entity.SportsField;
import com.harith.sportsBooking.exception.FieldNotFoundException;
import com.harith.sportsBooking.repository.SportsFieldRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SportsFieldService {

    private final SportsFieldRepository repository;


    public SportsFieldService(SportsFieldRepository repository) {
        this.repository = repository;
    }

    private SportsFieldResponse mapToResponse(SportsField field) {
        SportsFieldResponse response = new SportsFieldResponse();

        response.setId(field.getId());
        response.setName(field.getName());
        response.setCategory(field.getCategory());
        response.setLocation(field.getLocation());
        response.setPrice(field.getPrice());
        response.setIndoor(field.isIndoor());

        return response;
    }
    public SportsFieldResponse saveField(CreateSportsFieldRequest request) {
        SportsField field = new SportsField();

        field.setName(request.getName());
        field.setCategory(request.getCategory());
        field.setLocation(request.getLocation());
        field.setIndoor(request.getIndoor());
        field.setPrice(request.getPrice());
        SportsField savedField = repository.save(field);

        return mapToResponse(savedField);
    }

    public List<SportsFieldResponse> findAllSportsField() {
        List<SportsField> list = repository.findAll();
        List<SportsFieldResponse> sportsFieldResponseList = new ArrayList<>();
        for (SportsField sportsField : list) {
            sportsFieldResponseList.add(mapToResponse(sportsField));
        }
        return sportsFieldResponseList;
    }

    public SportsFieldResponse findSportsFieldById(Long id) {
       SportsField field = repository.findById(id)
                .orElseThrow(
                        () -> new FieldNotFoundException("Sports field not found")
                );
       return mapToResponse(field);
    }

    public void deleteSportsFieldById(Long id) {

        if (!repository.existsById(id)) {throw new FieldNotFoundException("Sports field not found");}
        repository.deleteById(id);
    }
}