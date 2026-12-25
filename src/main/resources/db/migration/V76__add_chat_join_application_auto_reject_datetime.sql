-- 호스트가 48시간 안에 응답하지 않은 참가 신청을 자동으로 거절하기 위한 시각.
-- 이미 대기 중인 신청은 여기서 채우지 않고 NULL 로 둔다. 서버가 처음 도는 자동 거절 작업에서 그때부터 48시간을 준다.
-- 신청 시각으로 채우면 배포하는 순간 오래된 신청이 한꺼번에 거절되고 알림이 나간다.
ALTER TABLE chat_room_join_applications ADD auto_reject_datetime TIMESTAMP;

CREATE INDEX ix_chat_applications_auto_reject ON chat_room_join_applications(status, auto_reject_datetime);
