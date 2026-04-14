data class Message(
    val id: Int,
    val fromId: Int,
    val text: String,
    val isRead: Boolean = false
)

data class Chat(
    val userId: Int,
    val messages: MutableList<Message> = mutableListOf()
)

object ChatService {

    private val chats = mutableListOf<Chat>()
    private var nextMessageId = 1

    fun createMessage(userId: Int, fromId: Int, text: String): Message {
        val chat = chats.find { it.userId == userId }
            ?: Chat(userId).also { chats.add(it) }

        val message = Message(
            id = nextMessageId++,
            fromId = fromId,
            text = text
        )

        chat.messages.add(message)
        return message
    }

    fun getChats(): List<Chat> = chats

    fun getUnreadChatsCount(): Int =
        chats.count { chat ->
            chat.messages.any { !it.isRead }
        }

    fun getLastMessages(): List<String> =
        chats.map { chat ->
            chat.messages.lastOrNull()?.text ?: "нет сообщений"
        }

    fun getMessages(userId: Int, count: Int): List<Message> {
        val chat = chats.find { it.userId == userId } ?: return emptyList()

        val messages = chat.messages.takeLast(count)

        chat.messages.replaceAll {
            if (it in messages) it.copy(isRead = true) else it
        }

        return messages
    }

    fun deleteMessage(userId: Int, messageId: Int): Boolean {
        val chat = chats.find { it.userId == userId } ?: return false

        val removed = chat.messages.removeIf { it.id == messageId }

        if (chat.messages.isEmpty()) {
            chats.remove(chat)
        }

        return removed
    }

    fun deleteChat(userId: Int): Boolean {
        return chats.removeIf { it.userId == userId }
    }

    fun clear() {
        chats.clear()
        nextMessageId = 1
    }

}

fun main() {

    // создаём сообщения (чаты создаются автоматически)
    ChatService.createMessage(1, 100, "Hi")
    ChatService.createMessage(1, 100, "How are you?")

    ChatService.createMessage(2, 200, "Hello")

    // список чатов
    println("Chats:")
    println(ChatService.getChats())

    // непрочитанные чаты
    println("Unread chats: ${ChatService.getUnreadChatsCount()}")

    // последние сообщения
    println("Last messages:")
    println(ChatService.getLastMessages())

    // получаем сообщения (и они становятся прочитанными)
    println("Messages from chat 1:")
    println(ChatService.getMessages(1, 10))

    // теперь непрочитанных меньше
    println("Unread chats after reading: ${ChatService.getUnreadChatsCount()}")

    // удаляем сообщение
    val msg = ChatService.createMessage(3, 300, "Delete me")
    ChatService.deleteMessage(3, msg.id)

    // удаляем чат
    ChatService.deleteChat(2)

    println("Chats after delete:")
    println(ChatService.getChats())
}