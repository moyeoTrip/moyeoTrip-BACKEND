package kr.hanchae.moyeotrip.service.chat

import kr.hanchae.moyeotrip.repository.AutoRejectTarget
import org.junit.jupiter.api.Test
import org.mockito.ArgumentMatchers.any
import org.mockito.ArgumentMatchers.eq
import org.mockito.Mockito.inOrder
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import java.time.LocalDateTime

class ChatRoomApplicationSchedulerTest {
    private val service = mock(ChatRoomService::class.java)
    private val scheduler = ChatRoomApplicationScheduler(service)

    @Test
    fun `시한을 채운 뒤 대상을 처리하고 한 건이 실패해도 나머지를 계속 처리한다`() {
        `when`(service.findAutoRejectTargets(anyDateTime()))
            .thenReturn(listOf(AutoRejectTarget(10L, 30L), AutoRejectTarget(11L, 31L)))
        `when`(service.autoRejectApplication(eq(10L), eq(30L), anyDateTime())).thenThrow(IllegalStateException("실패"))

        scheduler.rejectUnansweredApplications()

        val order = inOrder(service)
        order.verify(service).startAutoRejectCountdown(anyDateTime())
        order.verify(service).findAutoRejectTargets(anyDateTime())
        order.verify(service).autoRejectApplication(eq(10L), eq(30L), anyDateTime())
        order.verify(service).autoRejectApplication(eq(11L), eq(31L), anyDateTime())
    }

    private fun anyDateTime(): LocalDateTime = any(LocalDateTime::class.java) ?: LocalDateTime.now()
}
