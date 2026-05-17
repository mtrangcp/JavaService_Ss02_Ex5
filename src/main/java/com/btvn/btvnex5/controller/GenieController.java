package com.btvn.btvnex5.controller;

import com.btvn.btvnex5.exception.GenieException;
import com.btvn.btvnex5.model.WishLog;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/api/v1/genie")
public class GenieController {

    // Giới hạn 3 điều ước bằng biến đếm Thread-safe
    private final AtomicInteger wishCounter = new AtomicInteger(0);
    private final List<WishLog> wishHistory = Collections.synchronizedList(new ArrayList<>());

    // Kho dữ liệu lời khuyên ngẫu nhiên cho điều ước số 3
    private final List<String> wisdomPool = Arrays.asList(
            "Hãy kiên nhẫn, điều vĩ đại cần thời gian.",
            "Đừng tìm kiếm sự hoàn hảo, hãy tìm kiếm sự tiến bộ.",
            "Thất bại lớn nhất là khi bạn ngừng cố gắng."
    );

    // kiểm tra số lượt ước
    private void checkWishLimit(String wishType) {
        if (wishCounter.get() >= 3) {
            String errorMsg = "Thần đèn đã hết lượt ước! Bạn chỉ được tối đa 3 điều ước.";
            wishHistory.add(new WishLog(wishType, "REJECTED", errorMsg));
            throw new GenieException(errorMsg);
        }
    }

    /**
     * ĐIỀU ƯỚC 1: Tạo một cơ hội sự nghiệp
     * POST /api/v1/genie/wishes/career
     */
    @PostMapping("/wishes/career")
    public ResponseEntity<Map<String, String>> wishForCareer(@RequestBody Map<String, String> requestBody) {
        String wishType = "Career Wish";

        checkWishLimit(wishType);

        String jobTitle = requestBody.get("jobTitle");
        if (jobTitle == null || jobTitle.trim().isEmpty()) {
            String badRequestMsg = "Lỗi: Bạn phải nêu rõ tên công việc mong muốn!";
            wishHistory.add(new WishLog(wishType, "INVALID_INPUT", badRequestMsg));
            throw new IllegalArgumentException(badRequestMsg);
        }

        if (jobTitle.equalsIgnoreCase("Giàu có") || jobTitle.contains("tỷ phú")) {
            String forbiddenMsg = "Ước giàu có trực tiếp là không hợp lệ! Thần đèn chỉ giúp bạn có công việc tốt để tự kiếm tiền.";
            wishHistory.add(new WishLog(wishType, "REJECTED", forbiddenMsg));
            throw new GenieException(forbiddenMsg);
        }

        wishCounter.incrementAndGet();
        String successMsg = "Thần đèn đã mở ra cơ hội giúp bạn trở thành: " + jobTitle;
        wishHistory.add(new WishLog(wishType, "SUCCESS", successMsg));

        Map<String, String> response = new HashMap<>();
        response.put("fulfillment", successMsg);
        response.put("wishesUsed", String.valueOf(wishCounter.get()));
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * ĐIỀU ƯỚC 2: Nâng cấp sức khỏe
     * PUT /api/v1/genie/wishes/health
     */
    @PutMapping("/wishes/health")
    public ResponseEntity<Map<String, String>> wishForHealth(@RequestBody Map<String, Integer> requestBody) {
        String wishType = "Health Wish";
        checkWishLimit(wishType);

        Integer targetHealthScore = requestBody.get("targetScore");
        if (targetHealthScore == null || targetHealthScore <= 0 || targetHealthScore > 100) {
            String errorMsg = "Chỉ số sức khỏe mong muốn phải nằm trong khoảng từ 1 đến 100!";
            wishHistory.add(new WishLog(wishType, "INVALID_INPUT", errorMsg));
            throw new IllegalArgumentException(errorMsg);
        }

        wishCounter.incrementAndGet();
        String successMsg = "Thần đèn đã tăng cường sinh lực cho bạn, chỉ số sức khỏe đạt: " + targetHealthScore + "%";
        wishHistory.add(new WishLog(wishType, "SUCCESS", successMsg));

        Map<String, String> response = new HashMap<>();
        response.put("fulfillment", successMsg);
        response.put("wishesUsed", String.valueOf(wishCounter.get()));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /**
     * ĐIỀU ƯỚC 3: Nhận lời khuyên thông thái
     * GET /api/v1/genie/wishes/wisdom
     */
    @GetMapping("/wishes/wisdom")
    public ResponseEntity<Map<String, String>> wishForWisdom() {
        String wishType = "Wisdom Wish";
        checkWishLimit(wishType);

        wishCounter.incrementAndGet();
        String randomWisdom = wisdomPool.get(new Random().nextInt(wisdomPool.size()));
        String successMsg = "Lời khuyên từ Thần đèn: " + randomWisdom;
        wishHistory.add(new WishLog(wishType, "SUCCESS", successMsg));

        Map<String, String> response = new HashMap<>();
        response.put("fulfillment", successMsg);
        response.put("wishesUsed", String.valueOf(wishCounter.get()));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /**
     * XEM LỊCH SỬ ĐIỀU ƯỚC
     * GET /api/v1/genie/history
     */
    @GetMapping("/history")
    public ResponseEntity<List<WishLog>> getGenieHistory() {
        return new ResponseEntity<>(wishHistory, HttpStatus.OK);
    }
}