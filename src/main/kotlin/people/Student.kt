package people

class Student(
    id: String,
    name: String,
    private val major: String,
    private val year: Int
) : Person(id, name, "Student") {

    fun getMajor() = major
    fun getYear() = year

    override fun getAccessLevel() = 1

    override fun getDescription(): String = "${super.getDescription()} - Year $year, Major: $major"

    override fun getLogEntry(): String = "${getTimestamp()} - Student Access: $name (Year $year, $major)"
}
