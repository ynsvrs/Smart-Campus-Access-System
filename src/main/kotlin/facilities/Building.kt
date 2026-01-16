package facilities

import facilities.Room

class Building(
    id: String,
    name: String,
    requiredAccessLevel: Int,
    private val address: String
) : Facility(id, name, requiredAccessLevel) {

    private val rooms = mutableListOf<Room>()

    fun addRoom(room: Room) { rooms.add(room) }
    fun getRooms(): List<Room> = rooms.toList()
    fun getRoomCount(): Int = rooms.size
    fun getAddress(): String = address

    override fun getFacilityType() = "Building"

    override fun getDescription(): String =
        "${super.getDescription()}, Address: $address, Rooms: ${getRoomCount()}"
}
