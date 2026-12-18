package com.basha.parceltrack;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
@RequiredArgsConstructor
public class ShipmentService {

    private final ShipmentRepository repository;

    @Transactional
    public Shipment book(String receiverName, String address){
        return repository.save(new Shipment(receiverName, address));
    }

    public Shipment find(String trackingNumber){
        return repository.findByTrackingNumber(trackingNumber).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Parcel not found"));
    }

    @Transactional
    public Shipment updateStatus(String trackingNumber, Status next){
            Shipment shipment=find(trackingNumber);
            shipment.moveTo(next);
            return repository.save(shipment);
    }


}
