package net.dungeonhub.enums

/**
 * The reason why a skill event participant result is incomplete or invalid.
 */
enum class SkillEventResultReason {
    /** No profile snapshot close enough to the event start could be found. */
    NO_STARTING_SNAPSHOT,

    /** No profile snapshot close enough to the event end could be found. */
    NO_ENDING_SNAPSHOT,

    /** The participant has no starting XP because the starting capture never succeeded. */
    NO_STARTING_DATA,

    /** The profile used at the event start could not be found in the ending snapshot. */
    ENDING_PROFILE_NOT_FOUND,

    /** The participant is not a current member of the compared profile in a snapshot. */
    MEMBER_NOT_FOUND,

    /** The gained XP was negative, so the result is not meaningful. */
    NEGATIVE_XP_GAIN
}
