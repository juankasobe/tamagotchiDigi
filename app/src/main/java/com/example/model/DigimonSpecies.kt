package com.example.model

enum class EvolutionStage(
    val displayName: String,
    val order: Int,
    val canBattle: Boolean,
    val canTrain: Boolean
) {
    EGG("Digitama", 0, canBattle = false, canTrain = false),
    BABY_I("Bebé I", 1, canBattle = false, canTrain = true),
    BABY_II("Bebé II", 2, canBattle = false, canTrain = true),
    ROOKIE("Novato", 3, canBattle = true, canTrain = true),
    CHAMPION("Campeón", 4, canBattle = true, canTrain = true),
    ULTIMATE("Definitivo", 5, canBattle = true, canTrain = true)
}

enum class DigimonSpecies(
    val displayName: String,
    val stage: EvolutionStage,
    val attribute: String,
    val basePower: Int,
    val minWeight: Int,
    val signatureAttack: String,
    val attackColorHex: Long,
    val description: String,
    val evolutionHint: String,
    val stageDurationMs: Long
) {
    DIGITAMA(
        displayName = "Digitama",
        stage = EvolutionStage.EGG,
        attribute = "Huevo",
        basePower = 0,
        minWeight = 1,
        signatureAttack = "Ninguno",
        attackColorHex = 0xFFFFB74D,
        description = "Un huevo digital tibio con manchas naranjas. Pronto nacerá tu compañero.",
        evolutionHint = "Espera unos instantes o toca el botón B para darle calor y acelerar la eclosión.",
        stageDurationMs = 35_000L
    ),
    BOTAMON(
        displayName = "Botamon",
        stage = EvolutionStage.BABY_I,
        attribute = "Libre",
        basePower = 12,
        minWeight = 5,
        signatureAttack = "Burbujas",
        attackColorHex = 0xFF81D4FA,
        description = "Digimon recién nacido cubierto de pelaje negro suave y ojos amarillos curiosos.",
        evolutionHint = "Aliméntalo con carne y mantén limpio su espacio para que crezca a Koromon.",
        stageDurationMs = 90_000L
    ),
    KOROMON(
        displayName = "Koromon",
        stage = EvolutionStage.BABY_II,
        attribute = "Libre",
        basePower = 24,
        minWeight = 10,
        signatureAttack = "Burbujas Ácidas",
        attackColorHex = 0xFFF48FB1,
        description = "Pequeño Digimon rosado muy activo con orejas caídas y gran apetito.",
        evolutionHint = "Cuídalo con cariño y entrena su fuerza para evolucionar a Agumon.",
        stageDurationMs = 180_000L
    ),
    AGUMON(
        displayName = "Agumon",
        stage = EvolutionStage.ROOKIE,
        attribute = "Vacuna",
        basePower = 48,
        minWeight = 20,
        signatureAttack = "Flama Bebé",
        attackColorHex = 0xFFFF6D00,
        description = "Dinosaurio naranja valiente con garras afiladas que escupe pequeñas bolas de fuego.",
        evolutionHint = "Tus cuidados diarios, entrenamientos y victorias decidirán su forma Campeón.",
        stageDurationMs = 4 * 60 * 60 * 1000L // 4h real time, accelerated by active care & training
    ),
    GREYMON(
        displayName = "Greymon",
        stage = EvolutionStage.CHAMPION,
        attribute = "Vacuna",
        basePower = 88,
        minWeight = 35,
        signatureAttack = "Mega Flama",
        attackColorHex = 0xFFFF3D00,
        description = "Dinosaurio poderoso con rayas azules y casco óseo de tres cuernos.",
        evolutionHint = "Desde Agumon: 0-1 fallos de cuidado, 4+ entrenamientos y al menos 65% de victorias.",
        stageDurationMs = 8 * 60 * 60 * 1000L
    ),
    TYRANOMON(
        displayName = "Tyranomon",
        stage = EvolutionStage.CHAMPION,
        attribute = "Datos",
        basePower = 78,
        minWeight = 32,
        signatureAttack = "Aliento Ígneo",
        attackColorHex = 0xFFFF5252,
        description = "Digimon dinosaurio escarlata de gran resistencia, leal y fácil de entrenar.",
        evolutionHint = "Desde Agumon: 1-3 fallos de cuidado y entrenamiento constante (2+ sesiones).",
        stageDurationMs = 8 * 60 * 60 * 1000L
    ),
    MERAMON(
        displayName = "Meramon",
        stage = EvolutionStage.CHAMPION,
        attribute = "Datos",
        basePower = 82,
        minWeight = 28,
        signatureAttack = "Puño Ardiente",
        attackColorHex = 0xFFFFAB00,
        description = "Guerrero elemental envuelto en llamas incandescentes nacidas de la red.",
        evolutionHint = "Desde Agumon: entrenamiento intenso (5+ sesiones) con cuidados algo irregulares (2-4 fallos).",
        stageDurationMs = 8 * 60 * 60 * 1000L
    ),
    DEVIMON(
        displayName = "Devimon",
        stage = EvolutionStage.CHAMPION,
        attribute = "Virus",
        basePower = 86,
        minWeight = 30,
        signatureAttack = "Garra Mortal",
        attackColorHex = 0xFFAA00FF,
        description = "Ángel caído de alas oscuras con gran poder ofensivo nacido de combates duros.",
        evolutionHint = "Desde Agumon: 3+ batallas con buen ataque pero descuidos frecuentes (4+ fallos).",
        stageDurationMs = 8 * 60 * 60 * 1000L
    ),
    NUMEMON(
        displayName = "Numemon",
        stage = EvolutionStage.CHAMPION,
        attribute = "Virus",
        basePower = 44,
        minWeight = 22,
        signatureAttack = "Lanzamiento Lodo",
        attackColorHex = 0xFF9CCC65,
        description = "Digimon babosa amante de los lugares húmedos. ¡Aún puede redimirse en Monzaemon!",
        evolutionHint = "Desde Agumon: muchos fallos de cuidado o poca higiene y poco entrenamiento.",
        stageDurationMs = 8 * 60 * 60 * 1000L
    ),
    METALGREYMON(
        displayName = "MetalGreymon",
        stage = EvolutionStage.ULTIMATE,
        attribute = "Vacuna",
        basePower = 135,
        minWeight = 45,
        signatureAttack = "Giga Destructor",
        attackColorHex = 0xFF00E5FF,
        description = "Forma definitiva mecanizada con casco metálico, alas púrpuras y garra tridente.",
        evolutionHint = "Desde Greymon o Tyranomon: 0-2 fallos, 6+ entrenamientos y ≥75% de victorias en 5+ batallas.",
        stageDurationMs = Long.MAX_VALUE
    ),
    MAMEMON(
        displayName = "Mamemon",
        stage = EvolutionStage.ULTIMATE,
        attribute = "Datos",
        basePower = 122,
        minWeight = 18,
        signatureAttack = "Bomba Sonrisa",
        attackColorHex = 0xFFFFEA00,
        description = "Pequeña esfera de acero con guantes de boxeo rojos y una fuerza descomunal.",
        evolutionHint = "Desde Tyranomon, Meramon o Devimon: 4+ entrenamientos y ≥60% de victorias.",
        stageDurationMs = Long.MAX_VALUE
    ),
    MONZAEMON(
        displayName = "Monzaemon",
        stage = EvolutionStage.ULTIMATE,
        attribute = "Vacuna",
        basePower = 128,
        minWeight = 40,
        signatureAttack = "Ataque Corazón",
        attackColorHex = 0xFFFF4081,
        description = "Misterioso oso de peluche amarillo que emana alegría cuando un Numemon recibe amor.",
        evolutionHint = "Desde Numemon: redención con ≤1 fallo en su etapa, buena higiene y ≥65% de victorias.",
        stageDurationMs = Long.MAX_VALUE
    );

    fun canEvolveFurther(): Boolean = stage != EvolutionStage.ULTIMATE
}

