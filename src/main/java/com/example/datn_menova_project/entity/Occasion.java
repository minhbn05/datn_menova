package com.example.datn_menova_project.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "occasions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Occasion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ma_occasion", length = 50)
    private String maOccasion;

    @Column(name = "ten_occasion", length = 100)
    private String tenOccasion;

    @Column(name = "mo_ta", length = 500)
    private String moTa;
}
