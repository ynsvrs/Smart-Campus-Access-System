package people

import policy.Loggable


abstract class Person(
    val id: String,
    val name: String,
    val role: String
) : Loggable {

    abstract fun getAccessLevel(): Int

    open fun getDescription(): String = "[$role] $name (ID: $id)"

    fun hasAccessLevel(requiredLevel: Int): Boolean = getAccessLevel() >= requiredLevel

    override fun getLogEntry(): String = "${getTimestamp()} - Person: ${getDescription()}"
}
