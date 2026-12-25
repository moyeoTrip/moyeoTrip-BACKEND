package kr.hanchae.moyeotrip.service.chat

import kr.hanchae.moyeotrip.controller.chat.request.CreateChatPollRequest
import kr.hanchae.moyeotrip.controller.chat.request.CreateChatRoomReportRequest
import kr.hanchae.moyeotrip.controller.chat.request.CreateChatRoomRequest
import kr.hanchae.moyeotrip.controller.chat.request.CreateCustomCourseRequest
import kr.hanchae.moyeotrip.controller.chat.request.CreateSettlementMemoRequest
import kr.hanchae.moyeotrip.controller.chat.request.CreateUserReportRequest
import kr.hanchae.moyeotrip.controller.chat.request.CustomCoursePlaceRequest
import kr.hanchae.moyeotrip.controller.chat.request.JoinChatRoomRequest
import kr.hanchae.moyeotrip.controller.chat.request.MyChatRoomFilter
import kr.hanchae.moyeotrip.controller.chat.request.SendChatMessageRequest
import kr.hanchae.moyeotrip.controller.chat.request.ShareTourismContentRequest
import kr.hanchae.moyeotrip.controller.chat.request.UpdateChatRoomRequest
import kr.hanchae.moyeotrip.controller.chat.request.UpdateMeetingInfoRequest
import kr.hanchae.moyeotrip.controller.chat.response.ApplicantProfileResponse
import kr.hanchae.moyeotrip.controller.chat.response.ApprovalResult
import kr.hanchae.moyeotrip.controller.chat.response.ApproveJoinApplicationResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatMessagePageResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatMessageResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatParticipantResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatPollOptionResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatPollResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatPollUpdatedOptionResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatPollUpdatedResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatRoomDetailResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatRoomFavoriteResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatRoomKickHistoryResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatRoomMemberListResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatRoomMemberResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatRoomNoticeHistoryResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatRoomNoticeResponse
import kr.hanchae.moyeotrip.controller.chat.response.ChatRoomReportReasonResponse
import kr.hanchae.moyeotrip.controller.chat.response.CreateChatRoomResponse
import kr.hanchae.moyeotrip.controller.chat.response.CurrentTravelRoadmapResponse
import kr.hanchae.moyeotrip.controller.chat.response.JoinApplicationResponse
import kr.hanchae.moyeotrip.controller.chat.response.JoinChatRoomResponse
import kr.hanchae.moyeotrip.controller.chat.response.JoinResult
import kr.hanchae.moyeotrip.controller.chat.response.LatestChatMessageResponse
import kr.hanchae.moyeotrip.controller.chat.response.LeaveChatRoomResponse
import kr.hanchae.moyeotrip.controller.chat.response.LeaveResult
import kr.hanchae.moyeotrip.controller.chat.response.MapChatRoomResponse
import kr.hanchae.moyeotrip.controller.chat.response.MentionedChatUserResponse
import kr.hanchae.moyeotrip.controller.chat.response.MyChatRoomSummaryResponse
import kr.hanchae.moyeotrip.controller.chat.response.MyParticipationStatus
import kr.hanchae.moyeotrip.controller.chat.response.MyWaitingChatRoomResponse
import kr.hanchae.moyeotrip.controller.chat.response.PublicTravelCourseDetailResponse
import kr.hanchae.moyeotrip.controller.chat.response.RejectedJoinApplicationResponse
import kr.hanchae.moyeotrip.controller.chat.response.RepliedChatMessageResponse
import kr.hanchae.moyeotrip.controller.chat.response.SearchChatRoomResponse
import kr.hanchae.moyeotrip.controller.chat.response.SharedLocationResponse
import kr.hanchae.moyeotrip.controller.chat.response.SharedTourismContentResponse
import kr.hanchae.moyeotrip.controller.chat.response.TravelCourseDetailResponse
import kr.hanchae.moyeotrip.controller.chat.response.TravelCourseInformationResponse
import kr.hanchae.moyeotrip.controller.chat.response.TravelCoursePlaceResponse
import kr.hanchae.moyeotrip.controller.chat.response.TravelCourseResponse
import kr.hanchae.moyeotrip.controller.chat.response.TravelCourseRoomResponse
import kr.hanchae.moyeotrip.controller.chat.response.TravelRoadmapPlaceResponse
import kr.hanchae.moyeotrip.controller.chat.response.TravelRoadmapProgress
import kr.hanchae.moyeotrip.controller.chat.response.UserReportReasonResponse
import kr.hanchae.moyeotrip.controller.chat.response.WaitlistedJoinApplicationResponse
import kr.hanchae.moyeotrip.controller.tour.request.UpdateTravelCourseRequest
import kr.hanchae.moyeotrip.controller.tour.response.TravelCourseTagResponse
import kr.hanchae.moyeotrip.entity.chat.ChatMessage
import kr.hanchae.moyeotrip.entity.chat.ChatMessageType
import kr.hanchae.moyeotrip.entity.chat.ChatParticipantRole
import kr.hanchae.moyeotrip.entity.chat.ChatPollOption
import kr.hanchae.moyeotrip.entity.chat.ChatPollVote
import kr.hanchae.moyeotrip.entity.chat.ChatRoom
import kr.hanchae.moyeotrip.entity.chat.ChatRoomFavorite
import kr.hanchae.moyeotrip.entity.chat.ChatRoomJoinApplication
import kr.hanchae.moyeotrip.entity.chat.ChatRoomKickHistory
import kr.hanchae.moyeotrip.entity.chat.ChatRoomNotice
import kr.hanchae.moyeotrip.entity.chat.ChatRoomParticipant
import kr.hanchae.moyeotrip.entity.chat.ChatRoomStatus
import kr.hanchae.moyeotrip.entity.chat.GenderRestriction
import kr.hanchae.moyeotrip.entity.chat.JoinApplicationStatus
import kr.hanchae.moyeotrip.entity.chat.JoinApprovalMode
import kr.hanchae.moyeotrip.entity.chat.TripType
import kr.hanchae.moyeotrip.entity.report.ChatRoomReport
import kr.hanchae.moyeotrip.entity.report.ChatRoomReportReason
import kr.hanchae.moyeotrip.entity.report.UserReport
import kr.hanchae.moyeotrip.entity.report.UserReportReason
import kr.hanchae.moyeotrip.entity.tour.CoursePublicationStatus
import kr.hanchae.moyeotrip.entity.tour.TourismContent
import kr.hanchae.moyeotrip.entity.tour.TravelCourse
import kr.hanchae.moyeotrip.entity.tour.TravelCoursePlace
import kr.hanchae.moyeotrip.entity.tour.TravelCourseRating
import kr.hanchae.moyeotrip.entity.tour.TravelCourseType
import kr.hanchae.moyeotrip.entity.user.Gender
import kr.hanchae.moyeotrip.entity.user.User
import kr.hanchae.moyeotrip.exception.BaseException
import kr.hanchae.moyeotrip.exception.ErrorCode
import kr.hanchae.moyeotrip.exception.UserNotFoundException
import kr.hanchae.moyeotrip.repository.AutoRejectTarget
import kr.hanchae.moyeotrip.repository.ChatMessageRepository
import kr.hanchae.moyeotrip.repository.ChatPollOptionRepository
import kr.hanchae.moyeotrip.repository.ChatPollVoteRepository
import kr.hanchae.moyeotrip.repository.ChatRoomFavoriteRepository
import kr.hanchae.moyeotrip.repository.ChatRoomJoinApplicationRepository
import kr.hanchae.moyeotrip.repository.ChatRoomKickHistoryRepository
import kr.hanchae.moyeotrip.repository.ChatRoomNoticeRepository
import kr.hanchae.moyeotrip.repository.ChatRoomParticipantRepository
import kr.hanchae.moyeotrip.repository.ChatRoomReportRepository
import kr.hanchae.moyeotrip.repository.ChatRoomRepository
import kr.hanchae.moyeotrip.repository.LegalDongCodeRepository
import kr.hanchae.moyeotrip.repository.ObjectStorageRepository
import kr.hanchae.moyeotrip.repository.TourismContentRepository
import kr.hanchae.moyeotrip.repository.TravelCourseLikeRepository
import kr.hanchae.moyeotrip.repository.TravelCoursePlaceRepository
import kr.hanchae.moyeotrip.repository.TravelCourseRatingRepository
import kr.hanchae.moyeotrip.repository.TravelCourseRepository
import kr.hanchae.moyeotrip.repository.TravelCourseTagRepository
import kr.hanchae.moyeotrip.repository.UserBlockRepository
import kr.hanchae.moyeotrip.repository.UserReportRepository
import kr.hanchae.moyeotrip.repository.UserRepository
import kr.hanchae.moyeotrip.service.notification.NotificationService
import kr.hanchae.moyeotrip.service.realtime.RealtimeMessagingService
import kr.hanchae.moyeotrip.utils.FhdWebpImageOptimizer
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.transaction.support.TransactionSynchronization
import org.springframework.transaction.support.TransactionSynchronizationManager
import org.springframework.web.multipart.MultipartFile
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.Period
import java.time.temporal.ChronoUnit
import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.round
import kotlin.math.sin
import kotlin.math.sqrt

