package policy

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

interface Loggable {

    fun getLogEntry(): String

    fun getTimestamp(): String {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        return LocalDateTime.now().format(formatter)
    }
}