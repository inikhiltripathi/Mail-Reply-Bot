package com.mailreplybot.writer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class EmailRequest {

    private String emailContent;
    private String tone;

}