enum class RivalDigimon(
    val displayName: String,
    val stageLabel: String,
    val power: Int,
    val attackName: String,
    val attackColorHex: Long,
    val difficultyStars: Int
) {
    BETAMON(
        displayName = "Betamon",
        stageLabel = "Novato",
        power = 38,
        attackName = "Choque Eléctrico",
        attackColorHex = 0xFF40C4FF,
        difficultyStars = 1
    ),
    GAZIMON(
        displayName = "Gazimon",
        stageLabel = "Novato",
        power = 54,
        attackName = "Aliento Sombrío",
        attackColorHex = 0xFFCE93D8,
        difficultyStars = 2
    ),
    OGREMON(
        displayName = "Ogremon",
        stageLabel = "Campeón",
        power = 76,
        attackName = "Garrote Hueso",
        attackColorHex = 0xFFFFAB40,
        difficultyStars = 3
    ),
    KUWAGAMON(
        displayName = "Kuwagamon",
        stageLabel = "Campeón",
        power = 96,
        attackName = "Tijera Garra",
        attackColorHex = 0xFFFF5252,
        difficultyStars = 4
    ),
    ANDROMON(
        displayName = "Andromon",
        stageLabel = "Definitivo",
        power = 124,
        attackName = "Espada Espiral",
        attackColorHex = 0xFF18FFFF,
        difficultyStars = 5
    )
}

