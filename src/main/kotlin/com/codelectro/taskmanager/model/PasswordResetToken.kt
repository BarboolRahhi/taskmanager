package com.codelectro.taskmanager.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
class PasswordResetToken(
        @Id @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "password_reset_token_gen")
        @SequenceGenerator(
                name = "password_reset_token_gen",
                sequenceName = "password_reset_token_seq",
                allocationSize = 1
        )
        var id: Long? = null,
        @Column(nullable = false) var token: String,
        @Column(nullable = false) var expiresAt: LocalDateTime,
        @ManyToOne @JoinColumn(name="user_id", nullable = false) var user: User
)