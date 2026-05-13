CREATE DATABASE IF NOT EXISTS vems_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE vems_db;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    role ENUM('ADMIN', 'QA', 'EDITOR') NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    total_jobs INT DEFAULT 0,
    on_time_count INT DEFAULT 0,
    overdue_count INT DEFAULT 0,
    rescue_jobs_count INT DEFAULT 0,
    total_edit_seconds BIGINT DEFAULT 0,
    total_revisions INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_role_active (role, is_active)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS jobs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(150) NOT NULL,
    shoot_date DATE NOT NULL,
    deadline TIMESTAMP NOT NULL,
    status ENUM('NEW', 'CLAIMED', 'EDITING', 'CHECKING', 'REVISION', 'DENOISE', 'UPLOADED', 'DONE') DEFAULT 'NEW',
    priority ENUM('OVERDUE', 'URGENT', 'NORMAL', 'FLEXIBLE') NOT NULL,
    assigned_editor_id BIGINT NULL,
    claimed_at TIMESTAMP NULL,
    started_editing_at TIMESTAMP NULL,
    completed_at TIMESTAMP NULL,
    revision_count INT DEFAULT 0,
    progress_percentage TINYINT DEFAULT 0,
    drive_folder_id VARCHAR(255) NULL,
    drive_folder_url VARCHAR(1024) NULL,
    exported_video_url VARCHAR(1024) NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_jobs_editor FOREIGN KEY (assigned_editor_id) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_status_priority (status, priority),
    INDEX idx_deadline (deadline),
    INDEX idx_editor_status (assigned_editor_id, status)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS revisions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    job_id BIGINT NOT NULL,
    requested_by_id BIGINT NOT NULL,
    revision_number INT NOT NULL,
    instructions TEXT NOT NULL,
    status ENUM('PENDING', 'RESOLVED') DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_revisions_job FOREIGN KEY (job_id) REFERENCES jobs(id) ON DELETE CASCADE,
    CONSTRAINT fk_revisions_reviewer FOREIGN KEY (requested_by_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_job_rev (job_id, status)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS job_comments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    job_id BIGINT NOT NULL,
    author_id BIGINT NOT NULL,
    video_timestamp VARCHAR(10) NULL,
    comment_text TEXT NOT NULL,
    is_resolved BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_comments_job FOREIGN KEY (job_id) REFERENCES jobs(id) ON DELETE CASCADE,
    CONSTRAINT fk_comments_author FOREIGN KEY (author_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    job_id BIGINT NOT NULL UNIQUE,
    editor_id BIGINT NOT NULL,
    base_amount DECIMAL(10, 2) NOT NULL,
    bonus_percentage DECIMAL(5, 2) DEFAULT 0.00,
    final_payout DECIMAL(10, 2) NOT NULL,
    status ENUM('PENDING', 'PAID') DEFAULT 'PENDING',
    calculated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    paid_at TIMESTAMP NULL,
    CONSTRAINT fk_payments_job FOREIGN KEY (job_id) REFERENCES jobs(id),
    CONSTRAINT fk_payments_editor FOREIGN KEY (editor_id) REFERENCES users(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS activity_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    job_id BIGINT NULL,
    actor_id BIGINT NULL,
    action_type VARCHAR(50) NOT NULL,
    description TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_job_action (job_id, action_type),
    CONSTRAINT fk_logs_job FOREIGN KEY (job_id) REFERENCES jobs(id),
    CONSTRAINT fk_logs_actor FOREIGN KEY (actor_id) REFERENCES users(id)
) ENGINE=InnoDB;
