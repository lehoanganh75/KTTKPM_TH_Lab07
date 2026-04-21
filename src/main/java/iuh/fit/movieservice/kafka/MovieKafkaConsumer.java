package iuh.fit.movieservice.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MovieKafkaConsumer {

    /**
     * Listen to movie-events topic
     */
    @KafkaListener(topics = MovieKafkaProducer.MOVIE_EVENTS_TOPIC,
                   groupId = "${spring.kafka.consumer.group-id}",
                   containerFactory = "kafkaListenerContainerFactory")
    public void handleMovieEvent(
            @Payload String message,
            @Header(KafkaHeaders.RECEIVED_KEY) String key,
            @Header(KafkaHeaders.RECEIVED_PARTITION_ID) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {
        log.info("Received Movie Event - Key: {}, Message: {}, Partition: {}, Offset: {}",
                key, message, partition, offset);
        // Process the movie event
        processMovieEvent(key, message);
    }

    /**
     * Listen to movie-audit-log topic
     */
    @KafkaListener(topics = MovieKafkaProducer.MOVIE_AUDIT_LOG_TOPIC,
                   groupId = "${spring.kafka.consumer.group-id}",
                   containerFactory = "kafkaListenerContainerFactory")
    public void handleAuditLog(
            @Payload String message,
            @Header(KafkaHeaders.RECEIVED_PARTITION_ID) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {
        log.info("Received Audit Log - Message: {}, Partition: {}, Offset: {}",
                message, partition, offset);
        // Process the audit log
        processAuditLog(message);
    }

    /**
     * Process movie event logic
     */
    private void processMovieEvent(String movieId, String event) {
        try {
            log.debug("Processing movie event for MovieId: {}", movieId);
            // Add your business logic here
            // For example: update cache, trigger notifications, etc.
        } catch (Exception e) {
            log.error("Error processing movie event for MovieId: {}", movieId, e);
        }
    }

    /**
     * Process audit log logic
     */
    private void processAuditLog(String auditMessage) {
        try {
            log.debug("Processing audit log: {}", auditMessage);
            // Add your business logic here
            // For example: save to database, send notifications, etc.
        } catch (Exception e) {
            log.error("Error processing audit log", e);
        }
    }
}
