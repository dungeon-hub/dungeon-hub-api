package net.dungeonhub.enums

/**
 * The finalization state of a skill event participant's result.
 */
enum class SkillEventResultStatus {
    /** The event has not finished yet, no final result exists. */
    Pending,

    /** Starting and ending XP could be determined and the gained XP is valid. The participant is ranked. */
    Ok,

    /** A reliable result could not be calculated because data was missing. The participant is not ranked. */
    Incomplete,

    /** The gained XP was negative, which indicates inconsistent data. The participant is not ranked. */
    Invalid
}
