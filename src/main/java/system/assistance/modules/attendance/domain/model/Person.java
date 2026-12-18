package system.assistance.modules.attendance.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Person {

    private UUID id;
    private String name;
    private String lastName;
    private String dni;
    private String cardCode;
    private String imageUrl;
    private String gender;
    private String phoneNumber;
    private String type;
    private String occupation;
    private UUID studentId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Person(){}

    public Person(
        UUID id,
        String name,
        String lastName,
        String dni,
        String cardCode,
        String imageUrl,
        String gender,
        String phoneNumber,
        String type,
        String occupation,
        UUID studentId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    ) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.dni = dni;
        this.imageUrl = imageUrl;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.type = type;
        this.occupation = occupation;
        this.studentId = studentId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.cardCode = cardCode;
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

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getCardCode() {
        return cardCode;
    }

    public void setCardCode(String cardCode) {
        this.cardCode = cardCode;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public UUID getStudentId() {
        return studentId;
    }

    public void setStudentId(UUID studentId) {
        this.studentId = studentId;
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
