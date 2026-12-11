package system.assistance.modules.attendance.domain.model;

import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.ReaderType;

import java.time.LocalDateTime;
import java.util.UUID;

public class Reader {

    private UUID id;
    private String name;
    private String code;
    private Boolean status;
    private String address;
    private ReaderType type;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Reader(
        UUID id,
        String name,
        String code,
        Boolean status,
        String address,
        ReaderType type,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    ) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.status = status;
        this.address = address;
        this.type = type;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public ReaderType getType() {
        return type;
    }

    public void setType(ReaderType type) {
        this.type = type;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
