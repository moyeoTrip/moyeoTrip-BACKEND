package kr.hanchae.moyeotrip.exception

import org.springframework.http.HttpStatus

enum class ErrorCode(
    val httpStatus: HttpStatus,
    val code: Int,
    val errorMessage: String,
) {
    // 요청을 잘못했을 때는 40000부터 시작
    BAD_REQUEST(HttpStatus.BAD_REQUEST, 40000, "잘못된 요청입니다."),
    INVALID_REFRESH_TOKEN(HttpStatus.BAD_REQUEST, 40001, "유효하지 않은 RefreshToken 입니다."),
    INVALID_AUTH_PROVIDER(HttpStatus.BAD_REQUEST, 40002, "지원하지 않거나 유효하지 않은 Firebase 로그인 제공자입니다."),
    INVALID_NICKNAME_SELECTION(HttpStatus.BAD_REQUEST, 40003, "닉네임 선택이 만료되었거나 발급된 후보와 일치하지 않습니다."),
    INVALID_KAKAO_REDIRECT_URI(HttpStatus.BAD_REQUEST, 40004, "허용되지 않은 카카오 redirect URI입니다."),
    TOURISM_COURSE_CONTENT_NOT_LISTED(HttpStatus.BAD_REQUEST, 40005, "코스 관광 콘텐츠는 여행지 목록에서 조회할 수 없습니다."),
    TRAVEL_COURSE_RATING_NOT_ALLOWED(HttpStatus.BAD_REQUEST, 40006, "완료한 여행의 참가자만 코스를 평가할 수 있습니다."),
    INVALID_TRAVEL_COURSE_SCHEDULE(HttpStatus.BAD_REQUEST, 40007, "여행 일차마다 방문지를 최소 2개 편성해야 합니다."),
    INVALID_TRIP_SCHEDULE(HttpStatus.BAD_REQUEST, 40008, "당일치기는 종료 날짜 없이 시간을, 1박 이상은 종료 날짜만 입력해야 합니다."),
    INVALID_CHAT_ROOM_AGE_RESTRICTION(HttpStatus.BAD_REQUEST, 40009, "최소 나이는 최대 나이보다 작거나 같아야 합니다."),
    CHAT_JOIN_APPLICATION_MESSAGE_REQUIRED(HttpStatus.BAD_REQUEST, 40010, "수동 승인 모임은 호스트에게 전할 말을 입력해야 합니다."),
    MINIMUM_SIGNUP_AGE_NOT_MET(HttpStatus.BAD_REQUEST, 40011, "만 19세 이상만 가입할 수 있습니다."),
    REQUIRED_TERMS_NOT_AGREED(HttpStatus.BAD_REQUEST, 40012, "필수 약관에 모두 동의해야 회원가입할 수 있습니다."),
    INVALID_TERMS_AGREEMENT(HttpStatus.BAD_REQUEST, 40013, "현재 가입에 사용할 수 없는 약관이 포함되어 있습니다."),
    INVALID_INTERESTED_REGION_SELECTION(HttpStatus.BAD_REQUEST, 40014, "관심 지역으로 선택할 수 없는 지역 ID가 포함되어 있습니다."),
    INVALID_TRAVEL_STYLE_SELECTION(HttpStatus.BAD_REQUEST, 40015, "선택할 수 없는 여행 스타일 ID가 포함되어 있습니다."),
    FCM_TOKEN_BLANK(HttpStatus.BAD_REQUEST, 40016, "FCM 토큰은 공백일 수 없습니다."),
    NOT_CHAT_ROOM_KICK_NOTIFICATION(HttpStatus.BAD_REQUEST, 40017, "강퇴 알림이 아니므로 강퇴 이력을 조회할 수 없습니다."),
    INVALID_DO_NOT_DISTURB_CONFIGURATION(HttpStatus.BAD_REQUEST, 40018, "방해 금지 사용 시 시작·종료 시간과 요일을 모두 설정해야 합니다."),
    INVALID_MEETING_INFORMATION(HttpStatus.BAD_REQUEST, 40019, "집합 좌표는 위도와 경도를 함께 입력하고 집합일은 여행 시작일 이하여야 합니다."),
    KICK_REASON_BLANK(HttpStatus.BAD_REQUEST, 40020, "강퇴 사유는 공백일 수 없습니다."),
    NOTICE_CONTENT_BLANK(HttpStatus.BAD_REQUEST, 40021, "공지 내용은 공백일 수 없습니다."),
    MENTIONED_USER_NOT_PARTICIPANT(HttpStatus.BAD_REQUEST, 40022, "멘션한 사용자 중 채팅방 참여자가 아닌 사용자가 있습니다."),
    INVALID_CHAT_IMAGE(HttpStatus.BAD_REQUEST, 40023, "채팅 이미지는 비어 있지 않은 20MB 이하 이미지 파일만 공유할 수 있습니다."),
    CHAT_ROOM_MEETING_LOCATION_NOT_SET(HttpStatus.BAD_REQUEST, 40024, "호스트가 채팅방 집합 위치 좌표를 등록하지 않았습니다."),
    DUPLICATE_CHAT_POLL_OPTION(HttpStatus.BAD_REQUEST, 40025, "투표 선택지는 중복될 수 없습니다."),
    INVALID_FEED_IMAGE_COUNT(HttpStatus.BAD_REQUEST, 40026, "피드 사진은 1장 이상 10장 이하로 등록해야 합니다."),
    INVALID_FEED_IMAGE(HttpStatus.BAD_REQUEST, 40027, "피드 사진은 비어 있지 않은 20MB 이하 이미지 파일이어야 합니다."),
    TRAVEL_COMPANION_REVIEW_TARGET_INVALID(HttpStatus.BAD_REQUEST, 40028, "자기 자신 또는 여행에 참여하지 않은 사용자는 동행자로 평가할 수 없습니다."),
    SELF_FRIEND_REQUEST_NOT_ALLOWED(HttpStatus.BAD_REQUEST, 40029, "자기 자신에게 친구 요청을 보낼 수 없습니다."),
    ALREADY_FRIEND(HttpStatus.BAD_REQUEST, 40030, "이미 친구인 사용자입니다."),
    REVERSE_FRIEND_REQUEST_EXISTS(HttpStatus.BAD_REQUEST, 40031, "상대방이 보낸 친구 요청을 먼저 처리해 주세요."),
    SELF_BLOCK_NOT_ALLOWED(HttpStatus.BAD_REQUEST, 40032, "자기 자신을 차단할 수 없습니다."),
    MALFORMED_REQUEST_BODY(HttpStatus.BAD_REQUEST, 40033, "요청 본문의 JSON 형식이 올바르지 않습니다."),
    INVALID_MINIMUM_PARTICIPANTS(HttpStatus.BAD_REQUEST, 40034, "최소 출발 인원은 3명 이상이며 최대 참가 인원 이하여야 합니다."),
    PAST_CHAT_ROOM_START_DATE(HttpStatus.BAD_REQUEST, 40035, "여행 시작일은 오늘 또는 미래 날짜여야 합니다."),
    INVALID_RECRUITMENT_DEADLINE(HttpStatus.BAD_REQUEST, 40036, "모집 마감일은 여행 시작 3일 전까지만 정할 수 있어요."),
    INVALID_TOURISM_IMAGE_URL(HttpStatus.BAD_REQUEST, 40037, "관광 이미지 URL은 공식 VisitKorea HTTPS 이미지 주소여야 합니다."),
    PAST_RECRUITMENT_DEADLINE_DATE(HttpStatus.BAD_REQUEST, 40038, "모집 마감일은 오늘 또는 미래 날짜여야 합니다."),
    SELF_FEED_REPORT_NOT_ALLOWED(HttpStatus.BAD_REQUEST, 40039, "본인이 작성한 피드는 신고할 수 없습니다."),
    INVALID_MAP_SEARCH_AREA(HttpStatus.BAD_REQUEST, 40040, "위도, 경도 또는 검색 반경이 유효하지 않습니다."),
    CHAT_ROOM_THUMBNAIL_REQUIRED(HttpStatus.BAD_REQUEST, 40041, "채팅방 썸네일 이미지는 필수입니다."),
    INVALID_CHAT_ROOM_THUMBNAIL(HttpStatus.BAD_REQUEST, 40042, "채팅방 썸네일은 비어 있지 않은 20MB 이하 이미지 파일이어야 합니다."),
    INVALID_CHAT_JOIN_APPLICATION_MESSAGE(HttpStatus.BAD_REQUEST, 40043, "참가 신청 한마디는 공백을 제외하고 10자 이상 200자 이하여야 합니다."),
    SELF_CHAT_ROOM_REPORT_NOT_ALLOWED(HttpStatus.BAD_REQUEST, 40044, "본인이 개설한 모집은 신고할 수 없습니다."),
    SELF_USER_REPORT_NOT_ALLOWED(HttpStatus.BAD_REQUEST, 40045, "자기 자신은 신고할 수 없습니다."),
    SELF_FEED_COMMENT_REPORT_NOT_ALLOWED(HttpStatus.BAD_REQUEST, 40046, "본인이 작성한 댓글은 신고할 수 없습니다."),
    PAST_MEETING_DATE(HttpStatus.BAD_REQUEST, 40047, "집합 날짜는 오늘부터 고를 수 있어요."),
    INVALID_EMAIL_FORMAT(HttpStatus.BAD_REQUEST, 40048, "이메일 주소를 다시 확인해 주세요."),

    // UNAUTHORIZED는 40100부터 시작
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, 40100, "인증되지 않은 사용자입니다."),
    INVALID_FIREBASE_TOKEN(HttpStatus.UNAUTHORIZED, 40101, "유효하지 않은 Firebase ID 토큰입니다."),
    KAKAO_CLIENT_EXCEPTION(HttpStatus.UNAUTHORIZED, 40102, "유효하지 않은 카카오 액세스 토큰입니다."),
    INVALID_KAKAO_APP(HttpStatus.UNAUTHORIZED, 40103, "다른 카카오 애플리케이션에서 발급된 액세스 토큰입니다."),
    INVALID_KAKAO_AUTHORIZATION_CODE(HttpStatus.UNAUTHORIZED, 40104, "유효하지 않거나 만료된 카카오 인가 코드입니다."),

    // FORBIDDEN는 40300부터 시작
    FORBIDDEN(HttpStatus.FORBIDDEN, 40300, "접근 권한이 없습니다."),
    CHAT_ROOM_NOT_PARTICIPANT(HttpStatus.FORBIDDEN, 40301, "사용자가 채팅방에 참여하고 있지 않습니다."),
    CHAT_ROOM_JOIN_CONDITION_NOT_MET(HttpStatus.FORBIDDEN, 40302, "모임의 성별 또는 나이 조건을 충족하지 않습니다."),
    TRAVEL_COURSE_OWNER_REQUIRED(HttpStatus.FORBIDDEN, 40303, "해당 여행 코스를 공개할 호스트가 아닙니다."),
    COMPLETED_TRIP_FEED_REQUIRED(HttpStatus.FORBIDDEN, 40304, "여행이 완료되지 않아 피드를 작성할 수 없습니다."),
    USER_BLOCK_RELATIONSHIP(HttpStatus.FORBIDDEN, 40305, "차단 관계인 사용자와는 이 작업을 할 수 없습니다."),
    FEED_NOT_VISIBLE_TO_USER(HttpStatus.FORBIDDEN, 40306, "이 피드는 현재 사용자에게 공개되지 않았습니다."),
    CHAT_ROOM_HOST_REQUIRED(HttpStatus.FORBIDDEN, 40307, "채팅방 호스트만 이 작업을 할 수 있습니다."),

    // 리소스 NOT FOUND는 40400부터 시작
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, 40400, "해당 유저를 찾을 수 없습니다."),
    PROFILE_IMAGE_NOT_FOUND(HttpStatus.NOT_FOUND, 40401, "선택할 수 있는 프로필 이미지를 찾을 수 없습니다."),
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, 40402, "요청한 리소스를 찾을 수 없습니다."),
    TRAVEL_COURSE_NOT_FOUND(HttpStatus.NOT_FOUND, 40403, "공개된 여행 코스를 찾을 수 없습니다."),
    CHAT_JOIN_APPLICATION_NOT_FOUND(HttpStatus.NOT_FOUND, 40404, "참가 신청을 찾을 수 없습니다."),
    CHAT_ROOM_NOT_FOUND(HttpStatus.NOT_FOUND, 40405, "채팅방을 찾을 수 없습니다."),
    CHAT_ROOM_MEMBER_NOT_FOUND(HttpStatus.NOT_FOUND, 40406, "채팅방 멤버를 찾을 수 없습니다."),
    CHAT_ROOM_NO_MESSAGES(HttpStatus.NOT_FOUND, 40407, "채팅방에 메시지가 없습니다."),
    TOURISM_CONTENT_NOT_FOUND(HttpStatus.NOT_FOUND, 40408, "관광 콘텐츠를 찾을 수 없습니다."),
    TOURISM_CONTENT_TYPE_NOT_FOUND(HttpStatus.NOT_FOUND, 40409, "관광 콘텐츠 타입을 찾을 수 없습니다."),
    NOTIFICATION_NOT_FOUND(HttpStatus.NOT_FOUND, 40410, "알림을 찾을 수 없습니다."),
    CHAT_ROOM_NOTICE_NOT_FOUND(HttpStatus.NOT_FOUND, 40411, "채팅방 공지를 찾을 수 없습니다."),

    TRAVEL_COURSE_TAG_NOT_FOUND(HttpStatus.NOT_FOUND, 40412, "여행 코스 태그를 찾을 수 없습니다."),
    AGREEMENT_TERM_NOT_FOUND(HttpStatus.NOT_FOUND, 40413, "현재 활성 상태인 약관을 찾을 수 없습니다."),
    CHAT_POLL_NOT_FOUND(HttpStatus.NOT_FOUND, 40414, "해당 채팅방의 투표 메시지를 찾을 수 없습니다."),
    CHAT_POLL_OPTION_NOT_FOUND(HttpStatus.NOT_FOUND, 40415, "해당 투표의 선택지를 찾을 수 없습니다."),
    CHAT_REPLY_MESSAGE_NOT_FOUND(HttpStatus.NOT_FOUND, 40416, "답글을 달 원본 채팅 메시지를 찾을 수 없습니다."),
    FEED_NOT_FOUND(HttpStatus.NOT_FOUND, 40417, "피드를 찾을 수 없습니다."),
    FEED_PARENT_COMMENT_NOT_FOUND(HttpStatus.NOT_FOUND, 40418, "답글을 달 원본 댓글을 찾을 수 없습니다."),
    FRIEND_REQUEST_NOT_FOUND(HttpStatus.NOT_FOUND, 40419, "친구 요청을 찾을 수 없습니다."),
    FRIENDSHIP_NOT_FOUND(HttpStatus.NOT_FOUND, 40420, "친구 관계를 찾을 수 없습니다."),
    TRAVEL_COMPANION_NOT_FOUND(HttpStatus.NOT_FOUND, 40421, "해당 여행에서 평가할 동행자 기록을 찾을 수 없습니다."),
    FEED_COMMENT_NOT_FOUND(HttpStatus.NOT_FOUND, 40422, "피드 댓글을 찾을 수 없습니다."),
    CHAT_MESSAGE_NOT_FOUND(HttpStatus.NOT_FOUND, 40423, "채팅 메시지를 찾을 수 없습니다."),

    // METHOD NOT ALLOWED는 40500부터 시작
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, 40500, "지원하지 않는 HTTP 메서드입니다."),

    // 리소스 충돌은 40900부터 시작
    ALREADY_EXIST_NICKNAME(HttpStatus.CONFLICT, 40900, "이미 사용중인 닉네임입니다."),
    ALREADY_EXIST_PROVIDER_USER_ID(HttpStatus.CONFLICT, 40901, "이미 존재하는 유저입니다."),
    USER_INFO_REQUIRED(HttpStatus.CONFLICT, 40902, "추가 정보 입력이 필요합니다.(닉네임, 성별, 생년월일)"),
    AUTH_IDENTITY_ALREADY_LINKED(HttpStatus.CONFLICT, 40903, "이미 다른 계정으로 가입이 되어있습니다"),
    AUTH_PROVIDER_ALREADY_LINKED(HttpStatus.CONFLICT, 40904, "해당 로그인 제공자가 이미 연결되어 있습니다."),
    CHAT_ROOM_CLOSED(HttpStatus.CONFLICT, 40905, "모집이 종료된 채팅방입니다."),
    CHAT_ROOM_ALREADY_JOINED(HttpStatus.CONFLICT, 40906, "이미 참가했거나 대기 중인 채팅방입니다."),
    CHAT_ROOM_NOT_JOINED(HttpStatus.CONFLICT, 40907, "참가하거나 대기 중인 채팅방이 아닙니다."),
    INVALID_TRAVEL_COURSE_SELECTION(HttpStatus.CONFLICT, 40909, "공개 코스 하나 또는 직접 구성한 코스 중 하나만 선택해야 합니다."),
    INVALID_CHAT_ROOM_STATUS(HttpStatus.CONFLICT, 40910, "변경할 수 없는 여행 상태입니다."),
    CHAT_DISABLED(HttpStatus.CONFLICT, 40911, "종료된 방에서는 채팅할 수 없습니다."),
    TRAVEL_COURSE_NOT_EDITABLE(HttpStatus.CONFLICT, 40912, "여행 확정 전의 커스텀 코스만 호스트가 수정할 수 있습니다."),
    MEETING_INFO_NOT_EDITABLE(HttpStatus.CONFLICT, 40913, "여행 확정 전까지만 집합 정보를 수정할 수 있습니다."),
    TRAVEL_COURSE_PUBLICATION_NOT_ALLOWED(HttpStatus.CONFLICT, 40914, "공개 여부를 선택할 수 있는 완료 코스가 아닙니다."),
    TRIP_NOT_COMPLETED(HttpStatus.CONFLICT, 40915, "아직 완료되지 않은 여행입니다."),
    FEED_ALREADY_CREATED_FOR_TRIP(HttpStatus.CONFLICT, 40916, "같은 여행에는 피드를 한 번만 작성할 수 있습니다."),
    FEED_ALREADY_REPORTED(HttpStatus.CONFLICT, 40917, "이미 신고한 피드입니다."),
    PROFILE_IMAGE_REQUIRED(HttpStatus.CONFLICT, 40918, "프로필 이미지 선택이 필요합니다."),
    PROFILE_IMAGE_ALREADY_SELECTED(HttpStatus.CONFLICT, 40919, "이미 프로필 이미지 설정을 완료했습니다."),
    CHAT_ROOM_ALREADY_REPORTED(HttpStatus.CONFLICT, 40920, "이미 신고한 모집입니다."),
    USER_ALREADY_REPORTED(HttpStatus.CONFLICT, 40921, "이미 신고한 사용자입니다."),
    FEED_COMMENT_ALREADY_REPORTED(HttpStatus.CONFLICT, 40922, "이미 신고한 댓글입니다."),

    // BE-30 · 공지를 다른 사람이 먼저 고쳤을 때. 화면은 서버 값으로 입력을 갱신하고 사용자에게 알린다.
    CHAT_ROOM_NOTICE_MODIFIED(HttpStatus.CONFLICT, 40923, "다른 사람이 먼저 공지를 수정했습니다."),

    // BE-31 · 확정에도 최소 출발 인원을 지킨다. 예전에는 생성 때만 검사해서 2명으로도 확정됐다.
    CHAT_ROOM_PARTICIPANTS_NOT_ENOUGH(HttpStatus.CONFLICT, 40924, "최소 출발 인원을 채워야 여행을 확정할 수 있습니다."),

    // BE-34 · 내보내진 사람의 재신청. 세 플랫폼이 「이 모임에는 다시 신청할 수 없어요」라고 적는데 서버가 막지 않았다.
    CHAT_ROOM_KICKED_CANNOT_REAPPLY(HttpStatus.CONFLICT, 40925, "내보내진 모임에는 다시 신청할 수 없습니다."),

    // 확정하면 신청을 닫는다. 화면이 「확정하면 모집이 닫혀요」라고 안내한다. 앱이 이 문장을 그대로 보여 준다.
    CHAT_ROOM_CONFIRMED_CANNOT_APPLY(HttpStatus.CONFLICT, 40926, "이미 확정된 여행이라 신청할 수 없어요."),

    // 요청 한도 초과는 42900부터 시작
    PROFILE_IMAGE_GENERATION_LIMIT(HttpStatus.TOO_MANY_REQUESTS, 42900, "프로필 이미지는 사용자당 최대 3번까지 생성할 수 있습니다."),

    // 서버에러는 50000부터 시작
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, 50000, "서버에러입니다."),
    FIREBASE_AUTH_ERROR(HttpStatus.BAD_GATEWAY, 50200, "Firebase 인증 처리에 실패했습니다."),
    PROFILE_IMAGE_GENERATION_FAILED(HttpStatus.BAD_GATEWAY, 50201, "프로필 이미지 생성에 실패했습니다."),
    KAKAO_AUTH_UNAVAILABLE(HttpStatus.BAD_GATEWAY, 50202, "카카오 인증 서버와 통신하지 못했습니다."),
    WEATHER_DATA_UNAVAILABLE(HttpStatus.BAD_GATEWAY, 50203, "기상청 날씨 데이터를 현재 조회할 수 없습니다."),
    TOURISM_IMAGE_FETCH_FAILED(HttpStatus.BAD_GATEWAY, 50204, "관광 이미지 원본을 현재 불러올 수 없습니다."),
}
