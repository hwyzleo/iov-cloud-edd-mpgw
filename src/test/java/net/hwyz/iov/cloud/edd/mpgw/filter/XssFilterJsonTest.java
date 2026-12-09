package net.hwyz.iov.cloud.edd.mpgw.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 网关 XSS 过滤的 JSON 兼容性测试。
 * <p>
 * 管理端保存富文本（如 CMS 活动/文章/协议正文）时，整段 HTML 位于 JSON 字符串值中；
 * 历史实现对整包 JSON 做 HTML 清洗会破坏转义引号，导致下游「请求体格式不合法」。
 *
 * @author hwyz_leo
 */
class XssFilterJsonTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    @DisplayName("富文本含 img 标签时保留原始 JSON 并保持可解析")
    void keepsRichTextJsonParseable() throws Exception {
        String body = "{\"title\":\"活动\",\"body\":\"自从有了车，生活发生了哪些改变？"
                + "<p><img src=\\\"https://openiov.example.com/a.jpg\\\" alt=\\\"活动图片\\\"></p>\"}";
        String sanitized = XssFilter.sanitizeJsonBody(body, mapper);
        assertEquals(body, sanitized);
        assertNotNull(mapper.readTree(sanitized));
    }

    @Test
    @DisplayName("普通 JSON 中的脚本标签仍被清洗且结果可解析")
    void cleansScriptInPlainJson() throws Exception {
        String body = "{\"name\":\"<script>alert(1)</script>\"}";
        String sanitized = XssFilter.sanitizeJsonBody(body, mapper);
        assertNotNull(mapper.readTree(sanitized));
        assertTrue(sanitized.indexOf("<script>") < 0, sanitized);
    }

    @Test
    @DisplayName("空请求体与纯文本原样返回")
    void keepsEmptyAndText() {
        assertEquals("", XssFilter.sanitizeJsonBody("", mapper));
        assertEquals("plain", XssFilter.sanitizeJsonBody("plain", mapper));
    }
}
