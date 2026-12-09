package com.albert.cinepicarol.user.entity

import com.albert.cinepicarol.user.domain.UserRole
import com.albert.cinepicarol.user.domain.UserStatus
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "users")
class UserEntity(

    @Id
    @JdbcTypeCode(SqlTypes.CHAR)
    val id: UUID,

    val firstName: String,

    val lastName: String,

    val email: String,

    val passwordHash: String,

    @Enumerated(EnumType.STRING)
    val role: UserRole,

    @Enumerated(EnumType.STRING)
    val status: UserStatus,

    val createdAt: LocalDateTime,

    val updatedAt: LocalDateTime

)