@Service
class ChatRoomService(
    private val roomRepository: ChatRoomRepository,
    private val participantRepository: ChatRoomParticipantRepository,
    private val applicationRepository: ChatRoomJoinApplicationRepository,
    private val messageRepository: ChatMessageRepository,
    private val pollOptionRepository: ChatPollOptionRepository,
    private val pollVoteRepository: ChatPollVoteRepository,
    private val courseRepository: TravelCourseRepository,
    private val coursePlaceRepository: TravelCoursePlaceRepository,
    private val courseTagRepository: TravelCourseTagRepository,
    private val courseRatingRepository: TravelCourseRatingRepository,
    private val roomFavoriteRepository: ChatRoomFavoriteRepository,
    private val kickHistoryRepository: ChatRoomKickHistoryRepository,
    private val tourismContentRepository: TourismContentRepository,
    private val userRepository: UserRepository,
    private val userBlockRepository: UserBlockRepository,
    private val objectStorageRepository: ObjectStorageRepository,
    private val fhdWebpImageOptimizer: FhdWebpImageOptimizer,
    private val noticeRepository: ChatRoomNoticeRepository,
    private val notificationService: NotificationService,
    private val realtimeMessagingService: RealtimeMessagingService,
    private val legalDongCodeRepository: LegalDongCodeRepository,
    private val courseLikeRepository: TravelCourseLikeRepository,
    private val chatRoomReportRepository: ChatRoomReportRepository,
    private val userReportRepository: UserReportRepository,
) {
    @Transactional
    fun createRoom(
        userId: Long,
        request: CreateChatRoomRequest,
        thumbnail: MultipartFile? = null,
    ): CreateChatRoomResponse {
        validateTripSchedule(request)
        validateRoomDates(request)
        validateMinimumParticipants(request)
        validateAgeRestriction(request)
        // BE-07: 썸네일 파트가 필수라 클라이언트가 「안 골랐다」를 표현할 수 없었고,
        // 내장 플레이스홀더가 방마다 새 복사본으로 CDN 에 쌓였다. 이제 파트를 아예 빼면 「안 골랐다」로 읽는다.
        // 파트를 보냈는데 내용이 비어 있는 것은 여전히 오류다 — 그건 「고르려다 깨진 것」이지 「안 고른 것」이 아니다.
        thumbnail?.let(::validateRequiredThumbnail)
        val uploadedThumbnail = thumbnail
        val host = findUser(userId)
        val course = resolveCourse(host, request)
        // 썸네일을 생략하면 코스 대표 이미지(첫 방문지 사진)를 쓰고, 그것도 없으면 null 로 둔다.
        val thumbnailUrl =
            uploadedThumbnail?.let {
                val thumbnailKey =
                    objectStorageRepository.upload(
                        CHAT_ROOM_THUMBNAIL_PATH,
                        ObjectStorageRepository.generateFileName(WEBP_EXTENSION),
                        fhdWebpImageOptimizer.optimizeToFhdWebp(it.bytes, ErrorCode.INVALID_CHAT_ROOM_THUMBNAIL),
                        WEBP_CONTENT_TYPE,
                    )
                objectStorageRepository.getDownloadUrl(thumbnailKey)
            } ?: course.places
                .firstOrNull()
                ?.tourismContent
                ?.thumbnail
        val room =
            roomRepository.saveAndFlush(
                ChatRoom(
                    host = host,
                    course = course,
                    roomTitle = request.title.trim(),
                    description = request.description?.trim()?.takeIf(String::isNotEmpty),
                    thumbnail = thumbnailUrl,
                    maxParticipants = request.maxParticipants,
                    minimumParticipants = requireNotNull(request.minimumParticipants),
                    startDate = request.startDate,
                    endDate = request.endDate,
                    recruitmentDeadlineDate = request.recruitmentDeadlineDate,
                    dayTripStartTime = request.dayTripStartTime,
                    dayTripEndTime = request.dayTripEndTime,
                    meetingLatitude = request.meetingLatitude,
                    meetingLongitude = request.meetingLongitude,
                    meetingDetails = request.meetingDetails?.trim()?.takeIf(String::isNotEmpty),
                    meetingDateTime = request.meetingDateTime,
                    participationFee = request.participationFee,
                    genderRestriction = request.genderRestriction,
                    minimumAge = request.minimumAge,
                    maximumAge = request.maximumAge,
                    joinApprovalMode = request.joinApprovalMode,
                ),
            )
        val hostParticipant =
            participantRepository.saveAndFlush(ChatRoomParticipant(chatRoom = room, user = host, role = ChatParticipantRole.HOST))
        val openingMessage = saveSystemMessage(room, "${host.nickname()}님이 모임을 개설했어요.")
        hostParticipant.readThrough(openingMessage.id)
        notificationService.notifyRoomCreated(room)
        return CreateChatRoomResponse(roomId = room.id)
    }

    @Transactional(readOnly = true)
    fun getRoom(
        userId: Long,
        roomId: Long,
    ): ChatRoomDetailResponse {
        val room = findRoom(roomId)
        val user = findUser(userId)
        return room.toDetail(
            favorite = roomFavoriteRepository.existsByUserIdAndChatRoomId(userId, roomId),
            // BE-09: canApply 는 non-null 필드라 항상 직렬화된다. 누락되면 클라가 「신청 가능」으로 떨어진다.
            canApply = canApply(room, user),
            myParticipationStatus = myParticipationStatus(room, userId),
        )
    }

    @Transactional
    fun updateRoom(
        hostId: Long,
        roomId: Long,
        request: UpdateChatRoomRequest,
        thumbnail: MultipartFile? = null,
    ) {
        val room = findRoomForUpdate(roomId)
        requireHost(room, hostId)
        if (room.status != ChatRoomStatus.RECRUITING) throw BaseException(ErrorCode.INVALID_CHAT_ROOM_STATUS)
        if (request.title.isBlank()) throw BaseException(ErrorCode.BAD_REQUEST)
        if (
            (
                request.tripType == TripType.DAY_TRIP &&
                    (request.endDate != null || request.dayTripStartTime == null || request.dayTripEndTime == null)
            ) ||
            (
                request.tripType == TripType.OVERNIGHT &&
                    (request.endDate == null || request.dayTripStartTime != null || request.dayTripEndTime != null)
            )
        ) {
            throw BaseException(ErrorCode.INVALID_TRIP_SCHEDULE)
        }
        if (
            (request.endDate != null && !request.endDate.isAfter(request.startDate)) ||
            (request.endDate != null && request.endDate.isAfter(request.startDate.plusDays(29))) ||
            (
                request.dayTripStartTime != null &&
                    request.dayTripEndTime != null &&
                    request.dayTripStartTime >= request.dayTripEndTime
            )
        ) {
            throw BaseException(ErrorCode.INVALID_TRIP_SCHEDULE)
        }
        if (request.startDate.isBefore(LocalDate.now())) throw BaseException(ErrorCode.PAST_CHAT_ROOM_START_DATE)
        if (request.recruitmentDeadlineDate.isBefore(LocalDate.now())) {
            throw BaseException(ErrorCode.PAST_RECRUITMENT_DEADLINE_DATE)
        }
        // 규칙이 생기기 전에 만든 모집은 마감일이 출발에 더 가까울 수 있다. 날짜를 그대로 두면 소개글 등은 고칠 수 있게 한다.
        val datesChanged =
            request.startDate != room.startDate || request.recruitmentDeadlineDate != room.recruitmentDeadlineDate
        if (datesChanged && !ChatRoom.isRecruitmentDeadlineAllowed(request.startDate, request.recruitmentDeadlineDate)) {
            throw BaseException(ErrorCode.INVALID_RECRUITMENT_DEADLINE)
        }
        if (
            request.minimumParticipants !in ChatRoom.MINIMUM_PARTICIPANTS..ChatRoom.MAXIMUM_PARTICIPANTS ||
            request.maxParticipants !in ChatRoom.MINIMUM_PARTICIPANTS..ChatRoom.MAXIMUM_PARTICIPANTS ||
            request.minimumParticipants > request.maxParticipants
        ) {
            throw BaseException(ErrorCode.INVALID_MINIMUM_PARTICIPANTS)
        }
        if (request.participationFee != null && request.participationFee < 0) throw BaseException(ErrorCode.BAD_REQUEST)
        if (room.meetingDateTime.toLocalDate() > request.startDate) throw BaseException(ErrorCode.INVALID_MEETING_INFORMATION)
        thumbnail?.let(::validateReplacementThumbnail)
        if (participantRepository.countByChatRoomId(roomId) > request.maxParticipants) {
            throw BaseException(ErrorCode.BAD_REQUEST)
        }
        room.updateRecruitmentPost(
            title = request.title.trim(),
            description = request.description?.trim()?.takeIf(String::isNotEmpty),
            minimumParticipants = request.minimumParticipants,
            maxParticipants = request.maxParticipants,
            startDate = request.startDate,
            endDate = request.endDate,
            recruitmentDeadlineDate = request.recruitmentDeadlineDate,
            dayTripStartTime = request.dayTripStartTime,
            dayTripEndTime = request.dayTripEndTime,
            participationFee = request.participationFee,
        )
        thumbnail?.let { image ->
            val previousThumbnail = room.thumbnail
            val newThumbnailKey =
                objectStorageRepository.upload(
                    CHAT_ROOM_THUMBNAIL_PATH,
                    ObjectStorageRepository.generateFileName(WEBP_EXTENSION),
                    fhdWebpImageOptimizer.optimizeToFhdWebp(image.bytes, ErrorCode.INVALID_CHAT_ROOM_THUMBNAIL),
                    WEBP_CONTENT_TYPE,
                )
            room.updateThumbnail(objectStorageRepository.getDownloadUrl(newThumbnailKey))
            scheduleThumbnailReplacement(previousThumbnail, newThumbnailKey)
        }
        saveSystemMessage(room, "호스트가 모집 정보를 수정했어요.")
    }

    @Transactional
    fun toggleRoomFavorite(
        userId: Long,
        roomId: Long,
    ): ChatRoomFavoriteResponse {
        val room = findRoomForUpdate(roomId)
        val existingFavorite = roomFavoriteRepository.findByUserIdAndChatRoomId(userId, roomId)
        if (existingFavorite != null) {
            roomFavoriteRepository.delete(existingFavorite)
            return ChatRoomFavoriteResponse(favorite = false)
        }
        roomFavoriteRepository.save(ChatRoomFavorite(user = findUser(userId), chatRoom = room))
        return ChatRoomFavoriteResponse(favorite = true)
    }

    @Transactional(readOnly = true)
    fun getFavoriteRooms(userId: Long): List<SearchChatRoomResponse> =
        roomFavoriteRepository
            .findChatRoomsByUserIdOrderByFavoritedAtDesc(userId)
            .map { it.toSearchResponse(favorite = true) }

    @Transactional(readOnly = true)
    fun getMyRooms(
        userId: Long,
        filter: MyChatRoomFilter = MyChatRoomFilter.ALL,
    ): List<MyChatRoomSummaryResponse> =
        participantRepository
            .findAllByUserId(userId)
            .filter { it.chatRoom.matches(filter) }
            .map { it.toMySummary() }
            .sortedWith(
                compareByDescending<MyChatRoomSummaryResponse> { it.endDate ?: it.startDate }
                    .thenByDescending { it.latestMessage?.sentAt ?: LocalDateTime.MIN },
            )

    /**
     * 탐색 목록. [cursor] 없이 부르면 첫 페이지다.
     *
     * 받은 개수가 [limit] 보다 적으면 마지막 페이지다 — 응답이 배열이라 그 규칙이 곧 종료 조건이다.
     * 다음 페이지는 **마지막 항목의 roomId** 를 [cursor] 로 넘겨 받는다.
     */
    @Transactional(readOnly = true)
    fun searchRooms(
        userId: Long,
        keyword: String?,
        tagId: Long?,
        cursor: Long?,
        limit: Int,
    ): List<SearchChatRoomResponse> =
        searchRooms(userId, limit) { blockedUserIds, today, pageable ->
            roomRepository.searchRooms(
                userId = userId,
                blockedUserIds = blockedUserIds,
                keyword = keyword?.trim()?.takeIf(String::isNotEmpty),
                tagId = tagId,
                today = today,
                cursor = cursor,
                pageable = pageable,
            )
        }

    @Transactional(readOnly = true)
    fun getMapRooms(
        userId: Long,
        latitude: Double,
        longitude: Double,
        radiusKm: Double,
        tagId: Long? = null,
    ): List<MapChatRoomResponse> {
        validateMapSearchArea(latitude, longitude, radiusKm)
        val angularDistance = (radiusKm / EARTH_RADIUS_KM).coerceAtMost(Math.PI)
        val latitudeDelta = Math.toDegrees(angularDistance)
        val minimumLatitude = (latitude - latitudeDelta).coerceAtLeast(-90.0)
        val maximumLatitude = (latitude + latitudeDelta).coerceAtMost(90.0)
        val longitudeDelta =
            if (minimumLatitude == -90.0 || maximumLatitude == 90.0) {
                180.0
            } else {
                val ratio = sin(angularDistance) / cos(Math.toRadians(latitude))
                kotlin.math.abs(Math.toDegrees(asin(ratio.coerceIn(-1.0, 1.0))))
            }
        val minimumLongitude = if (longitudeDelta == 180.0) -180.0 else normalizeLongitude(longitude - longitudeDelta)
        val maximumLongitude = if (longitudeDelta == 180.0) 180.0 else normalizeLongitude(longitude + longitudeDelta)
        val blockedUserIds = userBlockRepository.findRelatedUserIds(userId).ifEmpty { listOf(NO_USER_ID) }
        val rooms =
            roomRepository.findMapRooms(
                userId = userId,
                blockedUserIds = blockedUserIds,
                // BE-02: 목록에서 고른 태그를 지도에서도 그대로 태운다. 없으면 지금까지와 같은 전체 조회다.
                tagId = tagId,
                today = LocalDate.now(),
                minimumLatitude = minimumLatitude,
                maximumLatitude = maximumLatitude,
                minimumLongitude = minimumLongitude,
                maximumLongitude = maximumLongitude,
                crossesDateLine = minimumLongitude > maximumLongitude,
            )
        val roomsWithDistance =
            rooms
                .mapNotNull { room ->
                    val roomLatitude = room.meetingLatitude ?: return@mapNotNull null
                    val roomLongitude = room.meetingLongitude ?: return@mapNotNull null
                    val distanceKm = haversineKm(latitude, longitude, roomLatitude, roomLongitude)
                    room.takeIf { distanceKm <= radiusKm }?.let { it to distanceKm }
                }.sortedWith(compareBy<Pair<ChatRoom, Double>> { it.second }.thenBy { it.first.id })
        val favoriteRoomIds =
            roomsWithDistance
                .map { it.first.id }
                .takeIf(List<Long>::isNotEmpty)
                ?.let { roomFavoriteRepository.findChatRoomIdsByUserIdAndChatRoomIdIn(userId, it) }
                .orEmpty()
        return roomsWithDistance.map { (room, distanceKm) ->
            room.toMapResponse(favorite = room.id in favoriteRoomIds, distanceKm = distanceKm)
        }
    }

    @Transactional(readOnly = true)
    fun getPublicCourseChatRooms(
        userId: Long,
        courseId: Long,
        limit: Int,
    ): List<SearchChatRoomResponse> {
        findPublicCourse(courseId)
        return searchRooms(userId, limit) { blockedUserIds, today, pageable ->
            roomRepository.findRecruitingRoomsByPublicCourseId(
                userId = userId,
                blockedUserIds = blockedUserIds,
                courseId = courseId,
                today = today,
                pageable = pageable,
            )
        }
    }

    private fun searchRooms(
        userId: Long,
        limit: Int,
        findRooms: (Collection<Long>, LocalDate, PageRequest) -> List<ChatRoom>,
    ): List<SearchChatRoomResponse> {
        val blockedUserIds = userBlockRepository.findRelatedUserIds(userId).ifEmpty { listOf(NO_USER_ID) }
        val rooms =
            findRooms(
                blockedUserIds,
                LocalDate.now(),
                PageRequest.of(0, limit.coerceIn(1, MAX_DISCOVER_ROOM_LIMIT)),
            )
        val favoriteRoomIds =
            rooms
                .map(ChatRoom::id)
                .takeIf(List<Long>::isNotEmpty)
                ?.let { roomFavoriteRepository.findChatRoomIdsByUserIdAndChatRoomIdIn(userId, it) }
                .orEmpty()
        return rooms.map { it.toSearchResponse(favorite = it.id in favoriteRoomIds) }
    }

    @Transactional(readOnly = true)
    fun getMyWaitingRooms(userId: Long): List<MyWaitingChatRoomResponse> =
        applicationRepository
            .findAllByUserIdAndStatusInOrderByCreatedDateTimeDesc(
                userId,
                ACTIVE_APPLICATION_STATUSES,
            ).filter { !it.chatRoom.hasEnded() }
            .map { application ->
                val room = application.chatRoom
                val waitlistPosition =
                    if (application.status == JoinApplicationStatus.WAITLISTED) {
                        applicationRepository
                            .findAllByChatRoomIdAndStatusOrderByCreatedDateTimeAscIdAsc(room.id, JoinApplicationStatus.WAITLISTED)
                            .indexOfFirst { it.id == application.id }
                            .takeIf { it >= 0 }
                            ?.plus(1)
                    } else {
                        null
                    }
                MyWaitingChatRoomResponse(
                    roomId = room.id,
                    title = room.roomTitle,
                    thumbnail = room.thumbnail,
                    applicationStatus = application.status,
                    waitlistPosition = waitlistPosition,
                    tripType = room.tripType,
                    startDate = room.startDate,
                    endDate = room.endDate,
                    tripNights = room.tripNights,
                    tripDays = room.tripDays,
                    dayTripStartTime = room.dayTripStartTime,
                    dayTripEndTime = room.dayTripEndTime,
                    meetingDateTime = room.meetingDateTime,
                    meetingLatitude = room.meetingLatitude,
                    meetingLongitude = room.meetingLongitude,
                    meetingDetails = room.meetingDetails,
                    participantCount = participantCount(room.id),
                    maxParticipants = room.maxParticipants,
                )
            }

    @Transactional(readOnly = true)
    fun getPublicCourses(tagId: Long? = null): List<TravelCourseInformationResponse> {
        val courses =
            if (tagId == null) {
                courseRepository.findAllByTypeOrderByCreatedDateTimeDesc(TravelCourseType.PUBLIC)
            } else {
                courseRepository.findAllByTypeAndTagIdOrderByCreatedDateTimeDesc(TravelCourseType.PUBLIC, tagId)
            }
        val regionNames = regionNamesByLegalDongCode()
        return courses.map { it.toInformationResponse(travelTime = it.travelTimeText(), regionNames = regionNames) }
    }

    @Transactional(readOnly = true)
    fun searchPublicCourses(keyword: String?): List<TravelCourseInformationResponse> {
        val regionNames = regionNamesByLegalDongCode()
        return courseRepository
            .searchPublicCourses(keyword?.trim()?.takeIf(String::isNotEmpty))
            .map { it.toInformationResponse(travelTime = it.travelTimeText(), regionNames = regionNames) }
    }

    @Transactional(readOnly = true)
    fun getPopularPublicCourses(): List<TravelCourseInformationResponse> {
        val regionNames = regionNamesByLegalDongCode()
        return courseRepository
            .findPopularPublicCourses(PageRequest.of(0, POPULAR_COURSE_LIMIT))
            .map { it.toInformationResponse(travelTime = it.travelTimeText(), regionNames = regionNames) }
    }

    @Transactional(readOnly = true)
    fun getRoomCourse(roomId: Long): TravelCourseDetailResponse {
        val room = findRoom(roomId)
        return TravelCourseDetailResponse(
            room = room.toCourseRoomResponse(),
            course = room.course.toInformationResponse(travelTime = room.travelTimeText()),
        )
    }

    @Transactional
    fun updateRoomCourse(
        hostId: Long,
        roomId: Long,
        request: UpdateTravelCourseRequest,
    ): TravelCourseInformationResponse {
        val room = findRoomForUpdate(roomId)
        requireHost(room, hostId)
        val course = room.course
        if (room.status != ChatRoomStatus.RECRUITING ||
            course.type != TravelCourseType.CUSTOM ||
            course.owner?.id != hostId
        ) {
            throw BaseException(ErrorCode.TRAVEL_COURSE_NOT_EDITABLE)
        }
        val normalizedTitle = request.title?.trim()?.takeIf(String::isNotEmpty)
        if (request.title != null && normalizedTitle == null) throw BaseException(ErrorCode.BAD_REQUEST)
        course.updateInformation(normalizedTitle, request.description?.trim())
        validateCustomCourseSchedule(request.places, room.tripDays)

        course.clearCustomPlaces()
        coursePlaceRepository.deleteAllByCourseId(course.id)
        coursePlaceRepository.flush()
        request.places.forEach { place ->
            val tourismContent =
                tourismContentRepository.findByContentId(place.contentId)
                    ?: throw BaseException(ErrorCode.TOURISM_CONTENT_NOT_FOUND)
            coursePlaceRepository.save(
                course.addCustomPlace(
                    tourismContent = tourismContent,
                    dayNumber = place.dayNumber,
                    sequence = place.sequence,
                    visitTime = place.visitTime,
                ),
            )
        }
        val message = saveSystemMessage(room, "호스트가 여행 코스를 변경했어요.")
        notificationService.notifyCourseUpdated(room, message.id)
        return course.toInformationResponse(travelTime = room.travelTimeText())
    }

    @Transactional
    fun updateMeetingInfo(
        hostId: Long,
        roomId: Long,
        request: UpdateMeetingInfoRequest,
    ) {
        val room = findRoomForUpdate(roomId)
        requireHost(room, hostId)
        if (room.status != ChatRoomStatus.RECRUITING) {
            throw BaseException(ErrorCode.MEETING_INFO_NOT_EDITABLE)
        }
        if ((request.meetingLatitude == null) != (request.meetingLongitude == null) ||
            request.meetingDateTime.toLocalDate() > room.startDate
        ) {
            throw BaseException(ErrorCode.INVALID_MEETING_INFORMATION)
        }
        // 이미 지난 날짜로 저장된 모임도 날짜를 그대로 두면 장소·설명은 고칠 수 있게 한다.
        val meetingDate = request.meetingDateTime.toLocalDate()
        if (meetingDate != room.meetingDateTime.toLocalDate() && meetingDate.isBefore(LocalDate.now())) {
            throw BaseException(ErrorCode.PAST_MEETING_DATE)
        }
        room.updateMeetingInfo(
            latitude = request.meetingLatitude,
            longitude = request.meetingLongitude,
            details = request.meetingDetails?.trim()?.takeIf(String::isNotEmpty),
            dateTime = request.meetingDateTime,
        )
        val message = saveSystemMessage(room, "집합 정보가 변경되었어요.")
        notificationService.notifyMeetingInfoUpdated(room, message.id)
    }

    @Transactional(readOnly = true)
    fun getCourse(
        courseId: Long,
        userId: Long,
    ): PublicTravelCourseDetailResponse {
        val course = findPublicCourse(courseId)
        val creator = course.owner?.takeIf { course.showCreatorNickname }
        val creatorTravelRoom =
            creator?.let {
                roomRepository.findFirstByCourseIdAndHostIdAndStatusOrderByStartDateAsc(
                    courseId = courseId,
                    hostId = it.id,
                    status = ChatRoomStatus.CONFIRMED,
                )
            }
        return PublicTravelCourseDetailResponse(
            courseId = course.id,
            title = course.title,
            description = course.description,
            creatorNickname =
                if (course.showCreatorNickname) {
                    creator?.information?.nickname ?: course.creatorNickname
                } else {
                    null
                },
            creatorProfileImageUrl =
                creator
                    ?.information
                    ?.profileFileName
                    ?.let(objectStorageRepository::getDownloadUrl),
            creatorTravelStartDate = creatorTravelRoom?.startDate,
            creatorTravelEndDate = creatorTravelRoom?.endDate,
            chatRoomCount = roomRepository.countByCourseIdAndStatusNot(courseId, ChatRoomStatus.CANCELLED),
            travelTime = course.travelTimeText(),
            distanceKm = course.totalDistanceKm(),
            averageRating = courseRatingRepository.findAverageByCourseId(courseId)?.rounded(1),
            ratingCount = courseRatingRepository.countByCourseId(courseId),
            tags = course.tags.sortedBy { it.id }.map { TravelCourseTagResponse(it.id, it.name) },
            // BE-22 · 큐레이션한 표지가 있으면 그것을, 없으면 지금까지처럼 첫 방문지 사진을 쓴다.
            thumbnail =
                course.thumbnail
                    ?: course.places
                        .firstOrNull()
                        ?.tourismContent
                        ?.thumbnail,
            places = course.toResponse(editable = false).places,
            region = course.regionName(regionNamesByLegalDongCode()),
            creatorUserId = course.creatorUserIdOrNull(),
            // BE-26 · 토글 응답과 같은 두 값. 상세만 몰라서 앱이 찜 목록을 한 번 더 부르던 것을 없앤다.
            favorite = courseLikeRepository.existsByCourseIdAndUserId(courseId, userId),
            favoriteCount = courseLikeRepository.countByCourseId(courseId),
        )
    }

    @Transactional
    fun rateCourse(
        userId: Long,
        roomId: Long,
        score: Int,
    ) {
        val room = findRoom(roomId)
        if (!participantRepository.hasCompletedTrip(roomId, userId, LocalDate.now())) {
            throw BaseException(ErrorCode.TRAVEL_COURSE_RATING_NOT_ALLOWED)
        }
        courseRatingRepository.findByChatRoomIdAndUserId(roomId, userId)?.update(score)
            ?: courseRatingRepository.save(
                TravelCourseRating(
                    course = room.course,
                    chatRoom = room,
                    user = findUser(userId),
                    score = score,
                ),
            )
    }

    @Transactional
    fun applyToJoin(
        userId: Long,
        roomId: Long,
        request: JoinChatRoomRequest,
    ): JoinChatRoomResponse {
        val room = findRoomForUpdate(roomId)
        if (room.status == ChatRoomStatus.CONFIRMED) throw BaseException(ErrorCode.CHAT_ROOM_CONFIRMED_CANNOT_APPLY)
        if (!room.canAcceptJoinApplication()) throw BaseException(ErrorCode.CHAT_ROOM_CLOSED)
        if (participantRepository.existsByChatRoomIdAndUserId(roomId, userId) ||
            applicationRepository.existsByChatRoomIdAndUserIdAndStatusIn(
                roomId,
                userId,
                ACTIVE_APPLICATION_STATUSES,
            )
        ) {
            throw BaseException(ErrorCode.CHAT_ROOM_ALREADY_JOINED)
        }
        val user = findUser(userId)
        // BE-34 · 내보내진 사람은 같은 모임에 다시 신청할 수 없다. 13-1(강퇴 사유)과 20-5(내보내기 확인)가
        // 세 플랫폼 모두에서 「이 모임에는 다시 신청할 수 없어요」라고 적는데 서버에 검사가 없었다.
        if (kickHistoryRepository.existsByChatRoomIdAndKickedUserId(roomId, userId)) {
            throw BaseException(ErrorCode.CHAT_ROOM_KICKED_CANNOT_REAPPLY)
        }
        requireJoinConditions(room, user)
        // BE-08: 화면 안내(10~200자)와 서버 제약을 맞춘다. @Size 는 공백만 채운 문자열을 통과시키므로
        // 여기서 공백을 제외한 길이로 다시 본다. 자동 승인 방에서도 한마디를 보냈다면 같은 기준을 적용한다.
        validateApplicationMessageLength(request.applicationMessage)
        if (room.joinApprovalMode == JoinApprovalMode.MANUAL) {
            val applicationMessage =
                request.applicationMessage
                    ?.trim()
                    ?.takeIf(String::isNotEmpty)
                    ?: throw BaseException(ErrorCode.CHAT_JOIN_APPLICATION_MESSAGE_REQUIRED)
            val application =
                applicationRepository.saveAndFlush(
                    ChatRoomJoinApplication(
                        chatRoom = room,
                        user = user,
                        applicationMessage = applicationMessage,
                    ),
                )
            return JoinChatRoomResponse(roomId, JoinResult.PENDING_APPROVAL, application.id, application.status)
        }

        val participantCount = participantRepository.countByChatRoomId(roomId).toInt()
        if (participantCount >= room.maxParticipants) {
            val application =
                applicationRepository.saveAndFlush(
                    ChatRoomJoinApplication(
                        chatRoom = room,
                        user = user,
                        applicationMessage = request.applicationMessage?.trim().orEmpty(),
                        status = JoinApplicationStatus.WAITLISTED,
                    ),
                )
            return JoinChatRoomResponse(roomId, JoinResult.WAITLISTED, application.id, application.status)
        }

        val participant =
            participantRepository.saveAndFlush(
                ChatRoomParticipant(chatRoom = room, user = user, role = ChatParticipantRole.MEMBER),
            )
        val latestMessageId = recordParticipantJoined(room, user, participantCount + 1)
        participant.readThrough(latestMessageId)
        return JoinChatRoomResponse(roomId, JoinResult.JOINED)
    }

    @Transactional(readOnly = true)
    fun getPendingApplications(
        hostId: Long,
        roomId: Long,
    ): List<JoinApplicationResponse> {
        requireHost(findRoom(roomId), hostId)
        return applicationRepository
            .findAllByChatRoomIdAndStatusOrderByCreatedDateTimeAscIdAsc(roomId, JoinApplicationStatus.PENDING)
            .map { application ->
                JoinApplicationResponse(
                    application.id,
                    application.applicationMessage,
                    application.user.toApplicantProfile(),
                    application.createdDateTime,
                )
            }
    }

    /**
     * 호스트가 보는 **대기열**. 자리가 나면 서버가 자동으로 1번을 합류시키므로,
     * 여기 순번은 **실제 승급 순서와 같아야 한다** — 승급이 쓰는 정렬을 그대로 쓴다.
     */
    @Transactional(readOnly = true)
    fun getWaitlistedApplications(
        hostId: Long,
        roomId: Long,
    ): List<WaitlistedJoinApplicationResponse> {
        requireHost(findRoom(roomId), hostId)
        return applicationRepository
            .findAllByChatRoomIdAndStatusOrderByCreatedDateTimeAscIdAsc(roomId, JoinApplicationStatus.WAITLISTED)
            .mapIndexed { index, application ->
                WaitlistedJoinApplicationResponse(
                    applicationId = application.id,
                    position = index + 1,
                    applicationMessage = application.applicationMessage,
                    applicant = application.user.toApplicantProfile(),
                    appliedAt = application.createdDateTime,
                )
            }
    }

    // BE-17: 호스트의 「거절 기록」 섹션을 채울 조회. 거절된 신청은 지워지지 않고 REJECTED 로 남는다.
    @Transactional(readOnly = true)
    fun getRejectedApplications(
        hostId: Long,
        roomId: Long,
    ): List<RejectedJoinApplicationResponse> {
        requireHost(findRoom(roomId), hostId)
        return applicationRepository
            .findAllByChatRoomIdAndStatusOrderByCreatedDateTimeDescIdDesc(roomId, JoinApplicationStatus.REJECTED)
            .map { application ->
                RejectedJoinApplicationResponse(
                    applicationId = application.id,
                    applicationMessage = application.applicationMessage,
                    applicant = application.user.toApplicantProfile(),
                    appliedAt = application.createdDateTime,
                    // V64 이전에 거절된 행은 거절 시각이 없어 신청 시각으로 대체한다.
                    rejectedAt = application.rejectedDateTime ?: application.createdDateTime,
                )
            }
    }

    @Transactional
    fun approveApplication(
        hostId: Long,
        roomId: Long,
        applicationId: Long,
    ): ApproveJoinApplicationResponse {
        val room = findRoomForUpdate(roomId)
        requireHost(room, hostId)
        requireNotCancelled(room)
        val application =
            applicationRepository
                .findByIdAndChatRoomId(applicationId, roomId)
                ?.takeIf { it.status == JoinApplicationStatus.PENDING }
                ?: throw BaseException(ErrorCode.CHAT_JOIN_APPLICATION_NOT_FOUND)
        val count = participantRepository.countByChatRoomId(roomId).toInt()
        return if (count < room.maxParticipants) {
            val participant =
                participantRepository.save(
                    ChatRoomParticipant(chatRoom = room, user = application.user, role = ChatParticipantRole.MEMBER),
                )
            applicationRepository.delete(application)
            val latestMessageId = recordParticipantJoined(room, application.user, count + 1)
            participant.readThrough(latestMessageId)
            // BE-33 · 「결과는 알림으로 알려드려요」. 신청 행은 지워지므로 id 를 먼저 잡아 둔다.
            notificationService.notifyApplicationApproved(room, application.user, applicationId, joined = true)
            ApproveJoinApplicationResponse(applicationId, ApprovalResult.JOINED, null)
        } else {
            application.moveToWaitlist()
            val position = applicationRepository.countByChatRoomIdAndStatus(roomId, JoinApplicationStatus.WAITLISTED).toInt()
            notificationService.notifyApplicationApproved(room, application.user, applicationId, joined = false)
            ApproveJoinApplicationResponse(applicationId, ApprovalResult.WAITLISTED, position)
        }
    }

    @Transactional
    fun rejectApplication(
        hostId: Long,
        roomId: Long,
        applicationId: Long,
    ) {
        val room = findRoomForUpdate(roomId)
        requireHost(room, hostId)
        requireNotCancelled(room)
        val application =
            applicationRepository
                .findByIdAndChatRoomId(applicationId, roomId)
                ?.takeIf { it.status == JoinApplicationStatus.PENDING }
                ?: throw BaseException(ErrorCode.CHAT_JOIN_APPLICATION_NOT_FOUND)
        application.reject()
        // BE-33 · 거절도 결과다. 알리지 않으면 신청자는 계속 기다린다.
        notificationService.notifyApplicationRejected(room, application.user, applicationId)
    }

    /** 자동 거절 시각이 없는 옛 신청은 배포 뒤 첫 작업부터 48시간을 센다. */
    @Transactional
    fun startAutoRejectCountdown(now: LocalDateTime): Int =
        applicationRepository.fillMissingAutoRejectDateTime(now.plusHours(ChatRoomJoinApplication.HOST_RESPONSE_HOURS))

    @Transactional(readOnly = true)
    fun findAutoRejectTargets(now: LocalDateTime): List<AutoRejectTarget> =
        applicationRepository.findAutoRejectTargets(now, now.toLocalDate())

    /**
     * 응답 시한이 지난 신청 한 건을 거절한다. 승인·거절과 같은 채팅방 잠금을 잡은 뒤 상태를 다시 읽으므로,
     * 그 사이 호스트나 다른 서버가 처리했으면 아무것도 하지 않는다.
     */
    @Transactional
    fun autoRejectApplication(
        roomId: Long,
        applicationId: Long,
        now: LocalDateTime,
    ): Boolean {
        val room = roomRepository.findByIdForUpdate(roomId) ?: return false
        if (room.hasEnded(now.toLocalDate())) return false
        val application =
            applicationRepository
                .findByIdAndChatRoomId(applicationId, roomId)
                ?.takeIf { it.isAutoRejectDue(now) }
                ?: return false
        application.reject()
        notificationService.notifyApplicationAutoRejected(room, application.user, applicationId)
        return true
    }

    @Transactional
    fun cancelJoinApplication(
        userId: Long,
        roomId: Long,
    ) {
        findRoomForUpdate(roomId)
        val application =
            applicationRepository.findFirstByChatRoomIdAndUserIdAndStatusInOrderByCreatedDateTimeDescIdDesc(
                roomId,
                userId,
                ACTIVE_APPLICATION_STATUSES,
            ) ?: throw BaseException(ErrorCode.CHAT_JOIN_APPLICATION_NOT_FOUND)
        applicationRepository.delete(application)
    }

    @Transactional
    fun leaveRoom(
        userId: Long,
        roomId: Long,
    ): LeaveChatRoomResponse {
        val room = findRoomForUpdate(roomId)
        participantRepository.findByChatRoomIdAndUserId(roomId, userId)?.let { participant ->
            if (participant.role == ChatParticipantRole.HOST) {
                saveSystemMessage(room, "${participant.user.nickname()}님인 호스트가 모임을 나가 여행이 불발되었어요.")
                participantRepository.delete(participant)
                participantRepository.flush()
                room.cancel(LocalDateTime.now())
                return LeaveChatRoomResponse(roomId, LeaveResult.HOST_LEFT_AND_ROOM_CANCELLED, null)
            }
            participantRepository.delete(participant)
            participantRepository.flush()
            saveSystemMessage(room, "${participant.user.nickname()}님이 모임에서 나갔어요.")
            return LeaveChatRoomResponse(roomId, LeaveResult.LEFT, promoteFirstApprovedWaiter(room)?.id)
        }
        val application =
            applicationRepository.findFirstByChatRoomIdAndUserIdAndStatusInOrderByCreatedDateTimeDescIdDesc(
                roomId,
                userId,
                ACTIVE_APPLICATION_STATUSES,
            )
                ?: throw BaseException(ErrorCode.CHAT_ROOM_NOT_JOINED)
        val result =
            when (application.status) {
                JoinApplicationStatus.PENDING -> LeaveResult.APPLICATION_CANCELLED
                JoinApplicationStatus.WAITLISTED -> LeaveResult.WAITLIST_CANCELLED
                JoinApplicationStatus.REJECTED -> error("활성 참가 신청에 거절 상태가 포함될 수 없습니다.")
            }
        applicationRepository.delete(application)
        return LeaveChatRoomResponse(roomId, result, null)
    }

    @Transactional(readOnly = true)
    fun getMembers(
        userId: Long,
        roomId: Long,
    ): ChatRoomMemberListResponse {
        requireParticipant(roomId, userId)
        val room = findRoom(roomId)
        val participants = participantRepository.findAllByChatRoomIdOrderByCreatedDateTimeAsc(roomId)
        return ChatRoomMemberListResponse(
            participantCount = participants.size,
            minimumParticipants = room.minimumParticipants,
            maxParticipants = room.maxParticipants,
            waitlistCount =
                applicationRepository
                    .countByChatRoomIdAndStatus(roomId, JoinApplicationStatus.WAITLISTED)
                    .toInt(),
            members =
                participants.map { participant ->
                    val member = participant.user
                    ChatRoomMemberResponse(
                        userId = member.id,
                        nickname = member.nickname(),
                        profileImageUrl =
                            member.information
                                ?.profileFileName
                                ?.let(objectStorageRepository::getDownloadUrl),
                        completedTripCount = participantRepository.countCompletedTrips(member.id).toInt(),
                        host = participant.role == ChatParticipantRole.HOST,
                        me = member.id == userId,
                    )
                },
        )
    }

    @Transactional(readOnly = true)
    fun getMyKickHistories(userId: Long): List<ChatRoomKickHistoryResponse> =
        kickHistoryRepository
            .findAllByKickedUserIdOrderByCreatedDateTimeDescIdDesc(userId)
            .map {
                ChatRoomKickHistoryResponse(
                    kickHistoryId = it.id,
                    roomId = it.chatRoomId,
                    roomTitle = it.roomTitle,
                    reason = it.reason,
                    kickedAt = it.createdDateTime,
                )
            }

    @Transactional
    fun kickMember(
        hostId: Long,
        roomId: Long,
        memberId: Long,
        reason: String,
    ) {
        val room = findRoomForUpdate(roomId)
        requireHost(room, hostId)
        requireChatEnabled(room)
        val participant =
            participantRepository
                .findByChatRoomIdAndUserId(roomId, memberId)
                ?.takeIf { it.role == ChatParticipantRole.MEMBER }
                ?: throw BaseException(ErrorCode.CHAT_ROOM_MEMBER_NOT_FOUND)
        val normalizedReason = reason.trim().takeIf(String::isNotEmpty) ?: throw BaseException(ErrorCode.KICK_REASON_BLANK)
        val kickHistory =
            kickHistoryRepository.save(
                ChatRoomKickHistory(
                    chatRoomId = room.id,
                    roomTitle = room.roomTitle,
                    kickedUser = participant.user,
                    kickedBy = room.host,
                    reason = normalizedReason,
                ),
            )
        participantRepository.delete(participant)
        participantRepository.flush()
        notificationService.notifyChatRoomMemberKicked(kickHistory)
        saveSystemMessage(room, "${participant.user.nickname()}님이 모임에서 제외되었어요.")
        promoteFirstApprovedWaiter(room)
    }

    @Transactional
    fun changeStatus(
        hostId: Long,
        roomId: Long,
        status: ChatRoomStatus,
    ) {
        val room = findRoomForUpdate(roomId)
        requireHost(room, hostId)
        if (room.status != ChatRoomStatus.RECRUITING || status == ChatRoomStatus.RECRUITING) {
            throw BaseException(ErrorCode.INVALID_CHAT_ROOM_STATUS)
        }
        if (status == ChatRoomStatus.CONFIRMED) {
            // BE-31 · 확정에도 최소 출발 인원을 지킨다.
            //
            // 예전에는 `minimumParticipants` 를 **모집을 만들 때만** 검증해서, 호스트가 참가자 2명으로도
            // 확정할 수 있었다. 서비스가 화면에서 약속한 규칙은 「최소 3명이 모이면 출발」이고
            // 모집 만들기 안내도 「낯선 사람과 단둘이 되는 일은 생기지 않아요」라고 적는다 —
            // 확정에서 검사하지 않으면 그 약속이 지켜지지 않는다 (QA BE-31, 2026-09-15).
            //
            // 호스트도 참가자 행을 갖는다(방 생성 시 `ChatParticipantRole.HOST` 로 저장). 그래서
            // 이 수는 화면의 「3/5명」과 같은 값이고, 최소 인원과 바로 견줄 수 있다.
            val joined = participantCount(room.id)
            if (joined < room.minimumParticipants) {
                throw BaseException(ErrorCode.CHAT_ROOM_PARTICIPANTS_NOT_ENOUGH)
            }
            room.confirm()
            saveSystemMessage(room, "여행이 확정되었어요.")
        } else {
            saveSystemMessage(room, "여행이 불발되었어요.")
            room.cancel(LocalDateTime.now())
        }
        // BE-32 · 화면은 「동행자 모두에게 알림이 가요」라고 약속하는데 예전에는 아무것도 만들지 않았다.
        //
        // 아직 기다리던 신청자(승인 대기·대기열)도 대상이다. 이 사람들은 이 조작으로 **영영 못 들어가게 된 쪽**이라
        // 알림이 더 필요하고, 18-1 도 그렇게 약속한다. 상태를 바꾸면 신청 행은 그대로 남으므로 지금 읽어 둔다.
        val waitingApplicants =
            ACTIVE_APPLICATION_STATUSES
                .flatMap { applicationRepository.findAllByChatRoomIdAndStatusOrderByCreatedDateTimeAscIdAsc(room.id, it) }
                .map { it.user }
        notificationService.notifyTripStatusChanged(room, status == ChatRoomStatus.CONFIRMED, waitingApplicants)
    }

    @Transactional
    fun createNotice(
        hostId: Long,
        roomId: Long,
        notice: String,
        pinned: Boolean,
    ): Long {
        val room = findRoomForUpdate(roomId)
        requireHost(room, hostId)
        requireChatEnabled(room)
        val content = notice.trim().takeIf(String::isNotEmpty) ?: throw BaseException(ErrorCode.NOTICE_CONTENT_BLANK)
        val savedNotice = noticeRepository.save(ChatRoomNotice(chatRoom = room, author = room.host, content = content, pinned = pinned))
        saveSystemMessage(room, "공지가 등록되었어요.\n$content")
        // BE-33 · 시스템 메시지는 `notifyMessage` 를 타지 않아 방을 열어 보지 않으면 알 수 없었다.
        notificationService.notifyNoticePosted(room, savedNotice.id, content)
        return savedNotice.id
    }

    @Transactional
    fun updateNotice(
        hostId: Long,
        roomId: Long,
        noticeId: Long,
        notice: String?,
        pinned: Boolean?,
        expectedUpdatedAt: LocalDateTime? = null,
    ) {
        val room = findRoomForUpdate(roomId)
        requireHost(room, hostId)
        requireChatEnabled(room)
        val normalizedNotice = notice?.trim()?.takeIf(String::isNotEmpty)
        if (notice != null && normalizedNotice == null) throw BaseException(ErrorCode.NOTICE_CONTENT_BLANK)
        val target =
            noticeRepository.findByIdAndChatRoomId(noticeId, roomId)
                ?: throw BaseException(ErrorCode.CHAT_ROOM_NOTICE_NOT_FOUND)
        // BE-30 · 내가 읽은 뒤 남이 먼저 고쳤으면 덮어쓰지 않는다.
        //
        // 예전에는 이 검사가 없어 **마지막 쓰기가 그냥 이겼다** — 앞사람 수정이 흔적 없이 사라지고
        // 아무도 알지 못했다(QA NOTICE-021). 화면 쪽에서 저장 직전 재조회로 막아 두었지만,
        // 그건 경합 창을 좁힐 뿐 닫지는 못한다(재조회와 PUT 사이가 남는다). 여기서 닫는다.
        //
        // `expectedUpdatedAt` 이 null 이면 검사하지 않는다 — 아직 이 값을 보내지 않는 클라이언트가
        // 바로 깨지지 않게 하려는 것이다. 세 플랫폼이 모두 보내기 시작하면 필수로 올린다.
        if (expectedUpdatedAt != null && target.updatedDateTime != expectedUpdatedAt) {
            throw BaseException(ErrorCode.CHAT_ROOM_NOTICE_MODIFIED)
        }
        normalizedNotice?.let {
            target.updateContent(it)
            saveSystemMessage(room, "공지가 수정되었어요.\n$it")
        }
        pinned?.let {
            target.updatePinned(it)
        }
    }

    @Transactional
    fun deleteNotice(
        hostId: Long,
        roomId: Long,
        noticeId: Long,
    ) {
        val room = findRoomForUpdate(roomId)
        requireHost(room, hostId)
        requireChatEnabled(room)
        val target =
            noticeRepository.findByIdAndChatRoomId(noticeId, roomId)
                ?: throw BaseException(ErrorCode.CHAT_ROOM_NOTICE_NOT_FOUND)
        noticeRepository.delete(target)
    }

    @Transactional(readOnly = true)
    fun getNoticeHistory(
        userId: Long,
        roomId: Long,
    ): ChatRoomNoticeHistoryResponse {
        findRoom(roomId)
        requireParticipant(roomId, userId)
        val notices =
            noticeRepository
                .findAllByChatRoomIdAndContentIsNotNullOrderByCreatedDateTimeDescIdDesc(roomId)
                .map { it.toResponse() }
        return ChatRoomNoticeHistoryResponse(
            pinnedNotices = notices.filter(ChatRoomNoticeResponse::pinned),
            unpinnedNotices = notices.filterNot(ChatRoomNoticeResponse::pinned),
        )
    }

    @Transactional
    fun sendMessage(
        userId: Long,
        roomId: Long,
        request: SendChatMessageRequest,
    ): ChatMessageResponse {
        val participant = findParticipant(roomId, userId)
        val room = participant.chatRoom
        requireChatEnabled(room)
        val replyTo =
            request.replyToMessageId?.let { messageId ->
                messageRepository.findByIdAndChatRoomId(messageId, roomId)
                    ?: throw BaseException(ErrorCode.CHAT_REPLY_MESSAGE_NOT_FOUND)
            }
        val participantsByUserId =
            participantRepository
                .findAllByChatRoomIdOrderByCreatedDateTimeAsc(roomId)
                .associateBy { it.user.id }
        if (!participantsByUserId.keys.containsAll(request.mentionedUserIds)) {
            throw BaseException(ErrorCode.MENTIONED_USER_NOT_PARTICIPANT)
        }
        val newMessage =
            ChatMessage(
                chatRoom = room,
                sender = participant.user,
                type = ChatMessageType.USER,
                content = request.content.trim(),
                replyTo = replyTo,
            ).also { message ->
                message.mention(request.mentionedUserIds.map { checkNotNull(participantsByUserId[it]).user })
            }
        val message = messageRepository.saveAndFlush(newMessage)
        participant.readThrough(message.id)
        notificationService.notifyMessage(message)
        return message.toResponse(userId).also { realtimeMessagingService.sendChatMessage(room.id, it) }
    }

    @Transactional
    fun deleteMessage(
        userId: Long,
        roomId: Long,
        messageId: Long,
    ) {
        findParticipant(roomId, userId)
        val message =
            messageRepository.findByIdAndChatRoomId(messageId, roomId)
                ?: throw BaseException(ErrorCode.CHAT_MESSAGE_NOT_FOUND)
        if (message.sender?.id != userId) throw BaseException(ErrorCode.FORBIDDEN)
        message.markDeleted()
    }

    @Transactional
    fun shareImage(
        userId: Long,
        roomId: Long,
        image: MultipartFile,
        caption: String?,
    ): ChatMessageResponse {
        if (image.isEmpty || image.size > MAX_CHAT_IMAGE_BYTES || image.contentType?.startsWith("image/") != true) {
            throw BaseException(ErrorCode.INVALID_CHAT_IMAGE)
        }
        requireCanShareMessage(userId, roomId)
        val imageUrl = uploadChatImage(image)
        return saveSharedMessage(
            userId,
            roomId,
            ChatMessageType.IMAGE,
            caption?.trim()?.takeIf(String::isNotEmpty) ?: "사진",
            imageUrl = imageUrl,
        )
    }

    @Transactional
    fun shareTourismContent(
        userId: Long,
        roomId: Long,
        request: ShareTourismContentRequest,
    ): ChatMessageResponse {
        requireCanShareMessage(userId, roomId)
        val content =
            tourismContentRepository.findByContentId(request.contentId)
                ?: throw BaseException(ErrorCode.TOURISM_CONTENT_NOT_FOUND)
        return saveSharedMessage(
            userId,
            roomId,
            ChatMessageType.TOURISM_CONTENT,
            content.title,
            tourismContent = content,
        )
    }

    @Transactional
    fun shareLocation(
        userId: Long,
        roomId: Long,
    ): ChatMessageResponse {
        val room = findParticipant(roomId, userId).chatRoom
        requireChatEnabled(room)
        val latitude = room.meetingLatitude ?: throw BaseException(ErrorCode.CHAT_ROOM_MEETING_LOCATION_NOT_SET)
        val longitude = room.meetingLongitude ?: throw BaseException(ErrorCode.CHAT_ROOM_MEETING_LOCATION_NOT_SET)
        val locationName = room.meetingDetails?.trim()?.takeIf(String::isNotEmpty)
        return saveSharedMessage(
            userId,
            roomId,
            ChatMessageType.LOCATION,
            locationName ?: "만날 위치",
            sharedLatitude = latitude,
            sharedLongitude = longitude,
            locationName = locationName,
        )
    }

    @Transactional
    fun createPoll(
        userId: Long,
        roomId: Long,
        request: CreateChatPollRequest,
    ): ChatMessageResponse {
        val normalizedOptions = request.options.map(String::trim)
        if (normalizedOptions.distinct().size != normalizedOptions.size) throw BaseException(ErrorCode.DUPLICATE_CHAT_POLL_OPTION)
        val message =
            saveSharedMessageEntity(
                userId,
                roomId,
                ChatMessageType.POLL,
                request.question.trim(),
                pollAnonymous = request.anonymous,
            )
        pollOptionRepository.saveAllAndFlush(
            normalizedOptions.mapIndexed { index, option ->
                ChatPollOption(message = message, text = option, sequence = index + 1)
            },
        )
        return message.toResponse(userId).also { realtimeMessagingService.sendChatMessage(roomId, it) }
    }

    @Transactional
    fun votePoll(
        userId: Long,
        roomId: Long,
        messageId: Long,
        optionId: Long,
    ): ChatMessageResponse {
        findRoomForUpdate(roomId)
        val participant = findParticipant(roomId, userId)
        requireChatEnabled(participant.chatRoom)
        val message = findPollMessage(roomId, messageId)
        val option =
            pollOptionRepository.findByIdAndMessageId(optionId, messageId)
                ?: throw BaseException(ErrorCode.CHAT_POLL_OPTION_NOT_FOUND)
        val existingVote = pollVoteRepository.findByMessageIdAndUserId(messageId, userId)
        when {
            existingVote == null ->
                pollVoteRepository.saveAndFlush(ChatPollVote(message = message, option = option, user = participant.user))

            existingVote.option.id != option.id -> {
                existingVote.changeOption(option)
                pollVoteRepository.flush()
            }
        }
        return message.toResponse(userId).also {
            realtimeMessagingService.sendChatPollUpdated(roomId, message.toPollUpdatedResponse())
        }
    }

    @Transactional
    fun cancelPollVote(
        userId: Long,
        roomId: Long,
        messageId: Long,
    ): ChatMessageResponse {
        findRoomForUpdate(roomId)
        val participant = findParticipant(roomId, userId)
        requireChatEnabled(participant.chatRoom)
        val message = findPollMessage(roomId, messageId)
        pollVoteRepository.findByMessageIdAndUserId(messageId, userId)?.let {
            pollVoteRepository.delete(it)
            pollVoteRepository.flush()
        }
        return message.toResponse(userId).also {
            realtimeMessagingService.sendChatPollUpdated(roomId, message.toPollUpdatedResponse())
        }
    }

    @Transactional
    fun shareSettlementMemo(
        userId: Long,
        roomId: Long,
        request: CreateSettlementMemoRequest,
    ): ChatMessageResponse = saveSharedMessage(userId, roomId, ChatMessageType.SETTLEMENT_MEMO, request.memo.trim())

    @Transactional
    fun getMessages(
        userId: Long,
        roomId: Long,
        beforeMessageId: Long?,
        limit: Int,
        afterMessageId: Long? = null,
    ): ChatMessagePageResponse {
        findRoom(roomId)
        val participant = findParticipant(roomId, userId)
        val pageSize = limit.coerceIn(1, 100)
        val pageable = PageRequest.of(0, pageSize + 1)
        // BE-27②: afterMessageId 는 폴링용 정방향 커서다. 새로 온 것만 오래된 순서로 받아 간다.
        // 실시간 채널(WebSocket/SSE)을 새로 열지 않고 응답 크기만 줄이는 것이 목적이다.
        if (afterMessageId != null) {
            val fetchedAscending = messageRepository.findAllByChatRoomIdAndIdGreaterThanOrderByIdAsc(roomId, afterMessageId, pageable)
            val hasMore = fetchedAscending.size > pageSize
            val messagesAscending = fetchedAscending.take(pageSize)
            messagesAscending.lastOrNull()?.let { participant.readThrough(it.id) }
            return ChatMessagePageResponse(
                messages = messagesAscending.map { it.toResponse(userId) },
                // 다음 폴링에 그대로 afterMessageId 로 넣을 수 있도록 가장 최신 메시지 ID 를 준다.
                nextId = messagesAscending.lastOrNull()?.id?.takeIf { hasMore },
                hasNext = hasMore,
            )
        }
        val fetchedMessages =
            beforeMessageId?.let {
                messageRepository.findAllByChatRoomIdAndIdLessThanOrderByIdDesc(roomId, it, pageable)
            } ?: messageRepository.findAllByChatRoomIdOrderByIdDesc(roomId, pageable)
        val hasNext = fetchedMessages.size > pageSize
        val messagesDescending = fetchedMessages.take(pageSize)
        messagesDescending.firstOrNull()?.let { participant.readThrough(it.id) }
        return ChatMessagePageResponse(
            messages = messagesDescending.asReversed().map { it.toResponse(userId) },
            nextId = messagesDescending.lastOrNull()?.id?.takeIf { hasNext },
            hasNext = hasNext,
        )
    }

    @Transactional(readOnly = true)
    fun getCurrentRoadmap(
        userId: Long,
        roomId: Long,
        now: LocalDateTime = LocalDateTime.now(),
    ): CurrentTravelRoadmapResponse {
        val room = findParticipant(roomId, userId).chatRoom
        val today = now.toLocalDate()
        val lastTravelDate = room.endDate ?: room.startDate
        if (room.status != ChatRoomStatus.CONFIRMED || today < room.startDate || today > lastTravelDate) {
            return CurrentTravelRoadmapResponse(
                active = false,
                dayNumber = null,
                totalDays = room.tripDays,
                currentPlace = null,
                nextPlace = null,
                places = emptyList(),
            )
        }

        val dayNumber = ChronoUnit.DAYS.between(room.startDate, today).toInt() + 1
        val scheduledPlaces =
            room.course.places
                .filter { it.dayNumber == dayNumber }
                .sortedBy { it.sequence }
                .map { place -> place to place.visitTime?.let(today::atTime) }
        val current =
            scheduledPlaces
                .filter { (_, scheduledAt) -> scheduledAt != null && !scheduledAt.isAfter(now) }
                .maxWithOrNull(compareBy<Pair<TravelCoursePlace, LocalDateTime?>> { it.second }.thenBy { it.first.sequence })
        val next =
            scheduledPlaces
                .filter { (_, scheduledAt) -> scheduledAt?.isAfter(now) == true }
                .minWithOrNull(compareBy<Pair<TravelCoursePlace, LocalDateTime?>> { it.second }.thenBy { it.first.sequence })
        val responses =
            scheduledPlaces.map { (place, scheduledAt) ->
                place.toRoadmapResponse(
                    scheduledAt = scheduledAt,
                    progress =
                        when {
                            place.sequence == current?.first?.sequence -> TravelRoadmapProgress.CURRENT
                            scheduledAt != null && !scheduledAt.isAfter(now) -> TravelRoadmapProgress.COMPLETED
                            else -> TravelRoadmapProgress.UPCOMING
                        },
                )
            }
        return CurrentTravelRoadmapResponse(
            active = true,
            dayNumber = dayNumber,
            totalDays = room.tripDays,
            currentPlace = responses.firstOrNull { it.sequence == current?.first?.sequence },
            nextPlace = responses.firstOrNull { it.sequence == next?.first?.sequence },
            places = responses,
        )
    }

    private fun saveSharedMessage(
        userId: Long,
        roomId: Long,
        type: ChatMessageType,
        content: String,
        imageUrl: String? = null,
        tourismContent: TourismContent? = null,
        sharedLatitude: Double? = null,
        sharedLongitude: Double? = null,
        locationName: String? = null,
    ): ChatMessageResponse {
        val message =
            saveSharedMessageEntity(
                userId = userId,
                roomId = roomId,
                type = type,
                content = content,
                imageUrl = imageUrl,
                tourismContent = tourismContent,
                sharedLatitude = sharedLatitude,
                sharedLongitude = sharedLongitude,
                locationName = locationName,
            )
        return message.toResponse(userId).also { realtimeMessagingService.sendChatMessage(roomId, it) }
    }

    private fun saveSharedMessageEntity(
        userId: Long,
        roomId: Long,
        type: ChatMessageType,
        content: String,
        imageUrl: String? = null,
        tourismContent: TourismContent? = null,
        sharedLatitude: Double? = null,
        sharedLongitude: Double? = null,
        locationName: String? = null,
        pollAnonymous: Boolean? = null,
    ): ChatMessage {
        val participant = findParticipant(roomId, userId)
        val room = participant.chatRoom
        requireChatEnabled(room)
        val message =
            messageRepository.saveAndFlush(
                ChatMessage(
                    chatRoom = room,
                    sender = participant.user,
                    type = type,
                    content = content,
                    imageUrl = imageUrl,
                    tourismContent = tourismContent,
                    sharedLatitude = sharedLatitude,
                    sharedLongitude = sharedLongitude,
                    locationName = locationName,
                    pollAnonymous = pollAnonymous,
                ),
            )
        participant.readThrough(message.id)
        notificationService.notifyMessage(message)
        return message
    }

    private fun findPollMessage(
        roomId: Long,
        messageId: Long,
    ): ChatMessage =
        messageRepository
            .findByIdAndChatRoomId(messageId, roomId)
            ?.takeIf { it.type == ChatMessageType.POLL }
            ?: throw BaseException(ErrorCode.CHAT_POLL_NOT_FOUND)

    private fun requireCanShareMessage(
        userId: Long,
        roomId: Long,
    ) {
        val participant = findParticipant(roomId, userId)
        requireChatEnabled(participant.chatRoom)
    }

    private fun TravelCoursePlace.toRoadmapResponse(
        scheduledAt: LocalDateTime?,
        progress: TravelRoadmapProgress,
    ): TravelRoadmapPlaceResponse =
        TravelRoadmapPlaceResponse(
            contentId = tourismContent.contentId,
            sequence = sequence,
            title = tourismContent.title,
            thumbnail = tourismContent.thumbnail,
            latitude = tourismContent.latitude,
            longitude = tourismContent.longitude,
            scheduledAt = scheduledAt,
            progress = progress,
        )

    private fun resolveCourse(
        host: User,
        request: CreateChatRoomRequest,
    ): TravelCourse =
        when (request.courseType) {
            TravelCourseType.PUBLIC -> {
                if (request.courseId == null || request.customCourse != null) {
                    throw BaseException(ErrorCode.INVALID_TRAVEL_COURSE_SELECTION)
                }
                courseRepository.findByIdAndType(request.courseId, TravelCourseType.PUBLIC)
                    ?: throw BaseException(ErrorCode.TRAVEL_COURSE_NOT_FOUND)
            }

            TravelCourseType.CUSTOM -> {
                if (request.courseId != null || request.customCourse == null) {
                    throw BaseException(ErrorCode.INVALID_TRAVEL_COURSE_SELECTION)
                }
                createCustomCourse(host, request, request.customCourse)
            }
        }

    private fun createCustomCourse(
        host: User,
        request: CreateChatRoomRequest,
        customCourse: CreateCustomCourseRequest,
    ): TravelCourse {
        validateCustomCourseSchedule(customCourse.places, request.totalTripDays())
        val course =
            courseRepository.saveAndFlush(
                TravelCourse(
                    type = TravelCourseType.CUSTOM,
                    owner = host,
                    title = customCourse.title.trim(),
                    description = customCourse.description?.trim()?.takeIf(String::isNotEmpty),
                    durationMinutes = request.dayTripDurationMinutes(),
                    tripNights = request.tripNights(),
                    tripDays = request.tripDays(),
                ),
            )
        customCourse.places.forEach { place ->
            val tourismContent =
                tourismContentRepository.findByContentId(place.contentId)
                    ?: throw BaseException(ErrorCode.TOURISM_CONTENT_NOT_FOUND)
            coursePlaceRepository.save(
                course.addCustomPlace(
                    tourismContent = tourismContent,
                    dayNumber = place.dayNumber,
                    sequence = place.sequence,
                    visitTime = place.visitTime,
                ),
            )
        }
        val tags = courseTagRepository.findAllById(customCourse.tagIds).toList()
        if (tags.isEmpty()) throw BaseException(ErrorCode.TRAVEL_COURSE_TAG_NOT_FOUND)
        course.addTags(tags)
        return course
    }

    private fun promoteFirstApprovedWaiter(room: ChatRoom): User? {
        if (room.status != ChatRoomStatus.RECRUITING) return null
        val application =
            applicationRepository.findFirstByChatRoomIdAndStatusOrderByCreatedDateTimeAscIdAsc(
                room.id,
                JoinApplicationStatus.WAITLISTED,
            ) ?: return null
        applicationRepository.delete(application)
        applicationRepository.flush()
        val participant =
            participantRepository.saveAndFlush(
                ChatRoomParticipant(chatRoom = room, user = application.user, role = ChatParticipantRole.MEMBER),
            )
        val participantCount = participantRepository.countByChatRoomId(room.id).toInt()
        val latestMessageId = recordParticipantJoined(room, application.user, participantCount)
        participant.readThrough(latestMessageId)
        // BE-32 · 승격된 당사자에게 알린다. 예전에는 시스템 메시지만 남아서, 방을 열어 보지 않으면 알 길이 없었다.
        notificationService.notifyWaitlistPromoted(room, application.user, participant.id)
        return application.user
    }

    private fun recordParticipantJoined(
        room: ChatRoom,
        user: User,
        participantCount: Int,
    ): Long {
        var latest = saveSystemMessage(room, "${user.nickname()}님이 모임에 참여했어요.")
        if (room.maxParticipants - participantCount <= 1) {
            latest = saveSystemMessage(room, "모집 마감 임박입니다.")
        }
        return latest.id
    }

    private fun saveSystemMessage(
        room: ChatRoom,
        content: String,
    ): ChatMessage {
        val message =
            messageRepository.saveAndFlush(
                ChatMessage(chatRoom = room, type = ChatMessageType.SYSTEM, content = content),
            )
        realtimeMessagingService.sendChatMessage(
            room.id,
            ChatMessageResponse(
                messageId = message.id,
                type = ChatMessageType.SYSTEM,
                senderId = null,
                senderNickname = "시스템",
                content = content,
                createdAt = runCatching { message.createdDateTime }.getOrElse { LocalDateTime.now() },
            ),
        )
        return message
    }

    private fun ChatRoomParticipant.toMySummary(): MyChatRoomSummaryResponse {
        val room = chatRoom
        if (room.isChatArchived()) {
            return MyChatRoomSummaryResponse(
                roomId = room.id,
                courseId = room.course.id,
                title = room.roomTitle,
                description = room.description,
                startDate = room.startDate,
                endDate = room.endDate,
                chatAvailable = false,
                ended = true,
                coursePublicationAvailable = room.coursePublishableBy(user.id, requireEnded = false),
                myCourseRating = myCourseRating(room.id, user.id),
            )
        }
        val latest =
            messageRepository.findFirstByChatRoomIdOrderByIdDesc(room.id)
                ?: throw BaseException(ErrorCode.CHAT_ROOM_NO_MESSAGES)
        return MyChatRoomSummaryResponse(
            roomId = room.id,
            courseId = room.course.id,
            title = room.roomTitle,
            description = room.description,
            startDate = room.startDate,
            endDate = room.endDate,
            chatAvailable = true,
            thumbnail = room.thumbnail,
            status = room.status,
            recruitmentDDay = room.recruitmentDDay(),
            ended = room.hasEnded(),
            coursePublicationAvailable = room.coursePublishableBy(user.id, requireEnded = true),
            myCourseRating = myCourseRating(room.id, user.id),
            participantCount = participantCount(room.id),
            maxParticipants = room.maxParticipants,
            unreadMessageCount = messageRepository.countByChatRoomIdAndIdGreaterThan(room.id, lastReadMessageId),
            latestMessage = latest.toLatestResponse(),
        )
    }

    // BE-16: 목록(/search)과 상세(/{id})의 participantCount 가 어긋난다는 보고가 있어
    // 두 응답이 반드시 같은 기준을 쓰도록 집계를 이 함수 하나로 모았다.
    private fun participantCount(roomId: Long): Int = participantRepository.countByChatRoomId(roomId).toInt()

    private fun ChatRoom.toSearchResponse(favorite: Boolean): SearchChatRoomResponse =
        SearchChatRoomResponse(
            roomId = id,
            title = roomTitle,
            thumbnail = thumbnail,
            status = status,
            favorite = favorite,
            participantCount = participantCount(id),
            maxParticipants = maxParticipants,
            tags = course.tags.sortedBy { it.id }.map { TravelCourseTagResponse(it.id, it.name) },
            courseTitle = course.title,
            startDate = startDate,
        )

    private fun ChatRoom.toMapResponse(
        favorite: Boolean,
        distanceKm: Double,
    ): MapChatRoomResponse =
        MapChatRoomResponse(
            roomId = id,
            title = roomTitle,
            thumbnail = thumbnail,
            status = status,
            favorite = favorite,
            participantCount = participantCount(id),
            maxParticipants = maxParticipants,
            tags = course.tags.sortedBy { it.id }.map { TravelCourseTagResponse(it.id, it.name) },
            meetingLatitude = requireNotNull(meetingLatitude),
            meetingLongitude = requireNotNull(meetingLongitude),
            meetingDetails = meetingDetails,
            distanceMeters = round(distanceKm * METERS_PER_KILOMETER).toLong(),
            courseTitle = course.title,
            startDate = startDate,
        )

    private fun ChatRoom.toDetail(
        favorite: Boolean,
        canApply: Boolean,
        myParticipationStatus: MyParticipationStatus,
    ): ChatRoomDetailResponse {
        val participants = participantRepository.findAllByChatRoomIdOrderByCreatedDateTimeAsc(id)
        return ChatRoomDetailResponse(
            roomId = id,
            title = roomTitle,
            description = description,
            thumbnail = thumbnail,
            tripType = tripType,
            startDate = startDate,
            endDate = endDate,
            recruitmentDeadlineDate = recruitmentDeadlineDate,
            tripNights = tripNights,
            tripDays = tripDays,
            dayTripStartTime = dayTripStartTime,
            dayTripEndTime = dayTripEndTime,
            meetingLatitude = meetingLatitude,
            meetingLongitude = meetingLongitude,
            meetingDetails = meetingDetails,
            meetingDateTime = meetingDateTime,
            participationFee = participationFee,
            genderRestriction = genderRestriction,
            minimumAge = minimumAge,
            maximumAge = maximumAge,
            joinApprovalMode = joinApprovalMode,
            recruitmentDDay = recruitmentDDay(),
            courseTitle = course.title,
            tags = course.tags.sortedBy { it.id }.map { TravelCourseTagResponse(it.id, it.name) },
            hostId = host.id,
            hostProfileImageUrl =
                host.information
                    ?.profileFileName
                    ?.let(objectStorageRepository::getDownloadUrl),
            participantCount = participantCount(id),
            minimumParticipants = minimumParticipants,
            maxParticipants = maxParticipants,
            status = status,
            favorite = favorite,
            canApply = canApply,
            latestPinnedNotice =
                noticeRepository
                    .findFirstByChatRoomIdAndPinnedTrueAndContentIsNotNullOrderByCreatedDateTimeDescIdDesc(id)
                    ?.toResponse(),
            participants =
                participants.map {
                    ChatParticipantResponse(
                        userId = it.user.id,
                        profileImageUrl =
                            it.user.information
                                ?.profileFileName
                                ?.let(objectStorageRepository::getDownloadUrl),
                    )
                },
            // BE-23: 요약 응답과 같은 판정을 그대로 쓴다. 새로 계산하는 값이 아니다.
            chatAvailable = canChat(),
            myParticipationStatus = myParticipationStatus,
        )
    }

    private fun ChatRoom.matches(
        filter: MyChatRoomFilter,
        today: LocalDate = LocalDate.now(),
    ): Boolean {
        val ended = hasEnded(today)
        return when (filter) {
            MyChatRoomFilter.ALL -> true
            MyChatRoomFilter.RECRUITING -> status == ChatRoomStatus.RECRUITING && !ended
            MyChatRoomFilter.CONFIRMED -> status == ChatRoomStatus.CONFIRMED && !ended
            MyChatRoomFilter.ENDED -> ended
        }
    }

    private fun ChatRoom.hasEnded(today: LocalDate = LocalDate.now()): Boolean =
        status == ChatRoomStatus.CANCELLED || (endDate ?: startDate).isBefore(today)

    // BE-10: 세 클라이언트가 /chat-rooms/my + /my-waiting 을 더 불러 흉내 내던 값이다.
    // 호스트 → 참가자 → 신청 상태 순으로 판정한다.
    private fun myParticipationStatus(
        room: ChatRoom,
        userId: Long,
    ): MyParticipationStatus {
        if (room.host.id == userId) return MyParticipationStatus.HOST
        if (participantRepository.existsByChatRoomIdAndUserId(room.id, userId)) return MyParticipationStatus.JOINED
        val application =
            applicationRepository.findFirstByChatRoomIdAndUserIdAndStatusInOrderByCreatedDateTimeDescIdDesc(
                room.id,
                userId,
                ACTIVE_APPLICATION_STATUSES,
            ) ?: return MyParticipationStatus.NONE
        return when (application.status) {
            JoinApplicationStatus.PENDING -> MyParticipationStatus.APPLIED
            JoinApplicationStatus.WAITLISTED -> MyParticipationStatus.WAITING
            JoinApplicationStatus.REJECTED -> MyParticipationStatus.NONE
        }
    }

    private fun canApply(
        room: ChatRoom,
        user: User,
    ): Boolean {
        if (!room.canAcceptJoinApplication()) return false
        if (participantRepository.existsByChatRoomIdAndUserId(room.id, user.id) ||
            applicationRepository.existsByChatRoomIdAndUserIdAndStatusIn(room.id, user.id, ACTIVE_APPLICATION_STATUSES)
        ) {
            return false
        }
        // BE-34 · 눌러 보고 나서 막히는 것보다 버튼부터 잠그는 편이 낫다. `applyToJoin` 과 같은 규칙을 본다.
        if (kickHistoryRepository.existsByChatRoomIdAndKickedUserId(room.id, user.id)) return false
        return meetsJoinConditions(room, user)
    }

    private fun TravelCourse.toResponse(editable: Boolean) =
        TravelCourseResponse(
            id,
            title,
            type,
            editable,
            places.map {
                TravelCoursePlaceResponse(
                    contentId = it.tourismContent.contentId,
                    dayNumber = it.dayNumber,
                    sequence = it.sequence,
                    visitTime = it.visitTime,
                    title = it.tourismContent.title,
                    thumbnail = it.tourismContent.thumbnail,
                    latitude = it.tourismContent.latitude ?: 0.0,
                    longitude = it.tourismContent.longitude ?: 0.0,
                )
            },
        )

    private fun User.toApplicantProfile(): ApplicantProfileResponse {
        val info = information
        return ApplicantProfileResponse(
            id,
            nickname(),
            info?.profileFileName?.let(objectStorageRepository::getDownloadUrl),
            info?.gender,
            info?.birthDate?.let { Period.between(it, LocalDate.now()).years },
            mannerRating,
            participantRepository.countCompletedTrips(id).toInt(),
        )
    }

    private fun ChatMessage.toResponse(viewerUserId: Long? = null): ChatMessageResponse {
        val deleted = isDeleted()
        val sharedContent = tourismContent.takeUnless { deleted }
        val poll =
            if (!deleted && type == ChatMessageType.POLL) {
                val options = pollOptionRepository.findAllByMessageIdOrderBySequenceAsc(id)
                val votes = pollVoteRepository.findAllByMessageId(id)
                val votesByOption = votes.groupBy { it.option.id }
                ChatPollResponse(
                    question = content,
                    anonymous = pollAnonymous ?: true,
                    totalVoteCount = votes.size,
                    options =
                        options.map { option ->
                            val optionVotes = votesByOption[option.id].orEmpty()
                            ChatPollOptionResponse(
                                optionId = option.id,
                                text = option.text,
                                voteCount = optionVotes.size,
                                votedByMe = viewerUserId != null && optionVotes.any { it.user.id == viewerUserId },
                                voterNicknames =
                                    if (pollAnonymous == false) optionVotes.map { it.user.nickname() } else null,
                            )
                        },
                )
            } else {
                null
            }
        return ChatMessageResponse(
            messageId = id,
            type = type,
            senderId = sender?.id,
            senderNickname = sender?.nickname() ?: SYSTEM_NICKNAME,
            content = content,
            createdAt = createdDateTime,
            deleted = deleted,
            imageUrl = imageUrl.takeUnless { deleted },
            tourismContent =
                sharedContent?.let {
                    SharedTourismContentResponse(
                        contentId = it.contentId,
                        title = it.title,
                        address = listOfNotNull(it.address1, it.address2).joinToString(" ").takeIf(String::isNotEmpty),
                        thumbnail = it.thumbnail,
                        latitude = it.latitude,
                        longitude = it.longitude,
                    )
                },
            location =
                sharedLatitude?.takeUnless { deleted }?.let { latitude ->
                    SharedLocationResponse(latitude, requireNotNull(sharedLongitude), locationName)
                },
            poll = poll,
            replyTo =
                replyTo?.takeUnless { deleted }?.let {
                    RepliedChatMessageResponse(
                        messageId = it.id,
                        senderNickname = it.sender?.nickname() ?: SYSTEM_NICKNAME,
                        content = it.content,
                    )
                },
            mentions =
                if (deleted) {
                    emptyList()
                } else {
                    mentionedUsers
                        .sortedBy { it.id }
                        .map { user -> MentionedChatUserResponse(user.id, user.nickname()) }
                },
        )
    }

    private fun ChatMessage.toPollUpdatedResponse(): ChatPollUpdatedResponse {
        val poll = toResponse().poll ?: throw BaseException(ErrorCode.CHAT_POLL_NOT_FOUND)
        return ChatPollUpdatedResponse(
            messageId = id,
            totalVoteCount = poll.totalVoteCount,
            options =
                poll.options.map {
                    ChatPollUpdatedOptionResponse(
                        optionId = it.optionId,
                        voteCount = it.voteCount,
                        voterNicknames = it.voterNicknames,
                    )
                },
        )
    }

    private fun ChatMessage.toLatestResponse() =
        LatestChatMessageResponse(
            type = type,
            senderNickname = sender?.nickname() ?: SYSTEM_NICKNAME,
            content = content,
            sentAt = createdDateTime,
        )

    private fun ChatRoomNotice.toResponse() =
        ChatRoomNoticeResponse(
            noticeId = id,
            content = content,
            pinned = pinned,
            authorNickname = author.nickname(),
            createdAt = createdDateTime,
            updatedAt = updatedDateTime,
        )

    private fun User.nickname() = information?.nickname ?: "사용자 $id"

    private fun validateRequiredThumbnail(thumbnail: MultipartFile) {
        if (thumbnail.isEmpty) throw BaseException(ErrorCode.CHAT_ROOM_THUMBNAIL_REQUIRED)
        if (thumbnail.size > MAX_CHAT_ROOM_THUMBNAIL_BYTES || thumbnail.contentType?.startsWith("image/") != true) {
            throw BaseException(ErrorCode.INVALID_CHAT_ROOM_THUMBNAIL)
        }
    }

    private fun validateReplacementThumbnail(thumbnail: MultipartFile) {
        if (
            thumbnail.isEmpty ||
            thumbnail.size > MAX_CHAT_ROOM_THUMBNAIL_BYTES ||
            thumbnail.contentType?.startsWith("image/") != true
        ) {
            throw BaseException(ErrorCode.INVALID_CHAT_ROOM_THUMBNAIL)
        }
    }

    private fun scheduleThumbnailReplacement(
        previousThumbnailUrl: String?,
        newThumbnailKey: String,
    ) {
        if (!TransactionSynchronizationManager.isSynchronizationActive()) {
            previousThumbnailUrl?.let(objectStorageRepository::deleteByDownloadUrl)
            return
        }
        TransactionSynchronizationManager.registerSynchronization(
            object : TransactionSynchronization {
                override fun afterCommit() {
                    previousThumbnailUrl?.let(objectStorageRepository::deleteByDownloadUrl)
                }

                override fun afterCompletion(status: Int) {
                    if (status == TransactionSynchronization.STATUS_ROLLED_BACK) {
                        objectStorageRepository.delete(newThumbnailKey)
                    }
                }
            },
        )
    }

    private fun uploadChatImage(file: MultipartFile): String {
        val extension = fileExtension(file)
        val key =
            objectStorageRepository.upload(
                CHAT_IMAGE_PATH,
                ObjectStorageRepository.generateFileName(extension),
                file.inputStream,
            )
        return objectStorageRepository.getDownloadUrl(key)
    }

    private fun fileExtension(file: MultipartFile): String =
        file.originalFilename
            ?.substringAfterLast('.', missingDelimiterValue = "")
            ?.lowercase()
            ?.takeIf { it.matches(FILE_EXTENSION_PATTERN) }
            ?: DEFAULT_IMAGE_EXTENSION

    // BE-08: 입력하지 않는 것(null)은 허용하고, 입력했다면 공백을 제외하고 10~200자여야 한다.
    private fun validateApplicationMessageLength(applicationMessage: String?) {
        val trimmed = applicationMessage?.trim() ?: return
        if (trimmed.isEmpty()) return // 공백만 보낸 경우는 「입력하지 않음」과 같게 보고, 수동 승인 방에서 40010 으로 걸린다
        if (trimmed.length !in MIN_APPLICATION_MESSAGE_LENGTH..MAX_APPLICATION_MESSAGE_LENGTH) {
            throw BaseException(ErrorCode.INVALID_CHAT_JOIN_APPLICATION_MESSAGE)
        }
    }

    // BE-12: 모집 신고. 자동 숨김은 하지 않고 기록만 남긴다 — 모집은 참가자가 이미 붙어 있어 자동 처리가 위험하다.
    @Transactional
    fun reportRoom(
        userId: Long,
        roomId: Long,
        request: CreateChatRoomReportRequest,
    ) {
        val room = findRoom(roomId)
        if (room.host.id == userId) throw BaseException(ErrorCode.SELF_CHAT_ROOM_REPORT_NOT_ALLOWED)
        if (chatRoomReportRepository.existsByChatRoomIdAndReporterId(roomId, userId)) {
            throw BaseException(ErrorCode.CHAT_ROOM_ALREADY_REPORTED)
        }
        chatRoomReportRepository.saveAndFlush(
            ChatRoomReport(
                chatRoom = room,
                reporter = findUser(userId),
                reason = request.reason,
                details = request.details?.trim()?.takeIf(String::isNotEmpty),
            ),
        )
    }

    // BE-12: 멤버 신고. 신고와 차단은 별개다 — 앱의 「이 유저를 차단할게요」는 기존 차단 API 를 따로 부르면 된다.
    // 이미 차단한 상대도 신고할 수 있어야 하므로 차단 관계를 막지 않는다.
    @Transactional
    fun reportMember(
        userId: Long,
        roomId: Long,
        memberId: Long,
        request: CreateUserReportRequest,
    ) {
        if (userId == memberId) throw BaseException(ErrorCode.SELF_USER_REPORT_NOT_ALLOWED)
        val room = findRoom(roomId)
        // 그 방에 있었던 사람만 신고할 수 있다. 참가자가 아니면 신고할 근거가 없다.
        if (!participantRepository.existsByChatRoomIdAndUserId(roomId, memberId) && room.host.id != memberId) {
            throw BaseException(ErrorCode.CHAT_ROOM_MEMBER_NOT_FOUND)
        }
        requireParticipant(roomId, userId)
        if (userReportRepository.existsByReportedUserIdAndReporterId(memberId, userId)) {
            throw BaseException(ErrorCode.USER_ALREADY_REPORTED)
        }
        userReportRepository.saveAndFlush(
            UserReport(
                reportedUser = findUser(memberId),
                reporter = findUser(userId),
                chatRoom = room,
                reason = request.reason,
                details = request.details?.trim()?.takeIf(String::isNotEmpty),
            ),
        )
    }

    @Transactional(readOnly = true)
    fun getRoomReportReasons(): List<ChatRoomReportReasonResponse> =
        ChatRoomReportReason.entries.map { ChatRoomReportReasonResponse(reason = it, displayName = it.displayName) }

    @Transactional(readOnly = true)
    fun getMemberReportReasons(): List<UserReportReasonResponse> =
        UserReportReason.entries.map { UserReportReasonResponse(reason = it, displayName = it.displayName) }

    private fun requireJoinConditions(
        room: ChatRoom,
        user: User,
    ) {
        if (!meetsJoinConditions(room, user)) {
            throw BaseException(ErrorCode.CHAT_ROOM_JOIN_CONDITION_NOT_MET)
        }
    }

    private fun meetsJoinConditions(
        room: ChatRoom,
        user: User,
    ): Boolean {
        val information = user.information
        val genderMatches =
            when (room.genderRestriction) {
                GenderRestriction.NONE -> true
                GenderRestriction.FEMALE_ONLY -> information?.gender == Gender.F
                GenderRestriction.MALE_ONLY -> information?.gender == Gender.M
            }
        if (!genderMatches) return false

        val minimumAge = room.minimumAge
        val maximumAge = room.maximumAge
        val ageMatches =
            if (minimumAge == null && maximumAge == null) {
                true
            } else {
                information
                    ?.birthDate
                    ?.let { Period.between(it, LocalDate.now()).years }
                    ?.let { age ->
                        (minimumAge == null || age >= minimumAge) &&
                            (maximumAge == null || age <= maximumAge)
                    } == true
            }
        return ageMatches
    }

    private fun requireParticipant(
        roomId: Long,
        userId: Long,
    ) {
        if (!participantRepository.existsByChatRoomIdAndUserId(roomId, userId)) {
            throw BaseException(ErrorCode.CHAT_ROOM_NOT_PARTICIPANT)
        }
    }

    private fun findParticipant(
        roomId: Long,
        userId: Long,
    ): ChatRoomParticipant =
        participantRepository.findByChatRoomIdAndUserId(roomId, userId)
            ?: throw BaseException(ErrorCode.CHAT_ROOM_NOT_PARTICIPANT)

    private fun requireChatEnabled(room: ChatRoom) {
        if (!room.canChat()) throw BaseException(ErrorCode.CHAT_DISABLED)
    }

    private fun requireHost(
        room: ChatRoom,
        userId: Long,
    ) {
        if (room.host.id != userId) throw BaseException(ErrorCode.CHAT_ROOM_HOST_REQUIRED)
    }

    /** 취소된 모집에도 신청 행은 남는다. 그 신청을 승인·거절하면 닫힌 방에 참가자가 생기거나 결과 알림이 잘못 간다. */
    private fun requireNotCancelled(room: ChatRoom) {
        if (room.status == ChatRoomStatus.CANCELLED) throw BaseException(ErrorCode.CHAT_ROOM_CLOSED)
    }

    private fun findRoom(id: Long): ChatRoom {
        val room =
            roomRepository.findById(id).orElseThrow {
                BaseException(ErrorCode.CHAT_ROOM_NOT_FOUND, ErrorCode.CHAT_ROOM_NOT_FOUND.errorMessage)
            }
        if (room.isChatArchived()) throw BaseException(ErrorCode.CHAT_ROOM_NOT_FOUND)
        return room
    }

    private fun findRoomForUpdate(id: Long): ChatRoom {
        val room = roomRepository.findByIdForUpdate(id) ?: throw BaseException(ErrorCode.CHAT_ROOM_NOT_FOUND)
        if (room.isChatArchived()) throw BaseException(ErrorCode.CHAT_ROOM_NOT_FOUND)
        return room
    }

    private fun findUser(id: Long) = userRepository.findById(id).orElseThrow { UserNotFoundException(id) }

    private fun findPublicCourse(courseId: Long): TravelCourse =
        courseRepository.findByIdAndType(courseId, TravelCourseType.PUBLIC)
            ?: throw BaseException(ErrorCode.TRAVEL_COURSE_NOT_FOUND)

    private fun validateCustomCourseSchedule(
        places: List<CustomCoursePlaceRequest>,
        tripDays: Int,
    ) {
        val placesByDay = places.groupBy { it.dayNumber }
        val includesEveryTripDay = placesByDay.keys == (1..tripDays).toSet()
        val hasAtLeastTwoPlacesEveryDay = placesByDay.values.all { it.size >= MIN_PLACES_PER_DAY }
        val hasUniqueSequencesEveryDay =
            placesByDay.values.all { dailyPlaces -> dailyPlaces.map { it.sequence }.distinct().size == dailyPlaces.size }
        if (!includesEveryTripDay || !hasAtLeastTwoPlacesEveryDay || !hasUniqueSequencesEveryDay) {
            throw BaseException(ErrorCode.INVALID_TRAVEL_COURSE_SCHEDULE)
        }
    }

    private fun TravelCourse.toInformationResponse(
        travelTime: String,
        regionNames: Map<String, String> = regionNamesByLegalDongCode(),
    ): TravelCourseInformationResponse =
        TravelCourseInformationResponse(
            courseId = id,
            title = title,
            description = description,
            type = type,
            travelTime = travelTime,
            distanceKm = totalDistanceKm(),
            averageRating = courseRatingRepository.findAverageByCourseId(id)?.rounded(1),
            ratingCount = courseRatingRepository.countByCourseId(id),
            tags = tags.sortedBy { it.id }.map { TravelCourseTagResponse(it.id, it.name) },
            // BE-22 · 큐레이션한 표지가 있으면 그것을, 없으면 지금까지처럼 첫 방문지 사진을 쓴다.
            thumbnail = thumbnail ?: places.firstOrNull()?.tourismContent?.thumbnail,
            places = toResponse(editable = false).places,
            region = regionName(regionNames),
            creatorUserId = creatorUserIdOrNull(),
            creatorNickname = creatorNicknameOrNull(),
        )

    // BE-14 · 코스에는 지역 컬럼이 없다. 첫 방문지의 법정동 코드로 시군구명을 찾아 채운다.
    // 목록 응답이 코스마다 조회하지 않도록 법정동 표(경북 전체가 수십 행)를 한 번만 읽어 넘긴다.
    private fun regionNamesByLegalDongCode(): Map<String, String> =
        legalDongCodeRepository.findAll().associate { "${it.regionCode}:${it.signguCode}" to it.signguName }

    private fun TravelCourse.regionName(regionNames: Map<String, String>): String? {
        val content = places.firstOrNull()?.tourismContent ?: return null
        val regionCode = content.regionCode ?: return null
        val signguCode = content.signguCode ?: return null
        return regionNames["$regionCode:$signguCode"]
    }

    // BE-15·BE-29 · 같은 뿌리라 한곳에서 판단한다. 닉네임·사진과 같이 「표시를 허용한 경우」에만 준다.

    /**
     * 호스트가 이 방의 커스텀 코스를 **지금 공개할 수 있는가**.
     * **이미 공개했으면 false** — 그러지 않으면 화면이 「코스 공개하기」를 내주고 누른 뒤에야 409 로 거절된다.
     */
    private fun ChatRoom.coursePublishableBy(
        userId: Long,
        requireEnded: Boolean,
    ): Boolean =
        host.id == userId &&
            course.type == TravelCourseType.CUSTOM &&
            course.publicationStatus != CoursePublicationStatus.PUBLISHED &&
            (!requireEnded || hasCompletedTrip())

    /** 내가 이 여행의 코스에 준 평점. 없으면 null — 화면이 별을 다시 그릴 수 있어야 한다. */
    private fun myCourseRating(
        roomId: Long,
        userId: Long,
    ): Int? = courseRatingRepository.findByChatRoomIdAndUserId(roomId, userId)?.score

    private fun TravelCourse.creatorUserIdOrNull(): Long? = owner?.id?.takeIf { showCreatorNickname }

    /**
     * 목록 카드에 쓸 작성자 닉네임. **상세와 같은 조건**이다 — 표시를 허용하지 않았으면 null.
     * 탈퇴 등으로 `owner` 가 없어도 공개 시점에 찍어 둔 [TravelCourse.creatorNickname] 이 남아 있다.
     */
    private fun TravelCourse.creatorNicknameOrNull(): String? =
        if (showCreatorNickname) owner?.information?.nickname ?: creatorNickname else null

    companion object {
        private const val SYSTEM_NICKNAME = "시스템"
        private const val POPULAR_COURSE_LIMIT = 3
        private const val MIN_PLACES_PER_DAY = 2
        private const val CHAT_ROOM_THUMBNAIL_PATH = "chat-room/thumbnail/"
        private const val CHAT_IMAGE_PATH = "chat/message/image/"
        private const val MAX_CHAT_ROOM_THUMBNAIL_BYTES = 20L * 1024 * 1024
        private const val MAX_CHAT_IMAGE_BYTES = 20L * 1024 * 1024
        private const val MAX_DISCOVER_ROOM_LIMIT = 20
        private const val NO_USER_ID = -1L
        private const val MIN_APPLICATION_MESSAGE_LENGTH = 10
        private const val MAX_APPLICATION_MESSAGE_LENGTH = 200
        private const val DEFAULT_IMAGE_EXTENSION = "jpg"
        private const val WEBP_EXTENSION = "webp"
        private const val WEBP_CONTENT_TYPE = "image/webp"
        private val FILE_EXTENSION_PATTERN = Regex("[a-z0-9]{1,10}")
        private val ACTIVE_APPLICATION_STATUSES = listOf(JoinApplicationStatus.PENDING, JoinApplicationStatus.WAITLISTED)
    }
}

