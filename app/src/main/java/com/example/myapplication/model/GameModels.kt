package com.example.myapplication.model

enum class DetectiveRank(val rankName: String, val xpRequired: Int) {
    ROOKIE("Rookie Detective", 0),
    JUNIOR("Junior Detective", 501),
    DETECTIVE("Detective", 1501),
    SENIOR("Senior Detective", 3501),
    MASTER("Master Detective", 7001),
    LEGEND("Legend Detective", 13001)
}

enum class Region(val regionName: String, val description: String) {
    ACADEMY_GROUNDS("Academy Grounds", "8 cases. School thefts, prank mysteries, missing pets. Tutorial zone."),
    CITY_DISTRICT("City District", "15 cases. Urban crimes: art theft, identity fraud, missing persons."),
    MUSEUM_ZONE("Museum Zone", "10 cases. Artefact heists, forgeries, archaeological secrets, historical ciphers."),
    MYSTERY_FOREST("Mystery Forest", "8 cases. Wilderness disappearances, folklore-wrapped mysteries, eco-crimes."),
    SECRET_ISLAND("Secret Island", "7 cases. Locked-room mysteries, shipwreck secrets. Mid-high difficulty."),
    ANCIENT_CASTLE("Ancient Castle", "7 cases. Gothic atmosphere, inheritance feuds, century-old cold cases. Highest difficulty.")
}

data class Case(
    val id: String,
    val title: String,
    val region: Region,
    val difficulty: Int, // 1-5
    val description: String,
    val suspects: List<Suspect> = emptyList(),
    val evidence: List<Evidence> = emptyList(),
    val unlocked: Boolean = false,
    val completed: Boolean = false,
    val stars: Int = 0
)

data class Suspect(
    val name: String,
    val role: String,
    val description: String,
    val isGuilty: Boolean = false
)

data class Evidence(
    val name: String,
    val description: String,
    val iconRes: Int? = null
)
