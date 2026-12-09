package com.albert.cinepicarol.user.mapper

import com.albert.cinepicarol.user.domain.User
import com.albert.cinepicarol.user.query.response.UserResponse

internal fun User.toResponse(): UserResponse =
    UserResponse(
        id = id,
        firstName = firstName,
        lastName = lastName,
        email = email,
        role = role,
        status = status,
        createdAt = createdAt,
        updatedAt = updatedAt
    )