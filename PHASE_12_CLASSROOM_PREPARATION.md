# Phase 12 Preparation Blueprint: Enterprise Classroom & Laboratory Management

## 1. Executive Summary
Phase 12 will introduce the **Classroom, Laboratory, and Physical Infrastructure Management Module**. It will model university buildings, floor maps, classrooms, specialized computer/science laboratories, room capacity rules, equipment inventories, maintenance blackout windows, and spatial constraint models required for AI timetable generation.

---

## 2. Planned Domain Entities

### 2.1 `BuildingEntity`
- `id`, `tenantId`, `code`, `name`, `totalFloors`, `latitude`, `longitude`, `status`, audit fields.

### 2.2 `RoomEntity`
- `id`, `tenantId`, `buildingId`, `roomNumber`, `name`, `floorNumber`, `roomType` (`LECTURE_HALL`, `SEMINAR_HALL`, `LABORATORY`, `COMPUTER_LAB`, `AUDITORIUM`, `DRAWING_HALL`), `seatingCapacity`, `examCapacity`, `isAirConditioned`, `isAccessible`, `status`, audit fields.

### 2.3 `LaboratoryEntity`
- `id`, `tenantId`, `roomId`, `labType`, `workstationCount`, `safetyLevel`, `requiresLabAssistant`, `specialInstructions`.

### 2.4 `EquipmentEntity`
- `id`, `tenantId`, `roomId`, `assetTag`, `name`, `category` (`PROJECTOR`, `SMART_BOARD`, `WORKSTATION`, `OSCILLOSCOPE`, `CHEMICAL_HOOD`), `quantity`, `conditionStatus`.

### 2.5 `RoomAvailabilityWindowEntity`
- `id`, `tenantId`, `roomId`, `dayOfWeek`, `startTime`, `endTime`, `availabilityType` (`AVAILABLE`, `MAINTENANCE`, `RESERVED`, `EXAM_ONLY`).

---

## 3. Planned DTOs
- `BuildingCreateRequest`, `BuildingResponse`, `BuildingSummary`
- `RoomCreateRequest`, `RoomUpdateRequest`, `RoomResponse`, `RoomSummary`, `RoomSearchRequest`
- `LaboratoryCreateRequest`, `LaboratoryResponse`
- `EquipmentCreateRequest`, `EquipmentResponse`
- `RoomAvailabilityRequest`, `RoomAvailabilityResponse`
- **AI Timetable Models**: `RoomCapacityMatrix`, `RoomEquipmentConstraintModel`, `LaboratoryCapabilityMatrix`, `SpatialDistanceModel`.

---

## 4. Planned Repositories & Specifications
- `BuildingRepository`, `RoomRepository`, `LaboratoryRepository`, `EquipmentRepository`, `RoomAvailabilityWindowRepository`.
- `RoomSpecification`: Multi-criteria search filtering by building, room type, minimum capacity, equipment tags, and availability windows.

---

## 5. Planned Services
- `BuildingService` / `BuildingServiceImpl`
- `RoomService` / `RoomServiceImpl`
- `LaboratoryService` / `LaboratoryServiceImpl`
- `EquipmentService` / `EquipmentServiceImpl`
- `RoomAvailabilityService` / `RoomAvailabilityServiceImpl`

---

## 6. Planned REST Controllers
- `BuildingController` (`/api/v1/infrastructure/buildings`)
- `RoomController` (`/api/v1/infrastructure/rooms`)
- `LaboratoryController` (`/api/v1/infrastructure/laboratories`)
- `EquipmentController` (`/api/v1/infrastructure/equipment`)
- `RoomAvailabilityController` (`/api/v1/infrastructure/availability`)

---

## 7. Business Rules & Validation
1. **Building & Room Number Uniqueness**: Room numbers must be unique within a building for a tenant.
2. **Seating Capacity Enforcement**: Exam capacity must not exceed total seating capacity.
3. **Lab Workstation Capacity**: Laboratory workstation count cannot exceed total room seating capacity.
4. **Maintenance Blackouts**: Rooms marked in `MAINTENANCE` status cannot be scheduled for classes.
5. **Equipment Tag Verification**: Specialized lab subjects requiring specific equipment tags must be assigned to rooms containing matching equipment.

---

## 8. Note
> [!IMPORTANT]
> This is a preparation blueprint for Phase 12. No code execution or database tables for Phase 12 have been implemented in Phase 11.
