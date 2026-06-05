package com.example.myapplication.model

data class PlayerProfile(
    val name: String = "Cadet",
    val rank: DetectiveRank = DetectiveRank.ROOKIE,
    val xp: Int = 0,
    val coins: Int = 0,
    val skills: Map<SkillType, Int> = SkillType.values().associateWith { 1 },
    val selectedPet: Pet? = null,
    val unlockedPets: List<Pet> = emptyList()
)

enum class SkillType {
    OBSERVATION, LOGIC, MEMORY, DEDUCTION
}

enum class Pet(val petName: String, val bonus: String, val cost: Int) {
    BISCUIT("Detective Dog (Biscuit)", "+10 seconds on timed puzzles", 300),
    SHERLOCK("Clue Cat (Sherlock)", "Highlights 1 extra hidden clue per scene", 400),
    ORACLE("Wise Owl (Oracle)", "One free hint per case per day", 600),
    VEX("Fox Investigator (Vex)", "Reveals suspect's truthfulness meter", 800)
}
