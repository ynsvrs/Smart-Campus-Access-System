package policy

import facilities.Facility
import people.Person

interface AccessPolicy {
    fun canAccess(person: Person, facility: Facility): Boolean
    fun getAccessReason(person: Person, facility: Facility): String
}