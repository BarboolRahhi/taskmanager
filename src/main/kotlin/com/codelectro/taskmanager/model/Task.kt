package com.codelectro.taskmanager.model

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.jpa.domain.support.AuditingEntityListener

@Entity
@Table(
    uniqueConstraints = [
        UniqueConstraint(columnNames = ["project_id", "task_sequence"])
    ]
)
@EntityListeners(AuditingEntityListener::class)
class Task(
        @Id @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "task_gen")
        @SequenceGenerator(
                name = "task_gen",
                sequenceName = "task_seq",
                allocationSize = 1
        )
        var id: Long? = null,
        @Column(name = "task_key", unique = true, nullable = false, length = 50)
        var taskKey: String = "",
        @Column(name = "task_sequence", nullable = false)
        var taskSequence: Long = 0,
        @Column(length = 100, nullable = false)
        var title: String,
        @Column(nullable = false, columnDefinition = "TEXT")
        var description: String,
        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "board_column_id", nullable = false)
        var boardColumn: BoardColumn,
        @Column(name = "issue_type", nullable = true)
        var issueType: String?,
        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "priority_id", nullable = false)
        var priority: Priority,
        @Column(nullable = false, name = "created_at")
        var createdAt: LocalDateTime = LocalDateTime.now(),
        @Column(nullable = false, name = "updated_at")
        var updatedAt: LocalDateTime = LocalDateTime.now(),
        @Column(nullable = true, name = "due_date")
        var dueDate: LocalDate? = null,
        @Column(name = "start_date")
        var startDate: LocalDate?,
        @Column(name = "completion_date")
        var completionDate: LocalDate?,
        @ManyToOne( cascade = [CascadeType.REMOVE])
        @JoinColumn(name="project_id", nullable = false)
        var project: Project,
        @ManyToOne
        @JoinColumn(name="user_id", nullable = false)
        var user: User,
        @ManyToOne
        @JoinColumn(name = "assignee_id")
        var assignee: User? = null,

        @CreatedBy
        @Column(name = "created_by")
        var createdBy: String? = null,

        @LastModifiedBy
        @Column(name = "last_modified_by")
        var lastModifiedBy: String? = null
)