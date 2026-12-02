package com.acmsoft.checkgo.mapper;

import com.acmsoft.checkgo.dto.request.AttendanceRequestDTO;
import com.acmsoft.checkgo.dto.response.AttendanceResponseForUserDTO;
import com.acmsoft.checkgo.entity.Attendance;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface AttendanceMapper {
    @Mapping(target = "day", source = "attendanceRequestDTO.day")
    @Mapping(target = "attendanceType", source = "attendanceRequestDTO.attendanceType")
    @Mapping(target = "address", source = "attendanceRequestDTO.address")
    @Mapping(target = "androidId", source = "attendanceRequestDTO.androidId")
    @Mapping(target = "dateTimePhoneCheck", source = "attendanceRequestDTO.dateTimePhoneCheck")
    @Mapping(target = "phoneTimeZone", source = "attendanceRequestDTO.phoneTimeZone")
    @Mapping(target = "attendanceId", ignore = true) //
    @Mapping(target = "publicId", ignore = true) //
    @Mapping(target = "user", ignore = true)//
    @Mapping(target = "arrivalLocation", ignore = true)//
    @Mapping(target = "dateTimeServerCheck", ignore = true)
    @Mapping(target = "locationCheck", ignore = true)//
    @Mapping(target = "photographyRoute", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "differentAndroidId", ignore = true)
    Attendance toEntity(AttendanceRequestDTO attendanceRequestDTO);

    @Mapping(target = "publicId", source = "attendance.publicId")
    @Mapping(target = "day", source = "attendance.day")
    @Mapping(target = "attendanceType", source = "attendance.attendanceType")
    @Mapping(target = "dateTimeServerCheck", source = "attendance.dateTimeServerCheck")
    @Mapping(target = "dateTimePhoneCheck", source = "attendance.dateTimePhoneCheck")
    @Mapping(target = "latitude", expression = "java(attendance.getLocationCheck().getY())")
    @Mapping(target = "longitude", expression = "java(attendance.getLocationCheck().getX())")
    @Mapping(target = "address", source = "attendance.address")
    @Mapping(target = "androidId", source = "attendance.androidId")
    @Mapping(target = "differentAndroidId", source = "attendance.differentAndroidId")
    @Mapping(target = "phoneTimeZone", source = "attendance.phoneTimeZone")
    @Mapping(target = "publicIdArrivalLocation", source = "attendance.arrivalLocation.publicId")
    @Mapping(target = "nameArrivalLocation", source = "attendance.arrivalLocation.locationName")
    @Mapping(target = "photoUrl", ignore = true)
    AttendanceResponseForUserDTO toUserDto(Attendance attendance);
}
