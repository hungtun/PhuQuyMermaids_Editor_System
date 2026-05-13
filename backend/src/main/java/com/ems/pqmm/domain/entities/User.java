package com.ems.pqmm.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity {

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(name = "avatar_url")
    private String avatarUrl;

    @Column(nullable = false)
    private boolean active = true;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "user_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    @Column(name = "total_jobs", nullable = false)
    private Integer totalJobs = 0;

    @Column(name = "on_time_count", nullable = false)
    private Integer onTimeCount = 0;

    @Column(name = "overdue_count", nullable = false)
    private Integer overdueCount = 0;

    @Column(name = "rescue_jobs_count", nullable = false)
    private Integer rescueJobsCount = 0;

    @Column(name = "total_edit_seconds", nullable = false)
    private Long totalEditSeconds = 0L;

    @Column(name = "total_revisions", nullable = false)
    private Integer totalRevisions = 0;

    @OneToMany(mappedBy = "assignedEditor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Job> assignedJobs = new ArrayList<>();

    public List<String> getRoleNames() {
        return roles.stream().map(Role::getName).toList();
    }
}
