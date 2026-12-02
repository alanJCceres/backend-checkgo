package com.acmsoft.checkgo.entity;

import com.acmsoft.checkgo.enums.Rol;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.generator.EventType;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@DynamicUpdate //esta notacion hace que se generen consultas sql segun lo que se envie para modificar
@Table(name = "\"user\"")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;
    @Column(name = "public_id", insertable = false, updatable = false)
    @Generated(event = EventType.INSERT)
    private UUID publicId;
    @Column(name= "fullname", nullable = false)
    private String fullname;
    @Column(name= "user_name", unique = true, nullable = false)
    private String userName;
    @Column(name= "email", unique = true, nullable = true)
    private String email;
    @Column(name= "user_password", nullable = false)
    private String userPassword;
    @Enumerated(EnumType.STRING)
    @Column(name= "rol", nullable = false)
    private Rol rol;
    @Column(name= "active", nullable = false)
    private boolean active;
    @Column(name= "android_id", unique = true, nullable = true)
    private String androidId;
    @Column(name= "first_time_login", nullable = false)
    private boolean firstTimeLogin;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by", nullable = true)
    private User updatedBy;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "super_admin_id", nullable = true)
    private User superAdmin;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_id", nullable = true)
    private Plan plan;
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
