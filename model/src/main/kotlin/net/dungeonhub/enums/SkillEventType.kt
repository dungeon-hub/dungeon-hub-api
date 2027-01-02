package net.dungeonhub.enums

/**
 * The Hypixel SkyBlock skills a skill event can compete in. Mirrors the non-cosmetic skills of
 * `KnownSkill` in the hypixel-wrapper; the bot links each entry to its wrapper skill by name.
 */
enum class SkillEventType {
    CombatSkill,
    CarpentrySkill,
    ForagingSkill,
    TamingSkill,
    EnchantingSkill,
    FarmingSkill,
    MiningSkill,
    AlchemySkill,
    FishingSkill
}
