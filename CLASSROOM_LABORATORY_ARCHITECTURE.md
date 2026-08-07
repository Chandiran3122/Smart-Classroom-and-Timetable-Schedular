# Enterprise Classroom, Laboratory & Resource Management Architecture Spec

## 1. Overview
The **Classroom, Laboratory & Resource Management Module** (Phase 12) serves as the spatial infrastructure foundation of the AI-Powered Smart Classroom & Timetable Scheduler. It manages campus buildings, classrooms, specialized computer/electronics/science laboratories, physical equipment inventories, room availability grids, maintenance blackout windows, and subject room requirement compatibility models.

---

## 2. Entity Relationship Diagram (ERD)

```mermaid
erDiagram
    BUILDING ||--o{ ROOM : "contains"
    DEPARTMENT ||--o{ ROOM : "assigned"
    DEPARTMENT ||--o{ LABORATORY : "manages"
    BUILDING ||--o{ LABORATORY : "houses"
    ROOM ||--o| LABORATORY : "allocated room"
    ROOM ||--o{ EQUIPMENT : "contains"
    ROOM ||--o{ ROOM_AVAILABILITY : "weekly grid"
    ROOM ||--o{ ROOM_MAINTENANCE : "blackout windows"
    SUBJECT ||--o| SUBJECT_ROOM_REQUIREMENT : "requires"

    BUILDING {
        string id PK
        string tenant_id
        string building_code UK
        string building_name
        string campus
        int number_of_floors
        string status
    }

    ROOM {
        string id PK
        string tenant_id
        string building_id FK
        string room_code UK
        string room_number
        string room_type
        int capacity
        string current_status
        boolean is_smart_classroom
        boolean is_projector_available
    }

    LABORATORY {
        string id PK
        string tenant_id
        string laboratory_code UK
        string laboratory_name
        string laboratory_type
        string department_id FK
        string room_id FK
        int capacity
        string safety_level
    }

    EQUIPMENT {
        string id PK
        string tenant_id
        string asset_number UK
        string name
        string category
        string assigned_room_id FK
        string equipment_status
    }

    ROOM_AVAILABILITY {
        string id PK
        string room_id FK
        string day_of_week
        time start_time
        time end_time
        string slot_type
    }

    ROOM_MAINTENANCE {
        string id PK
        string room_id FK
        string title
        datetime start_time
        datetime end_time
        string maintenance_status
    }

    SUBJECT_ROOM_REQUIREMENT {
        string id PK
        string subject_id FK UK
        string required_room_type
        boolean requires_laboratory
        string required_equipment_category
        int min_seating_capacity
    }
```

---

## 3. Class Diagram

```mermaid
classDiagram
    class RoomEntity {
        +String id
        +String tenantId
        +String buildingId
        +String roomCode
        +String roomNumber
        +RoomType roomType
        +Integer capacity
        +RoomStatus currentStatus
        +Boolean isSmartClassroom
        +Boolean isProjectorAvailable
    }

    class LaboratoryEntity {
        +String id
        +String laboratoryCode
        +String laboratoryName
        +RoomType laboratoryType
        +String departmentId
        +String roomId
        +Integer capacity
    }

    class EquipmentEntity {
        +String id
        +String assetNumber
        +String name
        +EquipmentCategory category
        +String assignedRoomId
        +EquipmentStatus equipmentStatus
    }

    class RoomService {
        <<interface>>
        +createRoom()
        +updateRoomStatus()
        +searchRooms()
        +getRoomAvailabilityMatrix()
        +getRoomConstraintModel()
        +getRoomCapacityMatrix()
    }

    RoomService ..> RoomEntity
    LaboratoryEntity "1" -- "1" RoomEntity
    EquipmentEntity "*" -- "1" RoomEntity
```

---

## 4. Workflows

### 4.1 Room Creation & Setup Flow
1. Admin posts room creation request specifying building ID, room code, room type, and seating capacity.
2. `RoomService` verifies building existence and uniqueness of room code within tenant.
3. System creates room in `rooms` table with status `AVAILABLE` and initializes default facilities.

### 4.2 Room Maintenance Blackout Scheduling
1. Admin schedules room maintenance window with title, priority, start time, and end time.
2. System updates `current_status` of the targeted room to `UNDER_MAINTENANCE`.
3. During timetable generation, rooms marked `UNDER_MAINTENANCE` are excluded from class assignment during active blackout windows.

---

## 5. REST API Catalog

| HTTP Method | Endpoint | Description | Role Required |
|---|---|---|---|
| `POST` | `/api/v1/infrastructure/buildings` | Register a new building | `SUPER_ADMIN`, `ADMIN` |
| `POST` | `/api/v1/infrastructure/rooms` | Register a new room / lecture hall | `SUPER_ADMIN`, `ADMIN` |
| `PUT` | `/api/v1/infrastructure/rooms/{id}` | Update room details & facilities | `SUPER_ADMIN`, `ADMIN` |
| `PATCH` | `/api/v1/infrastructure/rooms/{id}/status` | Update room operational status | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `POST` | `/api/v1/infrastructure/rooms/search` | Multi-criteria paginated room search | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `POST` | `/api/v1/infrastructure/laboratories` | Register a new academic laboratory | `SUPER_ADMIN`, `ADMIN` |
| `POST` | `/api/v1/infrastructure/equipment` | Register a new equipment asset | `SUPER_ADMIN`, `ADMIN` |
| `PUT` | `/api/v1/infrastructure/availability/room/{roomId}` | Set weekly time slot availability grid | `SUPER_ADMIN`, `ADMIN` |
| `POST` | `/api/v1/infrastructure/maintenance/room/{roomId}` | Schedule room maintenance blackout window | `SUPER_ADMIN`, `ADMIN` |
| `PUT` | `/api/v1/infrastructure/requirements` | Set or update room requirements for subject | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `GET` | `/api/v1/infrastructure/rooms/{id}/ai-availability-matrix` | Export AI Room Availability Matrix | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `GET` | `/api/v1/infrastructure/requirements/subject/{id}/ai-compatibility-model` | Export AI Subject Room Compatibility Model | `SUPER_ADMIN`, `ADMIN`, `HOD` |

---

## 6. Business Rules
1. **Unique Identification**: Building Code, Room Code, Laboratory Code, and Asset Number must be unique per tenant.
2. **Maintenance Protection**: Rooms with active maintenance schedules cannot be booked or allocated.
3. **Subject Compatibility**: Subjects requiring specialized laboratories or equipment categories can only be mapped to compatible room types.
4. **Capacity Threshold**: Student section enrollment size must not exceed the target room's seating capacity.
