# Caching Strategy

## Cache Layers
- Entity cache: suitable for frequently accessed aggregate data.
- Lookup cache: ideal for reference data and master data lookups.
- Reference data cache: useful across departments, rooms, courses, and faculty maps.
- Analytics cache: suitable for summary and aggregation endpoints.
- Timetable cache: intended for generated schedule snapshots and reuse.

## Eviction Strategy
- TTL-based eviction with Redis
- Short-lived caches for highly dynamic data
- Long-lived caches for stable academic reference data
