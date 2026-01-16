package facilities

import people.Person
import policy.Loggable

abstract class Facility(
    val id: String,
    val name: String,
    val requiredAccessLevel: Int
) : Loggable {

    abstract fun getFacilityType(): String

    open fun getDescription(): String =
        "${getFacilityType()}: $name (ID: $id, Level: $requiredAccessLevel)"

    fun isAccessibleBy(person: Person): Boolean = person.hasAccessLevel(requiredAccessLevel)

    override fun getLogEntry(): String = "${getTimestamp()} - Facility: ${getDescription()}"
}

