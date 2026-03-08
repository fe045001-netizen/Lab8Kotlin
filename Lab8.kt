// Step 1: Class to store a single comment (author + message)
class Comment(
    val userId: Int,
    val message: String
)

fun main() {

    // Step 2: List of comments (ordered, can contain many items)
    val comments: List<Comment> = listOf(
        Comment(5241, "Nice code"),
        Comment(6624, "Like it"),
        Comment(5224, "What’s going on?"),
        Comment(9001, "Check out my website"),
        Comment(8818, "Hello everyone :)")
    )

    // Step 3: Set of blocked users (unique ids, fast membership test)
    val blockedUserIds: Set<Int> = setOf(5224, 9001)

    // Step 4: Map of relationships (key = userId, value = relation)
    val userIdToRelation: Map<Int, String> = mapOf(
        5241 to "Friend",
        6624 to "Work Colleague"
    )

    // Step 5 + Step 6 + Step 7: Filter, find relation, then print
    for (comment in comments) {

        // If the author is NOT blocked, show the comment
        if (comment.userId !in blockedUserIds) {

            // Step 6: find relation by userId; if absent -> "unknown"
            val relation: String = userIdToRelation[comment.userId] ?: "unknown"

            // Step 7: print in required format
            println("Comment ${comment.message} from $relation")
        }
    }
}