package com.lychee.controller.chat;

import com.lychee.result.Result;
import com.lychee.result.ResultResponse;
import com.lychee.service.business.chat.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PreAuthorize("hasAnyAuthority('chat:sessions:own')")
    @GetMapping("/sessions")
    public ResponseEntity<Result> getMyChatSessions(){
        return ResultResponse.success(chatService.getUserSessions());
    }

    @PreAuthorize("hasAnyAuthority('chat:session-message:own')")
    @GetMapping("/session/{sessionId}")
    public ResponseEntity<Result> getChatSession(
            @PathVariable Long sessionId
    ) {
        return ResultResponse.success(chatService.getMessagesForSession(sessionId));
    }

    @PreAuthorize("hasAnyAuthority('chat:session-init:own')")
    @PostMapping("/init/{targetUserId}")
    public ResponseEntity<Result> initSession(
            @PathVariable Long targetUserId
    ) {
        chatService.initSession(targetUserId);
        return ResultResponse.success(null);
    }

    @PreAuthorize("hasAnyAuthority('chat:session-delete:own')")
    @DeleteMapping("/session/{sessionId}")
    public ResponseEntity<Result> deleteSession(
            @PathVariable Long sessionId
    ) {

        chatService.deleteSession(sessionId);
        return ResultResponse.success(null);
    }
}
