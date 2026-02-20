package com.codelectro.taskmanager.model

import jakarta.persistence.*
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.time.LocalDateTime

@Entity
@Table(name = "board_column")
@EntityListeners(AuditingEntityListener::class)
class BoardColumn(
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "board_column_gen")
    @SequenceGenerator(
        name = "board_column_gen",
        sequenceName = "board_column_seq",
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

    @Column(name = "column_order", nullable = false)
    var columnOrder: Int,

    @Column(name = "is_default", nullable = false)
    var isDefault: Boolean = false,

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
