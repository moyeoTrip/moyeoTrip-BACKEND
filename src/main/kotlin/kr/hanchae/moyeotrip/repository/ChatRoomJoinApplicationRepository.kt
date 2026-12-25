package kr.hanchae.moyeotrip.repository

import kr.hanchae.moyeotrip.entity.chat.ChatRoomJoinApplication
import kr.hanchae.moyeotrip.entity.chat.JoinApplicationStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import java.time.LocalDate
import java.time.LocalDateTime

data class AutoRejectTarget(
    val roomId: Long,
    val applicationId: Long,
)

interface ChatRoomJoinApplicationRepository : JpaRepository<ChatRoomJoinApplication, Long> {
    fun existsByChatRoomIdAndUserIdAndStatusIn(
        chatRoomId: Long,
        userId: Long,
        statuses: Collection<JoinApplicationStatus>,
    ): Boolean

    fun findFirstByChatRoomIdAndUserIdAndStatusInOrderByCreatedDateTimeDescIdDesc(
        chatRoomId: Long,
        userId: Long,
        statuses: Collection<JoinApplicationStatus>,
    ): ChatRoomJoinApplication?

    fun findByIdAndChatRoomId(
        id: Long,
        chatRoomId: Long,
    ): ChatRoomJoinApplication?

    fun findAllByUserIdAndStatusInOrderByCreatedDateTimeDesc(
        userId: Long,
        statuses: Collection<JoinApplicationStatus>,
    ): List<ChatRoomJoinApplication>

    fun countByChatRoomIdAndStatus(
        chatRoomId: Long,
        status: JoinApplicationStatus,
    ): Long

    fun findAllByChatRoomIdAndStatusOrderByCreatedDateTimeAscIdAsc(
        chatRoomId: Long,
        status: JoinApplicationStatus,
    ): List<ChatRoomJoinApplication>

    // BE-17: 호스트의 거절 기록 조회. 거절 시각이 없는 과거 행도 섞이므로 신청 시각 내림차순으로 정렬한다.
    fun findAllByChatRoomIdAndStatusOrderByCreatedDateTimeDescIdDesc(
        chatRoomId: Long,
        status: JoinApplicationStatus,
    ): List<ChatRoomJoinApplication>

    fun findFirstByChatRoomIdAndStatusOrderByCreatedDateTimeAscIdAsc(
        chatRoomId: Long,
        status: JoinApplicationStatus,
    ): ChatRoomJoinApplication?

    /** 자동 거절 시각이 없는(이 기능 전에 들어온) 승인 대기 신청에 시각을 준다. 이미 있는 값은 바꾸지 않는다. */
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(
        "UPDATE ChatRoomJoinApplication a SET a.autoRejectDateTime = :autoRejectDateTime " +
            "WHERE a.status = kr.hanchae.moyeotrip.entity.chat.JoinApplicationStatus.PENDING AND a.autoRejectDateTime IS NULL",
    )
    fun fillMissingAutoRejectDateTime(autoRejectDateTime: LocalDateTime): Int

    /** 응답 시한이 지난 승인 대기 신청. 취소된 모집과 이미 끝난 여행은 뺀다. */
    @Query(
        "SELECT new kr.hanchae.moyeotrip.repository.AutoRejectTarget(r.id, a.id) " +
            "FROM ChatRoomJoinApplication a JOIN a.chatRoom r " +
            "WHERE a.status = kr.hanchae.moyeotrip.entity.chat.JoinApplicationStatus.PENDING " +
            "AND a.autoRejectDateTime <= :now " +
            "AND r.status <> kr.hanchae.moyeotrip.entity.chat.ChatRoomStatus.CANCELLED " +
            "AND COALESCE(r.endDate, r.startDate) >= :today " +
            "ORDER BY a.autoRejectDateTime, a.id",
    )
    fun findAutoRejectTargets(
        now: LocalDateTime,
        today: LocalDate,
    ): List<AutoRejectTarget>
}
