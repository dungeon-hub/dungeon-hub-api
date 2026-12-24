package net.dungeonhub.enums

/**
 * The lifecycle status of a skill event.
 */
enum class SkillEventStatus {
    /** The event was created but has not started yet. Participants can still join or leave. */
    SCHEDULED,

    /** The event is running. Starting XP has been captured for the participants. */
    ACTIVE,

    /** The event has ended and the final results are available. */
    FINISHED,

    /** The event was cancelled before it finished. */
    CANCELLED
}
