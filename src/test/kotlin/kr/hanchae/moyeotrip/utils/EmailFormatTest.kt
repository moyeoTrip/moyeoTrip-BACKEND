package kr.hanchae.moyeotrip.utils

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class EmailFormatTest {
    @Test
    fun `일반적인 이메일 주소는 받는다`() {
        listOf(
            "user@example.com",
            "first.last+tag@sub.example.co.kr",
            "a_b-c%d@my-domain.io",
            "USER123@EXAMPLE.COM",
        ).forEach { assertTrue(EmailFormat.isValid(it), it) }
    }

    @Test
    fun `한글 공백 끝 점 같은 잘못된 주소는 거절한다`() {
        listOf(
            null,
            "",
            "ㅁㅇ@ㄴㄹ.",
            "한글@example.com",
            "user@예시.com",
            "user @example.com",
            "user@example.com ",
            "user@example.",
            "user@example",
            ".user@example.com",
            "user.@example.com",
            "us..er@example.com",
            "user@-example.com",
            "user@example..com",
            "user@@example.com",
            "user@example.c",
            "a".repeat(250) + "@example.com",
        ).forEach { assertFalse(EmailFormat.isValid(it), "$it") }
    }
}
