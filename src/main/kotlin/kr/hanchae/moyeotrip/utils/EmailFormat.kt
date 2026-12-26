package kr.hanchae.moyeotrip.utils

/**
 * 새 이메일 계정에 받는 일반적인 이메일 형식. Firebase는 한글·끝 점 같은 값도 받으므로 서버에서 한 번 더 거른다.
 * 앞부분은 영문·숫자와 . _ % + - (점으로 시작·끝나거나 연달아 쓰지 않음), 도메인은 영문·숫자·하이픈 묶음을 점으로 잇고
 * 마지막은 영문 2자 이상이다.
 */
object EmailFormat {
    private const val MAX_LENGTH = 254
    private val PATTERN =
        Regex("^[A-Za-z0-9_%+-]+(\\.[A-Za-z0-9_%+-]+)*@([A-Za-z0-9]([A-Za-z0-9-]*[A-Za-z0-9])?\\.)+[A-Za-z]{2,}$")

    fun isValid(email: String?): Boolean = email != null && email.length <= MAX_LENGTH && PATTERN.matches(email)
}
