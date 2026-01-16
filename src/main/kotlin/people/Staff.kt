package people

class Staff(
    id: String,
    name: String,
    private val position: String,
    private val isAdmin: Boolean = false
) : Person(id, name, "Staff") {

    fun getPosition() = position
    fun isAdministrator() = isAdmin

    override fun getAccessLevel() = if (isAdmin) 4 else 3

    override fun getDescription(): String {
        val adminTag = if (isAdmin) " [ADMIN]" else ""
        return "${super.getDescription()} - Position: $position$adminTag"
    }

    override fun getLogEntry(): String =
        "${getTimestamp()} - Staff Access: $name ($position)${if (isAdmin) " [Admin]" else ""}"
}
