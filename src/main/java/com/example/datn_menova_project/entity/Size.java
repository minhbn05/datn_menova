package com.example.datn_menova_project.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "sizes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Size {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ma_size", length = 20)
    private String maSize;

    @Column(name = "vong_nguc_cm", precision = 5, scale = 2)
    private BigDecimal vongNgucCm;

    @Column(name = "vai_cm", precision = 5, scale = 2)
    private BigDecimal vaiCm;

    @Column(name = "mo_ta", length = 255)
    private String moTa;
}
