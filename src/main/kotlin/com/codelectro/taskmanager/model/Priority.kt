package com.codelectro.taskmanager.model

import jakarta.persistence.*
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.time.LocalDateTime

@Entity
@Table(name = "priority")
@EntityListeners(AuditingEntityListener::class)
class Priority(
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "priority_gen")
    @SequenceGenerator(
        name = "priority_gen",
        sequenceName = "priority_seq",
        allocationSize = 1
    )
    var id: Long? = null,

    @Column(nullable = false, length = 100)
    var name: String,

    @Column(name = "`key`", nullable = false, unique = true, length = 50)
    var key: String,

    @Column(columnDefinition = "TEXT")
    var description: String? = null,

    @Column(nullable = false, length = 20)
    var color: String,

    @Column(name = "priority_order", nullable = false)
    var priorityOrder: Int,

    @Column(length = 50)
    var icon: String? = null,

    @Column(name = "is_system_default", nullable = false)
    var isSystemDefault: Boolean = false,

    @Column(nullable = false, name = "created_at")
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @CreatedBy
    @Column(name = "created_by")
    var createdBy: String? = null,

    @LastModifiedBy
    @Column(name = "last_modified_by")
    var lastModifiedBy: String? = null
)
