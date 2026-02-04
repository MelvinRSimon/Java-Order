package com.example.component.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * JPA Entity class representing a Order in the database.
 * 
 * Lombok annotations:
 * - @Data: Generates getters, setters, toString, equals, hashCode
 * - @NoArgsConstructor: Generates no-argument constructor (required by JPA)
 * - @AllArgsConstructor: Generates constructor with all fields
 */
@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    /**
     * Primary key - unique identifier for the entity.
     * Auto-generated using IDENTITY strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Name field with constraints:
     * - nullable=false: Cannot be null
     * - length=100: Maximum 100 characters in database
     */
    @Column(nullable = false, length = 100)
    private String name;

    /**
     * Description field - optional field for additional details.
     */
    @Column(length = 500)
    private String description;

    /**
     * Active status - indicates if the Order is active.
     * Default value is true.
     */
    @Column(nullable = false)
    private Boolean active = true;

    /**
     * Timestamp when the Order was created.
     * Set automatically by the database or application.
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    /**
     * Timestamp when the Order was last updated.
     * Updated automatically on every modification.
     */
    @Column
    private LocalDateTime updatedAt = LocalDateTime.now();

    /**
     * Update the updatedAt timestamp before saving.
     * This is called by JPA before persisting changes.
     */
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
