import org.junit.Before
import org.junit.Test

class ChatServiceTest {

    @Before
    fun clearBeforeTest() {
        ChatService.clear()
    }

    @Test
    fun createMessage() {
        ChatService.deleteChat(1)

        ChatService.createMessage(1, 1, "Hi")

        assert(ChatService.getChats().isNotEmpty())
    }

    @Test
    fun unreadChats() {
        ChatService.deleteChat(2)

        ChatService.createMessage(2, 1, "Hi")

        assert(ChatService.getUnreadChatsCount() == 1)
    }

    @Test
    fun readMessages() {
        ChatService.deleteChat(3)

        ChatService.createMessage(3, 1, "Hi")

        ChatService.getMessages(3, 1)

        assert(ChatService.getUnreadChatsCount() == 0)
    }

    @Test
    fun deleteMessage() {
        ChatService.deleteChat(4)

        val msg = ChatService.createMessage(4, 1, "Hi")

        assert(ChatService.deleteMessage(4, msg.id))
    }

    @Test
    fun deleteChat() {
        ChatService.createMessage(5, 1, "Hi")

        assert(ChatService.deleteChat(5))
    }
}
