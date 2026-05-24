package com.example.datn_menova_project.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "recommendation_rules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecommendationRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "occasion_id")
    private Occasion occasion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mau_uu_tien_id")
    private Color mauUuTien;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "form_uu_tien_id")
    private ShirtForm formUuTien;

    @Column(name = "diem_toi_thieu")
    private Integer diemToiThieu;

    @Column(name = "muc_do_uu_tien")
    private Integer mucDoUuTien;

    @Column(name = "mo_ta", length = 1000)
    private String moTa;
}
