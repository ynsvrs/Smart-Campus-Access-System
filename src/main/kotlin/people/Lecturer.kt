package people

class Lecturer(
    id: String,
    name: String,
    private val department: String,
    private val officeNumber: String
) : Person(id, name, "Lecturer") {

    fun getDepartment() = department
    fun getOfficeNumber() = officeNumber

    override fun getAccessLevel() = 2

    override fun getDescription(): String = "${super.getDescription()} - Dept: $department, Office: $officeNumber"

    override fun getLogEntry(): String = "${getTimestamp()} - Lecturer Access: $name ($department)"
}
