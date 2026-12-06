package com.duemate.data.mapper

import com.duemate.data.remote.dto.LoginRequestDto
import com.duemate.data.remote.dto.RegisterRequestDto
import com.duemate.data.remote.dto.TokenResponseDto
import com.duemate.domain.model.LoginCredentials
import com.duemate.domain.model.RegisterCredentials
import com.duemate.domain.model.UserSession

fun LoginCredentials.toDto(): LoginRequestDto = LoginRequestDto(
    email = email,
    password = password,
)

fun RegisterCredentials.toDto(): RegisterRequestDto = RegisterRequestDto(
    email = email,
    password = password,
    displayName = displayName,
    timezone = timezone,
)

fun TokenResponseDto.toSession(): UserSession = UserSession(
    accessToken = accessToken,
    userName = userName,
    email = email,
)
