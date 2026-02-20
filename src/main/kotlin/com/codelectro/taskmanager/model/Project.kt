package com.codelectro.taskmanager.model

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.jpa.domain.support.AuditingEntityListener

@Entity
@Table(uniqueConstraints = [UniqueConstraint(columnNames = ["project_key", "user_id"])])
@EntityListeners(AuditingEntityListener::class)
class Project(
        @Id @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "project_gen")
        @SequenceGenerator(
                name = "project_gen",
                sequenceName = "project_seq",
                allocationSize = 1
        )
        var id: Long?,
        @Column(name="project_key", nullable = false)
        var projectKey: String,
        @Column(nullable = false)
        var name: String,
        @Column(nullable = false)
        var description: String,
        @Column(name = "start_date", nullable = true)
        var startDate: LocalDate,
        @Column(name = "due_date", nullable = true)
        var dueDate: LocalDate?,
        @Column(nullable = false, name = "created_at")
        var createdAt: LocalDateTime = LocalDateTime.now(),
        @Column(name = "is_completed", nullable = true)
        var isCompleted: Boolean?,
        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name="user_id", nullable = false)
        var user: User,

        @CreatedBy
        @Column(name = "created_by")
        var createdBy: String? = null,

        @LastModifiedBy
        @Column(name = "last_modified_by")
        var lastModifiedBy: String? = null
)