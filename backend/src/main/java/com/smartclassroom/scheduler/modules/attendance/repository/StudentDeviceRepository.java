package com.smartclassroom.scheduler.modules.attendance.repository;

import com.smartclassroom.scheduler.modules.attendance.entity.StudentDeviceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentDeviceRepository extends JpaRepository<StudentDeviceEntity, String> {

    List<StudentDeviceEntity> findByStudentIdAndIsActiveTrue(String studentId);

    Optional<StudentDeviceEntity> findByTenantIdAndStudentIdAndDeviceFingerprintAndIsActiveTrue(
            String tenantId, String studentId, String deviceFingerprint
    );

    boolean existsByStudentIdAndDeviceFingerprintAndIsActiveTrue(String studentId, String deviceFingerprint);
}
