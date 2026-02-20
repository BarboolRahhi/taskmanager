package com.codelectro.taskmanager.repository

import com.codelectro.taskmanager.model.Project
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface ProjectRepository : JpaRepository<Project, Long> {
    @Query("select p from Project p join fetch p.user u where u.email = :email")
    fun findByUserEmail(email: String): List<Project>

    fun findByProjectKey(projectKey: String): java.util.Optional<Project>

    @Query("select p from Project p join fetch p.user u where p.projectKey = :projectKey and u.email = :email")
    fun findByProjectKeyAndUserEmail(projectKey: String, email: String): java.util.Optional<Project>

    fun existsByProjectKeyAndUserEmail(projectKey: String, email: String): Boolean

    fun existsByProjectKey(projectKey: String): Boolean
}