package com.albert.cinepicarol.user.command.usecase

import com.albert.cinepicarol.user.command.model.CreateUserCommand
import com.albert.cinepicarol.user.domain.User
import com.albert.cinepicarol.user.domain.UserRole
import com.albert.cinepicarol.user.domain.UserStatus
import com.albert.cinepicarol.user.exception.UserAlreadyExistsException
import com.albert.cinepicarol.user.port.PasswordEncoderPort
import com.albert.cinepicarol.user.port.UserPort
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime
import java.util.UUID

@Service
@Transactional
class CreateUserUseCase (
    private val userPort: UserPort,
    private val passwordEncoderPort: PasswordEncoderPort
) {

    fun execute(command: CreateUserCommand): User {
        val existingUser = userPort.findByEmail(command.email)

        if (existingUser != null) {
            throw UserAlreadyExistsException(command.email)
        }

        val passwordHash = passwordEncoderPort.encode(command.password)

        val user = User(
            id = UUID.randomUUID(),
            firstName = command.firstName,
            lastName = command.lastName,
            email = command.email,
            passwordHash = passwordHash,
            role = UserRole.USER,
            status = UserStatus.PENDING_VERIFICATION,
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        )

        return userPort.save(user)
    }

}