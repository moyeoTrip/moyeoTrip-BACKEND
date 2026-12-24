package kr.hanchae.moyeotrip.service.search

import kr.hanchae.moyeotrip.controller.search.response.PopularSearchKeywordResponse
import kr.hanchae.moyeotrip.controller.search.response.PopularSearchRankTrend
import kr.hanchae.moyeotrip.repository.PopularSearchKeywordRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class PopularSearchKeywordService(
    private val repository: PopularSearchKeywordRepository,
) {
    fun record(keyword: String?) {
        val normalizedKeyword = keyword.normalize()?.takeIf(::isCountable) ?: return
        runCatching { repository.increment(normalizedKeyword) }
            .onFailure { exception -> logger.warn("인기 검색어 집계를 건너뜁니다. keyword={}", normalizedKeyword, exception) }
    }

    fun getPopularKeywords(limit: Int): List<PopularSearchKeywordResponse> =
        runCatching {
            repository.findTop(limit).mapIndexed { index, keyword ->
                val currentRank = index + 1
                val rankChange = keyword.previousRank?.minus(currentRank)
                PopularSearchKeywordResponse(
                    rank = currentRank,
                    keyword = keyword.keyword,
                    searchCount = keyword.searchCount,
                    rankTrend = rankChange.toTrend(),
                    rankChange = rankChange,
                )
            }
        }.onFailure { exception ->
            logger.warn("인기 검색어 조회에 실패해 빈 목록을 반환합니다.", exception)
        }.getOrDefault(emptyList())

    private fun Int?.toTrend(): PopularSearchRankTrend =
        when {
            this == null -> PopularSearchRankTrend.NEW
            this > 0 -> PopularSearchRankTrend.UP
            this < 0 -> PopularSearchRankTrend.DOWN
            else -> PopularSearchRankTrend.SAME
        }

    private fun String?.normalize(): String? =
        this
            ?.trim()
            ?.replace(WHITESPACE_REGEX, " ")
            ?.lowercase()
            ?.takeIf(String::isNotEmpty)

    // 인기 검색어는 모든 사용자에게 보인다. 입력 중인 조각과 주소는 검색은 되더라도 집계하지 않는다.
    private fun isCountable(keyword: String): Boolean =
        keyword.length >= MIN_KEYWORD_LENGTH &&
            !INCOMPLETE_HANGUL_REGEX.containsMatchIn(keyword) &&
            !ADDRESS_LIKE_REGEX.containsMatchIn(keyword)

    companion object {
        private const val MIN_KEYWORD_LENGTH = 2
        private val WHITESPACE_REGEX = Regex("\\s+")

        // 조합이 끝나지 않은 낱자(예: "경ㅈ")
        private val INCOMPLETE_HANGUL_REGEX = Regex("[ㄱ-ㅣ]")

        // 웹 주소·이메일과 지우다 만 조각(예: "example.c", "example.")
        private val ADDRESS_LIKE_REGEX = Regex("://|@|[a-z][a-z0-9-]*\\.([a-z]|$)")
        private val logger = LoggerFactory.getLogger(PopularSearchKeywordService::class.java)
    }
}
