package com.acmsoft.checkgo.service.Implement;

import com.acmsoft.checkgo.dto.request.AttendanceRequestDTO;
import com.acmsoft.checkgo.dto.response.AttendanceResponseForUserDTO;
import com.acmsoft.checkgo.entity.ArrivalLocation;
import com.acmsoft.checkgo.entity.Attendance;
import com.acmsoft.checkgo.entity.User;
import com.acmsoft.checkgo.exception.BadRequestException;
import com.acmsoft.checkgo.mapper.AttendanceMapper;
import com.acmsoft.checkgo.repository.AttendanceRepository;
import com.acmsoft.checkgo.security.CustomUserDetails;
import com.acmsoft.checkgo.service.FileStorageService;
import com.acmsoft.checkgo.service.IAttendanceService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.time.Instant;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AttendanceService implements IAttendanceService {
    private final AttendanceRepository attendanceRepository;
    private final ArrivalLocationService arrivalLocationService;
    private final ArrivalLocationUserService arrivalLocationUserService;
    private final UserService userService;
    private final AttendanceMapper attendanceMapper;
    private final GeometryFactory geometryFactory;
    private final FileStorageService fileStorageService;

    @Transactional
    public AttendanceResponseForUserDTO saveAttendance(AttendanceRequestDTO attendanceRequestDTO, CustomUserDetails userDetails){
        if(userDetails == null){
            throw new BadRequestException("No se puede listar los usuarios sin un access token o con un token expirado/invalido.");
        }

        User user = userService.findUserByPublicId(userDetails.getPublicId());
        ArrivalLocation arrivalLocation = arrivalLocationService.getArrivalLocation(attendanceRequestDTO.getArrivalLocationId());

        if (!arrivalLocationUserService.isUserAssignedToArrivalLocation(user, arrivalLocation)) {
            throw new BadRequestException("El usuario no está asignado a esta ubicación.");
        }

        double lat = attendanceRequestDTO.getLatitude();
        double lng = attendanceRequestDTO.getLongitude();

        Attendance attendance = attendanceMapper.toEntity(attendanceRequestDTO);
        attendance.setDifferentAndroidId(!Objects.equals(user.getAndroidId(), attendance.getAndroidId()));
        attendance.setUser(user);
        attendance.setArrivalLocation(arrivalLocation);
        attendance.setLocationCheck(geometryFactory.createPoint(new Coordinate(lng,lat)));
        attendance.setDateTimeServerCheck(Instant.now());

        String relativePath = fileStorageService.save(attendance.getDateTimeServerCheck(),attendanceRequestDTO.getPhoto(), "attendances/" + user.getPublicId());
        attendance.setPhotographyRoute(relativePath);

        try {
            Attendance saved = attendanceRepository.save(attendance);
            // Si la transacción falla en el commit, borramos el archivo huérfano
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCompletion(int status) {
                    if (status != STATUS_COMMITTED) {
                        fileStorageService.delete(relativePath);
                    }
                }
            });

            AttendanceResponseForUserDTO response = attendanceMapper.toUserDto(saved);
            response.setPhotoUrl(fileStorageService.buildUrl(saved.getPhotographyRoute()));
            return response;

        } catch (RuntimeException e) {
            fileStorageService.delete(relativePath);
            throw e;
        }
    }
}
