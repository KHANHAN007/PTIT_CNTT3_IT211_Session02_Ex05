package com.session02.ex05.service;

import com.session02.ex05.dto.ItemWishRequest;
import com.session02.ex05.dto.StatusWishRequest;
import com.session02.ex05.dto.WishHistory;
import com.session02.ex05.dto.WishResponse;
import com.session02.ex05.exception.BadWishRequestException;
import com.session02.ex05.exception.ForbiddenWishException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class GenieService {

    private static final int MAX_WISHES = 3;

    private static int usedWishes = 0;

    private static final List<WishHistory> history = new ArrayList<>();

    public WishResponse createItem(ItemWishRequest request) {
        if (request.getItemName() == null || request.getItemName().isBlank()) {
            addHistory(
                    "CREATE_ITEM",
                    "missing itemName",
                    "REJECTED",
                    "Thiếu tên vật phẩm"
            );
            throw new BadWishRequestException("Vui lòng nhập itemName");
        }

        checkForbiddenContent(request.getItemName(), "CREATE_ITEM");

        checkRemainingWishes("CREATE_ITEM", request.getItemName());

        usedWishes++;

        String message = "Thần đèn đã tạo vật phẩm: " + request.getItemName();

        addHistory(
                "CREATE_ITEM",
                request.getItemName(),
                "SUCCESS",
                message
        );

        return new WishResponse(message, getRemainingWishes());
    }

    public WishResponse changeStatus(StatusWishRequest request) {
        if (request.getTarget() == null || request.getTarget().isBlank()) {
            addHistory(
                    "CHANGE_STATUS",
                    "missing target",
                    "REJECTED",
                    "Thiếu target"
            );
            throw new BadWishRequestException("Vui lòng nhập target");
        }

        if (request.getStatus() == null || request.getStatus().isBlank()) {
            addHistory(
                    "CHANGE_STATUS",
                    "missing status",
                    "REJECTED",
                    "Thiếu status"
            );
            throw new BadWishRequestException("Vui lòng nhập status");
        }

        String content = request.getTarget() + " -> " + request.getStatus();

        checkForbiddenContent(content, "CHANGE_STATUS");

        checkRemainingWishes("CHANGE_STATUS", content);

        usedWishes++;

        String message = "Thần đèn đã đổi trạng thái của "
                + request.getTarget()
                + " thành "
                + request.getStatus();

        addHistory(
                "CHANGE_STATUS",
                content,
                "SUCCESS",
                message
        );

        return new WishResponse(message, getRemainingWishes());
    }

    public WishResponse luckyMessage() {
        String content = "request lucky message";

        checkRemainingWishes("LUCKY_MESSAGE", content);

        usedWishes++;

        String message = "Lời khuyên của thần đèn: Muốn code tốt, hãy test bằng Postman trước khi ngủ.";

        addHistory(
                "LUCKY_MESSAGE",
                content,
                "SUCCESS",
                message
        );

        return new WishResponse(message, getRemainingWishes());
    }

    public List<WishHistory> getHistory() {
        return history;
    }

    private void checkRemainingWishes(String wishType, String content) {
        if (usedWishes >= MAX_WISHES) {
            addHistory(
                    wishType,
                    content,
                    "REJECTED",
                    "Thần đèn đã hết lượt ước!"
            );
            throw new ForbiddenWishException("Thần đèn đã hết lượt ước!");
        }
    }

    private void checkForbiddenContent(String content, String wishType) {
        String lowerContent = content.toLowerCase();

        if (
                lowerContent.contains("thêm điều ước")
                        || lowerContent.contains("them dieu uoc")
                        || lowerContent.contains("giàu")
                        || lowerContent.contains("giau")
        ) {
            addHistory(
                    wishType,
                    content,
                    "REJECTED",
                    "Điều ước bị cấm"
            );
            throw new ForbiddenWishException(
                    "Điều ước này bị cấm. Thần đèn không thể làm bạn giàu ngay hoặc cho thêm điều ước."
            );
        }
    }

    private int getRemainingWishes() {
        return MAX_WISHES - usedWishes;
    }

    private void addHistory(
            String wishType,
            String content,
            String status,
            String result
    ) {
        history.add(
                new WishHistory(
                        wishType,
                        content,
                        result,
                        status,
                        LocalDateTime.now()
                )
        );
    }
}