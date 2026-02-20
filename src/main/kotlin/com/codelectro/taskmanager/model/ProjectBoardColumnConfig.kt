package com.codelectro.taskmanager.model

import jakarta.persistence.*
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.time.LocalDateTime

@Entity
@Table(
    name = "project_board_column_config",
    uniqueConstraints = [
        UniqueConstraint(columnNames = ["project_id", "board_column_id"])
    ]
)
@EntityListeners(AuditingEntityListener::class)
class ProjectBoardColumnConfig(
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "project_board_column_config_gen")
    @SequenceGenerator(
        name = "project_board_column_config_gen",
        sequenceName = "project_board_column_config_seq",
        allocationSize = 1
    )
    var id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    var project: Project,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "board_column_id", nullable = false)
    var boardColumn: BoardColumn,

    @Column(name = "custom_name", length = 100)
    var customName: String? = null,

    @Column(name = "custom_color", length = 20)
    var customColor: String? = null,

    @Column(name = "custom_order")
    var customOrder: Int? = null,

    @Column(name = "is_excluded", nullable = false)
    var isExcluded: Boolean = false,

    @Column(nullable = false, name = "created_at")
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @CreatedBy
    @Column(name = "created_by")
    var createdBy: String? = null,

    @LastModifiedBy
    @Column(name = "last_modified_by")
    var lastModifiedBy: String? = null
)
