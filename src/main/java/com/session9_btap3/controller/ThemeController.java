package com.session9_btap3.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    /**
     * API 1: Thiết lập giao diện và gửi về Client
     * Thời hạn: 30 ngày | Bảo mật: HttpOnly
     */
    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String selectedTheme, HttpServletResponse response) {
        // 1. Tạo Cookie mới
        Cookie themeCookie = new Cookie("theme_pref", selectedTheme);

        // 2. Thiết lập thời gian sống: 30 ngày = 30 * 24 * 60 * 60 giây
        int secondsIn30Days = 30 * 24 * 60 * 60;
        themeCookie.setMaxAge(secondsIn30Days);

        // 3. CHẶN XSS: Bật cờ HttpOnly
        themeCookie.setHttpOnly(true);

        // 4. Đường dẫn áp dụng cho toàn bộ domain
        themeCookie.setPath("/");

        // 5. Gửi Cookie về cho trình duyệt khách hàng
        response.addCookie(themeCookie);

        return "redirect:/"; // Quay lại trang chủ sau khi đổi giao diện
    }

    /**
     * API 2: Hiển thị trang chủ và trích xuất thiết lập cũ
     */
    @GetMapping("/")
    public String showHome(
            @CookieValue(value = "theme_pref", defaultValue = "light") String currentTheme,
            Model model
    ) {
        // Đưa cấu hình giao diện vào Model để hiển thị lên HTML
        model.addAttribute("currentTheme", currentTheme);

        return "home";
    }
}
