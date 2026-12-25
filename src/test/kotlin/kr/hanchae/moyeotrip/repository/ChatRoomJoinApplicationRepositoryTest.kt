package kr.hanchae.moyeotrip.repository

import jakarta.persistence.EntityManager
import kr.hanchae.moyeotrip.entity.chat.ChatRoom
import kr.hanchae.moyeotrip.entity.chat.ChatRoomJoinApplication
import kr.hanchae.moyeotrip.entity.chat.ChatRoomStatus
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import java.time.LocalDate
import java.time.LocalDateTime

class ChatRoomJoinApplicationRepositoryTest : RepositoryIntegrationTestSupport() {
    @Autowired
    private lateinit var entityManager: EntityManager

    @Autowired
    private lateinit var applicationRepository: ChatRoomJoinApplicationRepository

    private val today = LocalDate.now()

    @Test
    fun `시한이 지난 승인 대기 신청만 자동 거절 대상으로 조회한다`() {
        val recruiting = apply(savedRoom())
        val confirmed = apply(savedRoom(status = ChatRoomStatus.CONFIRMED))
        val startingToday = apply(savedRoom(startDate = today, status = ChatRoomStatus.CONFIRMED))
        val waitlisted = apply(savedRoom()).also { it.moveToWaitlist() }
        val rejected = apply(savedRoom()).also { it.reject() }
        val cancelled = apply(savedRoom().also { it.cancel(LocalDateTime.now()) })
        val ended = apply(savedRoom(startDate = today.minusDays(1), status = ChatRoomStatus.CONFIRMED))
        applicationRepository.flush()
        val mine = listOf(recruiting, confirmed, startingToday, waitlisted, rejected, cancelled, ended).map { it.id }

        val before = applicationRepository.findAutoRejectTargets(LocalDateTime.now().plusHours(47), today)
        val after = applicationRepository.findAutoRejectTargets(LocalDateTime.now().plusHours(49), today)

        assertEquals(emptyList<Long>(), before.map { it.applicationId }.filter(mine::contains))
        assertEquals(
            listOf(recruiting, confirmed, startingToday).map { AutoRejectTarget(it.chatRoom.id, it.id) }.toSet(),
            after.filter { it.applicationId in mine }.toSet(),
        )
    }

    @Test
    fun `이 기능 전에 들어온 신청은 바로 거절하지 않고 그때부터 48시간을 준다`() {
        val old = apply(savedRoom())
        val recent = apply(savedRoom())
        applicationRepository.flush()
        val recentDeadline = recent.autoRejectDateTime!!
        entityManager
            .createNativeQuery(
                "UPDATE chat_room_join_applications SET auto_reject_datetime = NULL, " +
                    "created_datetime = created_datetime - INTERVAL '30' DAY WHERE id = :id",
            ).setParameter("id", old.id)
            .executeUpdate()
        val now = LocalDateTime.now()

        applicationRepository.fillMissingAutoRejectDateTime(now.plusHours(48))
        // 다음 회차나 다른 서버가 다시 불러도 시한이 뒤로 밀리지 않는다.
        applicationRepository.fillMissingAutoRejectDateTime(now.plusHours(96))

        fun targetsAt(time: LocalDateTime) = applicationRepository.findAutoRejectTargets(time, today).map { it.applicationId }
        assertEquals(false, old.id in targetsAt(now))
        assertEquals(true, old.id in targetsAt(now.plusHours(49)))
        val reloaded = applicationRepository.findById(recent.id).orElseThrow().autoRejectDateTime!!
        assertEquals(recentDeadline.withNano(0), reloaded.withNano(0))
    }

    private fun savedRoom(
        startDate: LocalDate = today.plusDays(10),
        status: ChatRoomStatus = ChatRoomStatus.RECRUITING,
    ): ChatRoom = savedRoom(savedUser(), savedCourse(), startDate = startDate, status = status)

    private fun apply(room: ChatRoom): ChatRoomJoinApplication =
        applicationRepository.saveAndFlush(
            ChatRoomJoinApplication(chatRoom = room, user = savedUser(), applicationMessage = "함께 가고 싶어요"),
        )
}