private fun ChatRoom.toCourseRoomResponse() =
    TravelCourseRoomResponse(
        roomId = id,
        tripType = tripType,
        startDate = startDate,
        endDate = endDate,
        dayTripStartTime = dayTripStartTime,
        dayTripEndTime = dayTripEndTime,
    )

private fun TravelCourse.travelTimeText(): String =
    durationMinutes?.let(::formatDurationMinutes)
        ?: if (tripNights != null && tripDays != null) "${tripNights}박 ${tripDays}일" else "정보 없음"

private fun CreateChatRoomRequest.dayTripDurationMinutes(): Long? =
    if (endDate == null) Duration.between(requireNotNull(dayTripStartTime), requireNotNull(dayTripEndTime)).toMinutes() else null

private fun validateTripSchedule(request: CreateChatRoomRequest) {
    val valid =
        when (request.tripType) {
            TripType.DAY_TRIP ->
                request.endDate == null &&
                    request.dayTripStartTime != null &&
                    request.dayTripEndTime != null &&
                    request.dayTripStartTime < request.dayTripEndTime

            TripType.OVERNIGHT ->
                request.endDate?.isAfter(request.startDate) == true &&
                    request.dayTripStartTime == null &&
                    request.dayTripEndTime == null
        }
    if (!valid) throw BaseException(ErrorCode.INVALID_TRIP_SCHEDULE)
}

