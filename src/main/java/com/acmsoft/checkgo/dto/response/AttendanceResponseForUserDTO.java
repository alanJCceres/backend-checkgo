package com.acmsoft.checkgo.dto.response;

import com.acmsoft.checkgo.enums.AttendanceType;
import com.acmsoft.checkgo.enums.Day;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceResponseForUserDTO {
    private UUID publicId;
    private Day day;
    private AttendanceType attendanceType;
    private Instant dateTimeServerCheck;
    private Instant dateTimePhoneCheck;
    private Double latitude;
    private Double longitude;
    private String address;
    private String androidId;
    private boolean differentAndroidId;
    private String phoneTimeZone;
    private String photoUrl;
    private UUID publicIdArrivalLocation;
    private String nameArrivalLocation;
}
