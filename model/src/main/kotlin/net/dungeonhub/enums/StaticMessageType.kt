package net.dungeonhub.enums

enum class StaticMessageType {
    ScoreLeaderboard,
    TotalLeaderboard,
    ReputationLeaderboard,
    TicketPanel,
    PriceMessage,
    /** A skill event announcement with join/leave/leaderboard buttons. The event id is stored in [StaticMessageModel.objectIds]. */
    SkillEventPanel
}