private fun validateRoomDates(
    request: CreateChatRoomRequest,
    today: LocalDate = LocalDate.now(),
) {
    if (request.startDate.isBefore(today)) throw BaseException(ErrorCode.PAST_CHAT_ROOM_START_DATE)
    if (request.recruitmentDeadlineDate.isBefore(today)) throw BaseException(ErrorCode.PAST_RECRUITMENT_DEADLINE_DATE)
    if (!ChatRoom.isRecruitmentDeadlineAllowed(request.startDate, request.recruitmentDeadlineDate)) {
        throw BaseException(ErrorCode.INVALID_RECRUITMENT_DEADLINE)
    }
    if (request.meetingDateTime.toLocalDate().isAfter(request.startDate)) {
        throw BaseException(ErrorCode.INVALID_MEETING_INFORMATION)
    }
    if (request.meetingDateTime.toLocalDate().isBefore(today)) throw BaseException(ErrorCode.PAST_MEETING_DATE)
}

private fun validateMinimumParticipants(request: CreateChatRoomRequest) {
    val minimumParticipants = request.minimumParticipants
    if (minimumParticipants == null || minimumParticipants !in ChatRoom.MINIMUM_PARTICIPANTS..request.maxParticipants) {
        throw BaseException(ErrorCode.INVALID_MINIMUM_PARTICIPANTS)
    }
}

