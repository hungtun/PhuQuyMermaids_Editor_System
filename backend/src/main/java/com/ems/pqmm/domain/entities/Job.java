package com.ems.pqmm.domain.entities;

import com.ems.pqmm.domain.enums.JobPriority;
import com.ems.pqmm.domain.enums.JobStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job extends BaseEntity {

    @Column(name = "customer_name", nullable = false, length = 150)
    private String customerName;

    @Column(name = "shoot_date", nullable = false)
    private LocalDate shootDate;

    @Column(nullable = false)
    private Instant deadline;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobStatus status = JobStatus.NEW;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobPriority priority = JobPriority.FLEXIBLE;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_editor_id")
    private User assignedEditor;

    @Column(name = "claimed_at")
    private Instant claimedAt;

    @Column(name = "started_editing_at")
    private Instant startedEditingAt;

    @Column(name = "completed_at")
    private Instant completedAt;

    @Column(name = "revision_count", nullable = false)
    private Integer revisionCount = 0;

    @Column(name = "progress_percentage", nullable = false)
    private Integer progressPercentage = 0;

    @Column(name = "drive_folder_id", length = 255)
    private String driveFolderId;

    @Column(name = "drive_folder_url", length = 1024)
    private String driveFolderUrl;

    @Column(name = "exported_video_url", length = 1024)
    private String exportedVideoUrl;
}
