package facilities

import facilities.Facility

class Room(
    id: String,
    name: String,
    requiredAccessLevel: Int,
    private val roomNumber: String,
    private val capacity: Int
) : Facility(id, name, requiredAccessLevel) {

    fun getRoomNumber() = roomNumber
    fun getCapacity() = capacity

    override fun getFacilityType() = "Room"

    override fun getDescription(): String =
        "${super.getDescription()}, Room#: $roomNumber, Capacity: $capacity"
}
