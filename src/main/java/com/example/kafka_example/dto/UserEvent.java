package com.example.kafka_example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.kafka.common.protocol.types.Field;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEvent {

    private String id;
    private String name;
    private String email;
}
