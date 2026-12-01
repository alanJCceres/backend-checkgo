package com.acmsoft.checkgo.controller;

import com.acmsoft.checkgo.dto.request.AttendanceRequestDTO;
import com.acmsoft.checkgo.dto.response.ArrivalLocationResponseForUserDTO;
import com.acmsoft.checkgo.dto.response.AttendanceResponseForUserDTO;
import com.acmsoft.checkgo.security.CustomUserDetails;
import com.acmsoft.checkgo.service.Implement.ArrivalLocationService;
import com.acmsoft.checkgo.service.Implement.AttendanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {
    private final ArrivalLocationService arrivalLocationService;
    private final AttendanceService attendanceService;

    @GetMapping("/arrivalLocation")
    public ResponseEntity<List<ArrivalLocationResponseForUserDTO>> getAllArrivalLocations(@AuthenticationPrincipal CustomUserDetails userDetails){
        return ResponseEntity.ok(arrivalLocationService.getAllArrivalLocationForUser(userDetails));
    }
    @PostMapping(value = "/attendance", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AttendanceResponseForUserDTO> createAttendance(@Valid @ModelAttribute AttendanceRequestDTO attendanceRequestDTO,
                                                                         UriComponentsBuilder uriBuilder,
                                                                         @AuthenticationPrincipal CustomUserDetails userDetails){

        AttendanceResponseForUserDTO response = attendanceService.saveAttendance(attendanceRequestDTO,userDetails);
        URI uri = uriBuilder.path("/api/v1/user/attendance/{id}").buildAndExpand(response.getPublicId()).toUri();
        return ResponseEntity.created(uri).body(response);
    }
}
