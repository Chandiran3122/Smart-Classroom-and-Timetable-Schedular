# Audit and Soft Delete Strategy

## Audit Fields
- createdAt
- updatedAt
- createdBy
- updatedBy
- version

## Soft Delete
- isDeleted
- deletedAt
- deletedBy

## Enforcement
- BaseEntity provides shared lifecycle hooks.
- JPA auditing is enabled for automatic audit capture where applicable.