enum class ShellTheme(
    val id: String,
    val label: String,
    val primaryHex: Long,
    val darkHex: Long,
    val highlightHex: Long,
    val accentHex: Long,
    val buttonHex: Long,
    val buttonBorderHex: Long
) {
    CRIMSON_BRICK(
        id = "crimson",
        label = "Rojo Ladrillo",
        primaryHex = 0xFFB83227,
        darkHex = 0xFF7D1D16,
        highlightHex = 0xFFD9534F,
        accentHex = 0xFFE9B44C,
        buttonHex = 0xFFF2D16B,
        buttonBorderHex = 0xFFB58E2B
    ),
    CLASSIC_STEEL(
        id = "steel",
        label = "Gris 1997",
        primaryHex = 0xFF4E5663,
        darkHex = 0xFF2F3540,
        highlightHex = 0xFF6E7889,
        accentHex = 0xFFE5534B,
        buttonHex = 0xFFE5C158,
        buttonBorderHex = 0xFFA6862A
    ),
    DIGITAL_COBALT(
        id = "cobalt",
        label = "Azul Digital",
        primaryHex = 0xFF1E4E79,
        darkHex = 0xFF102E4A,
        highlightHex = 0xFF3373AD,
        accentHex = 0xFF63D2FF,
        buttonHex = 0xFFF4D35E,
        buttonBorderHex = 0xFFB09024
    );

    companion object {
        fun fromId(id: String): ShellTheme = entries.find { it.id == id } ?: CRIMSON_BRICK
    }
}

enum class LcdIcon(
    val index: Int,
    val shortLabel: String,
    val isTopRow: Boolean
) {
    STATUS(0, "ESTADO", true),
    FEED(1, "COMIDA", true),
    TRAIN(2, "ENTRENO", true),
    BATTLE(3, "BATALLA", true),
    CLEAN(4, "BAÑO", false),
    LIGHTS(5, "LUZ", false),
    MEDICINE(6, "CURAR", false),
    EVOLUTION(7, "EVOL.", false);

    companion object {
        val topRow: List<LcdIcon> = entries.filter { it.isTopRow }
        val bottomRow: List<LcdIcon> = entries.filter { !it.isTopRow }
    }
}
