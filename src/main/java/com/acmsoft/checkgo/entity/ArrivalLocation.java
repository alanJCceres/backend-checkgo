package com.acmsoft.checkgo.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.Generated;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.generator.EventType;
import org.locationtech.jts.geom.Point;

@Entity
@Table(name = "arrival_location")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArrivalLocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "location_id")
    private Long locationId;
    @Column(name = "public_id", insertable = false, updatable = false)
    @Generated(event = EventType.INSERT)
    private UUID publicId;
    @Column(name= "location_name", nullable = false)
    private String locationName;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "createdBy", nullable = false)
    private User createdBy;
    @Column(name= "address")
    private String address;
    @Column(name="location",columnDefinition = "geography(Point,4326)")
    private Point location;
    @Column(name= "active", nullable = false)
    private boolean active;
    @Column(name= "arrival_only", nullable = false)
    private boolean arrivalOnly;
    @Column(name= "exit_only", nullable = false)
    private boolean exitOnly;
    @Column(name= "arrival_and_departure", nullable = false)
    private boolean arrivalAndDeparture;
    @Column(name= "tolerance_minutes", nullable = false)
    private int toleranceMinutes;
    @Column(name= "radio_aceptable_meters", nullable = false)
    private int radioAceptableMeters;
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
