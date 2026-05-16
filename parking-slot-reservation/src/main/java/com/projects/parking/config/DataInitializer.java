package com.projects.parking.config;

import com.projects.parking.entity.ParkingSlot;
import com.projects.parking.entity.SlotStatus;
import com.projects.parking.repository.ParkingSlotRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final ParkingSlotRepository parkingSlotRepository;

    @Override
    public void run(String... args) {
        if (parkingSlotRepository.count() == 0) {
            List<ParkingSlot> slots = new ArrayList<>();

            for (int i = 1; i <= 10; i++) {
                slots.add(ParkingSlot.builder()
                        .slotNumber("CAR-" + String.format("%02d", i))
                        .status(SlotStatus.AVAILABLE)
                        .slotType("CAR")
                        .build());
            }
            for (int i = 1; i <= 5; i++) {
                slots.add(ParkingSlot.builder()
                        .slotNumber("BIKE-" + String.format("%02d", i))
                        .status(SlotStatus.AVAILABLE)
                        .slotType("BIKE")
                        .build());
            }
            for (int i = 1; i <= 3; i++) {
                slots.add(ParkingSlot.builder()
                        .slotNumber("TRUCK-" + String.format("%02d", i))
                        .status(SlotStatus.AVAILABLE)
                        .slotType("TRUCK")
                        .build());
            }

            parkingSlotRepository.saveAll(slots);
            log.info("Seeded {} parking slots successfully", slots.size());
        }
    }
}
