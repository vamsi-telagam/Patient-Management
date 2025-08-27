package com.pt.mgmt.analyticalservice.kafka;

import com.google.protobuf.InvalidProtocolBufferException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import patient.events.PatientEvent;

@Service
public class KafkaConsumer {

    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = "patient_event",groupId = "analytics-service")
    public void consumeEvent(byte[]event) {
        try {
            PatientEvent patientEvent = PatientEvent.parseFrom(event);
            log.info("Received event from patient_event {}",patientEvent);
            //logic to perform related to analytics
        } catch (InvalidProtocolBufferException e) {
            log.error("Error while parsing event :{}", e.getMessage());
        }
    }
}
