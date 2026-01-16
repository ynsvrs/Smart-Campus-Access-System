package access

import people.Person
import facilities.Facility
import policy.Loggable
import java.time.LocalDateTime

class AccessRule(
    val person: Person,
    val facility: Facility,
    private var isGranted: Boolean = true
) : Loggable {

    private val grantedAt: LocalDateTime = LocalDateTime.now()
    private var revokedAt: LocalDateTime? = null

    fun grant() {
        isGranted = true
        revokedAt = null
    }

    fun revoke() {
        isGranted = false
        revokedAt = LocalDateTime.now()
    }

    fun checkAccess(): Boolean = isGranted && person.hasAccessLevel(facility.requiredAccessLevel)

    fun getAccessStatus(): String = if (isGranted) "GRANTED" else "REVOKED"

    override fun getLogEntry(): String =
        "${getTimestamp()} - AccessRule [${getAccessStatus()}]: ${person.name} -> ${facility.name}"
}

