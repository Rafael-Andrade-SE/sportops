package com.sportops.lineup.domain;

import com.sportops.athlete.domain.Athlete;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "lineup")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lineup {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(name = "match_date", nullable = false)
    private LocalDateTime matchDate;

    @Column(length = 100)
    private String opponent;

    @Column(length = 150)
    private String location;

    @ManyToMany
    @JoinTable(
            name = "lineup_athlete",
            joinColumns = @JoinColumn(name = "lineup_id"),
            inverseJoinColumns = @JoinColumn(name = "athlete_id")
    )
    @Builder.Default
    private Set<Athlete> athletes = new HashSet<>();

    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}