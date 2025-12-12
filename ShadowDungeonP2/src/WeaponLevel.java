/**
 * Enumeration representing the three weapon upgrade levels with their corresponding damage values
 */
public enum WeaponLevel {

    /** Standard weapon level with base damage */
    STANDARD(0, Integer.parseInt(ShadowDungeon.getGameProps().getProperty("weaponStandardDamage"))),
    /** Advanced weapon level with increased damage */
    ADVANCED(1, Integer.parseInt(ShadowDungeon.getGameProps().getProperty("weaponAdvanceDamage"))),
    /** Elite weapon level with maximum damage */
    ELITE(2, Integer.parseInt(ShadowDungeon.getGameProps().getProperty("weaponEliteDamage")));

    private final int level;
    private final int damage;

    /**
     * Constructs a weapon level with specified level number and damage
     * @param level The numeric level (0 for STANDARD, 1 for ADVANCED, 2 for ELITE)
     * @param damage The damage this weapon level deals per shot
     */
    WeaponLevel(int level, int damage) {
        this.level = level;
        this.damage = damage;
    }

    /**
     * Gets the damage value for this weapon level
     * @return The damage per shot
     */
    public int getDamage() {
        return damage;
    }

    /**
     * Gets the numeric level value
     * @return The level number (0, 1, or 2)
     */
    public int getLevel() {
        return level;
    }

    /**
     * Gets the next weapon level after upgrading, or returns ELITE if already at max level
     * @return The next weapon level
     */
    public WeaponLevel getNextLevel() {
        return switch (this) {
            case STANDARD -> ADVANCED;
            case ADVANCED -> ELITE;
            case ELITE -> ELITE;
        };
    }

}
