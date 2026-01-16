import facilities.Room
import people.*
import facilities.*
import access.*

fun main() {
    println("=== Smart Campus Access System ===\n")

    val accessSystem = AccessControlSystem()

    // People
    val sung = Student("S001", "Park Sunghoon", "CS", 3)
    val nar = Student("S002", "Naruto Uzumaki", "Sports", 3)
    val drStrange = Lecturer("L001", "Dr. Strange", "Physics dept", "PH-301")
    val sak = Staff("ST001", "Sakura Haruno", "IT Support")
    val michael = Staff("ST002", "Michael Chen", "Security", isAdmin = true)

    val people = listOf(sung, nar, drStrange, sak, michael)
    people.forEach { println("${it.getDescription()} -> Level ${it.getAccessLevel()}") }

    // Facilities
    val mainBuilding = Building("B001", "Main Building", 1, "123 Campus Dr")
    val lecture101 = Room("R001", "Lecture Hall 101", 1, "101", 150)
    val lab301 = Laboratory("LAB001", "Computer Lab 301", 2, "301", listOf("PCs", "3D Printers"))
    val serverRoom = Room("R999", "Server Room", 3, "999", 10)

    mainBuilding.addRoom(lecture101)
    mainBuilding.addRoom(serverRoom)

    println("\n Access ")
    testAccess(sung, lecture101, accessSystem)
    testAccess(sung, lab301, accessSystem)
    testAccess(drStrange, lab301, accessSystem)
    testAccess(sak, serverRoom, accessSystem)

    println("\n Assign and Revoke ")
    accessSystem.assignAccess(sung, lab301)
    testAccess(sung, lab301, accessSystem)
    accessSystem.revokeAccess(michael, lab301)
    testAccess(michael, lab301, accessSystem)

    accessSystem.printStatistics()
}

fun testAccess(person: Person, facility: Facility, system: AccessControlSystem) {
    val canAccess = system.canAccess(person, facility)
    val result = if (canAccess) "GRANTED" else "DENIED"
    println("${person.name} -> ${facility.name}: $result")
    println("  ${system.getAccessReason(person, facility)}")
}
