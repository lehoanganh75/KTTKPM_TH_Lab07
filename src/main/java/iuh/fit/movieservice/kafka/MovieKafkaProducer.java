package iuh.fit.movieservice.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class MovieKafkaProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public static final String MOVIE_EVENTS_TOPIC = "movie-events";
    public static final String MOVIE_AUDIT_LOG_TOPIC = "movie-audit-log";

    /**
     * Send message to movie-events topic
     */
    public void sendMovieEvent(String movieId, String event) {
        try {
            Message<String> message = MessageBuilder
                    .withPayload(event)
                    .setHeader(KafkaHeaders.TOPIC, MOVIE_EVENTS_TOPIC)
                    .setHeader(KafkaHeaders.MESSAGE_KEY, movieId)
                    .build();

            kafkaTemplate.send(message);
            log.info("Movie event sent successfully - MovieId: {}, Event: {}", movieId, event);
        } catch (Exception e) {
            log.error("Error sending movie event - MovieId: {}, Event: {}", movieId, event, e);
        }
    }

    /**
     * Send message to movie-audit-log topic
     */
    public void sendAuditLog(String auditMessage) {
        try {
            Message<String> message = MessageBuilder
                    .withPayload(auditMessage)
                    .setHeader(KafkaHeaders.TOPIC, MOVIE_AUDIT_LOG_TOPIC)
                    .build();

            kafkaTemplate.send(message);
            log.info("Audit log sent successfully: {}", auditMessage);
        } catch (Exception e) {
            log.error("Error sending audit log: {}", auditMessage, e);
        }
    }

    /**
     * Send generic message to specified topic
     */
    public void sendMessage(String topic, String key, String message) {
        try {
            kafkaTemplate.send(topic, key, message);
            log.info("Message sent to topic: {}, Key: {}, Message: {}", topic, key, message);
        } catch (Exception e) {
            log.error("Error sending message to topic: {}", topic, e);
        }
    }
}
