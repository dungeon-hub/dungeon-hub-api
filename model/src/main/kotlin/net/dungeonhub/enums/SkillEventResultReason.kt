package net.dungeonhub.enums

/**
 * The reason why a skill event participant result is incomplete or invalid.
 */
enum class SkillEventResultReason {
    /** No profile snapshot close enough to the event start could be found. */
    NoStartingSnapshot,

    /** No profile snapshot close enough to the event end could be found. */
    NoEndingSnapshot,

    /** The participant has no starting XP because the starting capture never succeeded. */
    NoStartingData,

    /** The profile used at the event start could not be found in the ending snapshot. */
    EndingProfileNotFound,

    /** The participant is not a current member of the compared profile in a snapshot. */
    MemberNotFound,

    /** The gained XP was negative, so the result is not meaningful. */
    NegativeXpGain
}
