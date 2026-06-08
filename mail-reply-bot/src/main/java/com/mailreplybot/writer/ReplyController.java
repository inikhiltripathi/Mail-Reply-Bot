package com.mailreplybot.writer;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/reply")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class ReplyController {

    private final ReplyService replyService;

    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequest emailRequest) {
        String response = replyService.generateEmailReply(emailRequest);
        return ResponseEntity.ok(response);
    }

}
