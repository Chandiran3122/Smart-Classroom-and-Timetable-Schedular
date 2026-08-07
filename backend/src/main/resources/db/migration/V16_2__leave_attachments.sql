-- Phase 16: Leave Attachment Table
-- V16_2__leave_attachments.sql

CREATE TABLE IF NOT EXISTS faculty_leave_attachments (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    leave_request_id    VARCHAR(36)     NOT NULL,
    file_name           VARCHAR(255)    NOT NULL,
    file_type           VARCHAR(100)    NOT NULL,
    file_size           BIGINT          NOT NULL,
    file_url            VARCHAR(512)    NOT NULL,
    created_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (leave_request_id) REFERENCES faculty_leave_requests(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Attachments for faculty leave requests';