private fun validateAgeRestriction(request: CreateChatRoomRequest) {
    val minimumAge = request.minimumAge
    val maximumAge = request.maximumAge
    val valid = minimumAge == null || maximumAge == null || minimumAge <= maximumAge
    if (!valid) throw BaseException(ErrorCode.INVALID_CHAT_ROOM_AGE_RESTRICTION)
}

private fun CreateChatRoomRequest.tripDays(): Int? =
    endDate?.let {
        java.time.temporal.ChronoUnit.DAYS
            .between(startDate, it)
            .toInt() + 1
    }

private fun CreateChatRoomRequest.tripNights(): Int? = tripDays()?.minus(1)

private fun CreateChatRoomRequest.totalTripDays(): Int = tripDays() ?: 1

private fun ChatRoom.travelTimeText(): String =
    if (tripDays == 1) {
        val minutes = Duration.between(requireNotNull(dayTripStartTime), requireNotNull(dayTripEndTime)).toMinutes()
        formatDurationMinutes(minutes)
    } else {
        "${tripNights}박 ${tripDays}일"
    }

private fun formatDurationMinutes(minutes: Long): String = "${minutes / 60}시간 ${minutes % 60}분".replace(" 0분", "")

private fun TravelCourse.totalDistanceKm(): Double =
    places
        .zipWithNext()
        .sumOf { (from, to) ->
            val fromLatitude = from.tourismContent.latitude ?: return@sumOf 0.0
            val fromLongitude = from.tourismContent.longitude ?: return@sumOf 0.0
            val toLatitude = to.tourismContent.latitude ?: return@sumOf 0.0
            val toLongitude = to.tourismContent.longitude ?: return@sumOf 0.0
            haversineKm(fromLatitude, fromLongitude, toLatitude, toLongitude)
        }.rounded(1)

