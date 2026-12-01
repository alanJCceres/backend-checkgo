package com.acmsoft.checkgo.service;

import com.acmsoft.checkgo.dto.request.AttendanceRequestDTO;
import com.acmsoft.checkgo.dto.response.AttendanceResponseForUserDTO;
import com.acmsoft.checkgo.security.CustomUserDetails;

public interface IAttendanceService {
    AttendanceResponseForUserDTO saveAttendance(AttendanceRequestDTO attendanceRequestDTO, CustomUserDetails userDetails);
}
