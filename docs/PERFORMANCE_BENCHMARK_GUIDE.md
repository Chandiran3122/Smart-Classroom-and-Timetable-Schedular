# Enterprise Performance Benchmark & Optimization Guide

## 1. Latency & Throughput SLA Benchmarks

| Metric / Endpoint | Target SLA | Peak Target | Optimization Technique Applied |
| :--- | :--- | :--- | :--- |
| **Authentication API** (`/api/v1/auth/login`) | < 50 ms | 1,000 rps | BCrypt work factor 10, Redis session caching |
| **Timetable Entries API** (`/api/v1/timetables/{id}/entries`) | < 20 ms | 5,000 rps | Redis L2 Cache, Indexed composite queries |
| **GA Optimization Run** (`/api/v1/timetables/{id}/optimize-ga`) | < 15,000 ms | 10 jobs parallel | Parallel Stream Chromosome Evaluation, Thread Pool |
| **QR Attendance Verification** (`/api/v1/attendance/qr/submit`) | < 45 ms | 2,000 rps | HMAC-SHA256 in-memory token verification |
| **Analytics Dashboard API** (`/api/v1/admin/dashboard-stats`) | < 30 ms | 2,500 rps | Materialized view aggregations & Redis TTL caching |

---

## 2. Database Query & Index Optimization Strategy

```sql
-- High-Performance Composite Indexes for Timetable Grid Queries
CREATE INDEX idx_timetable_entry_lookup 
ON timetable_entries (timetable_id, day_of_week, time_slot_id);

CREATE INDEX idx_faculty_availability_slot 
ON faculty_availabilities (faculty_id, day_of_week, start_time, end_time);

CREATE INDEX idx_room_utilization_type 
ON rooms (tenant_id, room_type, capacity, current_status);

CREATE INDEX idx_student_attendance_qr 
ON student_attendances (student_id, session_token_hash, verified_at);
```

---

## 3. Caching Architecture & Connection Pooling

- **Redis L2 Caching**: Spring `@Cacheable(value = "timetables", key = "#id")` with 15-minute TTL for published schedules.
- **HikariCP Connection Pool Config**:
  - `maximum-pool-size`: 30
  - `minimum-idle`: 10
  - `idle-timeout`: 30000 ms
  - `connection-timeout`: 2000 ms
  - `max-lifetime`: 1800000 ms
- **Async Execution Pools**:
  - Dedicated `@Async("gaTaskExecutor")` ThreadPoolTaskExecutor (coreSize = 8, maxSize = 16, queueCapacity = 100).
