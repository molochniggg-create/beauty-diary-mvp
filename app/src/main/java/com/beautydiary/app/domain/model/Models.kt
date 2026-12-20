package com.beautydiary.app.domain.model

enum class ProfileType(val label: String) {
    CLIENT("Клиент"),
    MASTER("Мастер"),
    SALON("Салон")
}

enum class Category(val displayName: String) {
    TATTOO("Тату"),
    MANICURE("Маникюр"),
    PEDICURE("Педикюр"),
    HAIR("Причёски")
}

enum class Stage(val displayName: String) {
    FRESH("Свежее"),
    HEALING("Заживление"),
    HEALED("Зажившее")
}

enum class ReportReason(val label: String) {
    SPAM("Спам"),
    INAPPROPRIATE("Неприемлемый контент"),
    COPYRIGHT("Нарушение прав"),
    OTHER("Другое")
}

data class User(
    val id: String,
    val nickname: String,
    val profileType: ProfileType,
    val avatarUrl: String? = null
)

data class EntryPhoto(
    val url: String,
    val label: String? = null
)

data class DiaryEntry(
    val id: String,
    val title: String,
    val category: Category,
    val stage: Stage,
    val date: String,
    val photos: List<EntryPhoto> = emptyList()
)

data class CommentUi(
    val id: String,
    val authorName: String,
    val text: String,
    val createdAt: String
)

data class FeedPost(
    val id: String,
    val entry: DiaryEntry,
    val author: User,
    val master: User? = null,
    val likesCount: Int = 0,
    val isLiked: Boolean = false,
    val isBookmarked: Boolean = false,
    val comments: List<CommentUi> = emptyList()
)

data class PostUi(
    val post: FeedPost,
    val isHidden: Boolean = false
)

data class Report(
    val postId: String,
    val reason: ReportReason,
    val comment: String = ""
)[span_1](start_span)[span_1](end_span)
