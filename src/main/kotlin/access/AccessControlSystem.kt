package access

import access.AccessRule
import people.Person
import facilities.Facility
import policy.AccessPolicy
import policy.Loggable

class AccessControlSystem : AccessPolicy, Loggable {

    private val accessRules = mutableListOf<AccessRule>()
    private val accessLog = mutableListOf<String>()

    fun assignAccess(person: Person, facility: Facility): AccessRule {
        val rule = AccessRule(person, facility, true)
        accessRules.add(rule)
        log("Access ASSIGNED: ${person.name} -> ${facility.name}")
        return rule
    }

    fun revokeAccess(person: Person, facility: Facility): Boolean {
        val rule = accessRules.find { it.person.id == person.id && it.facility.id == facility.id }
        return if (rule != null) {
            rule.revoke()
            log("Access REVOKED: ${person.name} -> ${facility.name}")
            true
        } else false
    }

    override fun canAccess(person: Person, facility: Facility): Boolean {
        val rule = accessRules.find { it.person.id == person.id && it.facility.id == facility.id }
        return rule?.checkAccess() ?: person.hasAccessLevel(facility.requiredAccessLevel)
    }

    override fun getAccessReason(person: Person, facility: Facility): String {
        val rule = accessRules.find { it.person.id == person.id && it.facility.id == facility.id }
        return if (rule == null) {
            if (person.hasAccessLevel(facility.requiredAccessLevel)) {
                "Access granted with role-based access level (${person.getAccessLevel()} >= ${facility.requiredAccessLevel})"
            } else {
                "Access denied: insufficient level (${person.getAccessLevel()} < ${facility.requiredAccessLevel})"
            }
        } else {
            if (rule.checkAccess()) "Access granted via explicit permission"
            else "Access denied: permission revoked"
        }
    }

    fun getActiveRules(): List<AccessRule> = accessRules.filter { it.checkAccess() }

    fun getRulesForPerson(person: Person): List<AccessRule> =
        accessRules.filter { it.person.id == person.id }

    private fun log(message: String) {
        accessLog.add("${getTimestamp()} - $message")
    }

    fun getAccessLog(): List<String> = accessLog.toList()

    override fun getLogEntry(): String = "${getTimestamp()} - AccessControlSystem: ${accessRules.size} rules"

    fun printStatistics() {
        println("\n=== Access Control System Statistics ===")
        println("Total Rules: ${accessRules.size}")
        println("Active Rules: ${getActiveRules().size}")
        println("Total Log Entries: ${accessLog.size}")
    }
}
