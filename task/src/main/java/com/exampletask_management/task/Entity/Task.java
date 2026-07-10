package com.exampletask_management.task.Entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "task")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 500)
    private String Description;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Status Status;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private priority  priority;

    private LocalDate duedate;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn( name = "userid",nullable = false)
    @JsonBackReference
    private User user;

    @PrePersist
    public void Prepresist(){
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if(Status==null){
            Status= Status.Pending;
        }

        if(priority==null)
        {
            priority = priority.MEDIUM;
        }

    }

    @PreUpdate
    public  void preUpdate(){
        updatedAt =LocalDateTime.now();
    }
}


