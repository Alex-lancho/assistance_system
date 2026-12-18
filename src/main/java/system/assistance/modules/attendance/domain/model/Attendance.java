package system.assistance.modules.attendance.domain.model;

import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.DayName;

import java.time.LocalDateTime;
import java.util.UUID;

public class Attendance {

    private UUID id;
    private String type;
    private LocalDateTime dateAttendance;
    private DayName day;
    private UUID readerId;
    private UUID personId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Attendance(){}

    public Attendance(
        UUID id,
        String type,
        LocalDateTime dateAttendance,
        DayName day,
        UUID readerId,
        UUID personId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    ) {
        this.id = id;
        this.type = type;
        this.dateAttendance = dateAttendance;
        this.day = day;
        this.readerId = readerId;
        this.personId = personId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getDateAttendance() {
        return dateAttendance;
    }

    public void setDateAttendance(LocalDateTime dateAttendance) {
        this.dateAttendance = dateAttendance;
    }

    public DayName getDay() {
        return day;
    }

    public void setDay(DayName day) {
        this.day = day;
    }

    public UUID getReaderId() {
        return readerId;
    }

    public void setReaderId(UUID readerId) {
        this.readerId = readerId;
    }

    public UUID getPersonId() {
        return personId;
    }

    public void setPersonId(UUID personId) {
        this.personId = personId;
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
