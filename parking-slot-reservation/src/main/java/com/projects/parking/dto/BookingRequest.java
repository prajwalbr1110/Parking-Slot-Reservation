package com.projects.parking.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingRequest {
    private Long slotId;
    private String vehicleNumber;
    private String driverName;
}
