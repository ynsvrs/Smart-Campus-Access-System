package facilities

class Laboratory(
    id: String,
    name: String,
    requiredAccessLevel: Int,
    private val labNumber: String,
    private val equipment: List<String>
) : Facility(id, name, requiredAccessLevel) {

    fun getLabNumber() = labNumber
    fun getEquipment(): List<String> = equipment.toList()

    override fun getFacilityType() = "Laboratory"

    override fun getDescription(): String =
        "${super.getDescription()}, Lab#: $labNumber, Equipment: ${equipment.size} items"
}
