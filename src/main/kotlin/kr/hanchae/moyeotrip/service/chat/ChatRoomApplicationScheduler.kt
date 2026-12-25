package kr.hanchae.moyeotrip.service.chat

import org.slf4j.LoggerFactory
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component
import java.time.LocalDateTime

/**
 * 호스트가 48시간 안에 응답하지 않은 참가 신청을 자동으로 거절한다.
 *
 * 서버가 여러 대라 같은 작업이 동시에 돈다. 신청마다 [ChatRoomService.autoRejectApplication] 이
 * 채팅방을 잠그고 상태를 다시 확인하므로 한 신청은 한 번만 처리된다.
 */
@Component
class ChatRoomApplicationScheduler(
    private val chatRoomService: ChatRoomService,
) {
    private val log = LoggerFactory.getLogger(javaClass)

    @Scheduled(cron = "0 */10 * * * *", zone = "Asia/Seoul")
    fun rejectUnansweredApplications() {
        val now = LocalDateTime.now()
        chatRoomService.startAutoRejectCountdown(now)
        chatRoomService.findAutoRejectTargets(now).forEach { target ->
            // 한 건이 실패해도 나머지는 처리한다. 실패한 신청은 다음 회차에 다시 시도한다.
            try {
                chatRoomService.autoRejectApplication(target.roomId, target.applicationId, now)
            } catch (exception: Exception) {
                log.warn("참가 신청 자동 거절에 실패했습니다. applicationId={}", target.applicationId, exception)
            }
        }
    }
}
