package com.codelectro.taskmanager.model

import jakarta.persistence.*

@Entity(name = "task_user")
class User(
        @Id @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "task_user_gen")
        @SequenceGenerator(
                name = "task_user_gen",
                sequenceName = "task_user_seq",
                allocationSize = 1
        )
        var id: Long? = null,
        @Column(nullable = false)
        var username: String,
        @Column(nullable = false, unique = true)
        var email: String,
        @Column(nullable = false)
        var password: String,
        @Column(nullable = true, name = "image_url")
        var imageURL: String?
)