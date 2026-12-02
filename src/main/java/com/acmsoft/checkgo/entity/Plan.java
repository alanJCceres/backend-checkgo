package com.acmsoft.checkgo.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.util.UUID;

@Entity
@Table(name = "plan")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Plan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "plan_id")
    private Long planId;
    @Column(name = "public_id", insertable = false, updatable = false)
    @Generated(event = EventType.INSERT)
    private UUID publicId;
    @Column(name = "name_plan")
    private String namePlan;
    @Column(name = "max_users")
    private int maxUsers;
}
