package com.duemate.core.utils

import kotlinx.datetime.TimeZone

object AppTime {
    fun currentTimeZoneId(): String = TimeZone.currentSystemDefault().id
}
