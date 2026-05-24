package com.example.datn_menova_project.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "style_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StyleProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @Column(name = "mau_yeu_thich", length = 100)
    private String mauYeuThich;

    @Column(name = "form_yeu_thich", length = 100)
    private String formYeuThich;

    @Column(name = "phong_cach_yeu_thich", length = 100)
    private String phongCachYeuThich;

    @Column(name = "occasion_yeu_thich", length = 100)
    private String occasionYeuThich;

    @Column(name = "muc_ngan_sach", length = 50)
    private String mucNganSach;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
