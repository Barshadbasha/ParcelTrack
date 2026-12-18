package com.basha.parceltrack;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ShipmentController {

    public record NewShipment(@NotBlank String receiverName, @NotBlank String address){}
    public record StatusChange(@NotNull Status status){}
    public record Tracking(String trackingNumber, Status status, List<StatusEvent> history){}

    private final ShipmentService service;

    @PostMapping("/shipments")
    @ResponseStatus(HttpStatus.CREATED)
    public Shipment book(@Valid @RequestBody NewShipment body){
        return service.book(body.receiverName(), body.address());

    }

    @PatchMapping("/shipments/{number}/status")
    public Shipment updateStatus(@PathVariable String number, @Valid @RequestBody StatusChange body){
        return service.updateStatus(number,body.status());

    }

    @GetMapping("/track/{number}")
    public Tracking track(@PathVariable String number){
        Shipment s=service.find(number);
        return new Tracking(s.getTrackingNumber(), s.getStatus(), s.getHistory());

    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> invalidMove(IllegalStateException e) {
        return Map.of("error", e.getMessage());
    }

}
