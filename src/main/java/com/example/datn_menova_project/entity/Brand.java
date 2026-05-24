package com.example.datn_menova_project.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "brands")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Brand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_thuong_hieu", length = 255)
    private String tenThuongHieu;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(name = "mo_ta", length = 1000)
    private String moTa;
}
