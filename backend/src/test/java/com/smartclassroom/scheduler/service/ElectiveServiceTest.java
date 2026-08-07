package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.ElectiveGroupRequest;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.ElectiveGroupResponse;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.ElectiveGroupEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.ElectiveType;
import com.smartclassroom.scheduler.modules.subjectcurriculum.mapper.ElectiveMapper;
import com.smartclassroom.scheduler.modules.subjectcurriculum.mapper.SubjectMapper;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.CurriculumRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.ElectiveGroupRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.service.impl.ElectiveServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ElectiveServiceTest {

    @InjectMocks
    private ElectiveServiceImpl electiveService;

    @Mock
    private ElectiveGroupRepository electiveGroupRepository;

    @Mock
    private CurriculumRepository curriculumRepository;

    @Mock
    private SemesterRepository semesterRepository;

    @Mock
    private SubjectRepository subjectRepository;

    @Mock
    private ElectiveMapper electiveMapper;

    @Mock
    private SubjectMapper subjectMapper;

    @Mock
    private JdbcTemplate jdbcTemplate;

    private ElectiveGroupRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new ElectiveGroupRequest(
                "curr-1", "sem-1", "PE-CS-1", "Professional Elective I", ElectiveType.PROFESSIONAL_ELECTIVE, 1, 1, 3, "Track 1 Electives", StructureStatus.ACTIVE, List.of("subj-1", "subj-2")
        );
    }

    @Test
    @DisplayName("Should create elective group when valid")
    void shouldCreateElectiveGroup() {
        when(curriculumRepository.existsById("curr-1")).thenReturn(true);
        when(semesterRepository.existsById("sem-1")).thenReturn(true);
        when(electiveGroupRepository.existsByTenantIdAndCurriculumIdAndCodeAndIsDeletedFalse("tenant-1", "curr-1", "PE-CS-1")).thenReturn(false);

        ElectiveGroupEntity entity = ElectiveGroupEntity.builder()
                .id("eg-1")
                .tenantId("tenant-1")
                .code("PE-CS-1")
                .name("Professional Elective I")
                .build();

        when(electiveGroupRepository.save(any())).thenReturn(entity);
        when(electiveMapper.toDto(any(), any())).thenReturn(new ElectiveGroupResponse("eg-1", "tenant-1", "curr-1", "CS Curriculum", "sem-1", "Sem 5", "PE-CS-1", "Professional Elective I", ElectiveType.PROFESSIONAL_ELECTIVE, 1, 1, 3, "Track 1 Electives", StructureStatus.ACTIVE, List.of(), false, null, null, 0L, null, null));

        ElectiveGroupResponse response = electiveService.createElectiveGroup("tenant-1", "admin-1", createRequest);

        assertNotNull(response);
        assertEquals("eg-1", response.getId());
        assertEquals("PE-CS-1", response.getCode());
    }

    @Test
    @DisplayName("Should throw BadRequestException when min selection > max selection")
    void shouldThrowExceptionWhenMinGreaterThanMaxSelection() {
        when(curriculumRepository.existsById("curr-1")).thenReturn(true);
        when(semesterRepository.existsById("sem-1")).thenReturn(true);

        ElectiveGroupRequest invalidReq = new ElectiveGroupRequest(
                "curr-1", "sem-1", "PE-INV", "Invalid Group", ElectiveType.PROFESSIONAL_ELECTIVE, 2, 1, 3, "Invalid", StructureStatus.ACTIVE, List.of()
        );

        assertThrows(BadRequestException.class, () -> electiveService.createElectiveGroup("tenant-1", "admin-1", invalidReq));
    }
}
