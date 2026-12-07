package com.api.grade_manager.entity;

import com.api.grade_manager.enums.Plan;
import com.api.grade_manager.enums.PlanStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "subscription")
public class SubscriptionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Plan plan;

    private OffsetDateTime startDate;

    private OffsetDateTime endDate;

    @Enumerated(EnumType.STRING)
    private PlanStatus status;

    private Boolean autoRenew;

    @Enumerated(EnumType.STRING)
    private Plan scheduledPlan;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

}