private fun haversineKm(
    latitude1: Double,
    longitude1: Double,
    latitude2: Double,
    longitude2: Double,
): Double {
    val latitudeDistance = Math.toRadians(latitude2 - latitude1)
    val longitudeDistance = Math.toRadians(longitude2 - longitude1)
    val value =
        sin(latitudeDistance / 2).pow(2) +
            cos(Math.toRadians(latitude1)) * cos(Math.toRadians(latitude2)) * sin(longitudeDistance / 2).pow(2)
    return 2 * EARTH_RADIUS_KM * asin(sqrt(value))
}

private fun Double.rounded(scale: Int): Double {
    val factor = 10.0.pow(scale)
    return round(this * factor) / factor
}

private fun validateMapSearchArea(
    latitude: Double,
    longitude: Double,
    radiusKm: Double,
) {
    if (
        !latitude.isFinite() ||
        latitude !in -90.0..90.0 ||
        !longitude.isFinite() ||
        longitude !in -180.0..180.0 ||
        !radiusKm.isFinite() ||
        radiusKm <= 0.0 ||
        radiusKm > MAX_MAP_SEARCH_RADIUS_KM
    ) {
        throw BaseException(ErrorCode.INVALID_MAP_SEARCH_AREA)
    }
}

private fun normalizeLongitude(longitude: Double): Double = ((longitude + 540.0) % 360.0) - 180.0

private const val EARTH_RADIUS_KM = 6371.0088
private const val MAX_MAP_SEARCH_RADIUS_KM = 200.0
private const val METERS_PER_KILOMETER = 1000.0
