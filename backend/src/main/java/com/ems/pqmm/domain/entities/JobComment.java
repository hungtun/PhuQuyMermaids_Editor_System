package com.ems.pqmm.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "job_comments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobComment extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @Column(name = "video_timestamp", length = 10)
    private String videoTimestamp;

    @Column(name = "comment_text", nullable = false, columnDefinition = "TEXT")
    private String commentText;

    @Column(name = "is_resolved", nullable = false)
    private Boolean isResolved = false;
}
