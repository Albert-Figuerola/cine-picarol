package com.albert.cinepicarol.room.exception

import com.albert.cinepicarol.common.exception.DomainException
import java.util.UUID

class RoomNotFoundException(
    id: UUID,
) : DomainException(
    code = "ROOM_NOT_FOUND",
    message = "Room with id $id not found",
)