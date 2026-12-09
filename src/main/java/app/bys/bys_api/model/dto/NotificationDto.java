package app.bys.bys_api.model.dto;

import app.bys.bys_api.model.enums.NotificationType;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NotificationDto {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("message")
    private String message;

    @JsonProperty("read")
    private boolean read;

    @JsonProperty("timestamp")
    private LocalDateTime timestamp;

    @JsonProperty("service_provider_id")
    private Long serviceProviderId;

    @JsonProperty("service_request_id")
    private Long serviceRequestId;

    // Descripcion de la solicitud, para que la app no tenga que pedir cada solicitud por separado.
    @JsonProperty("service_request_description")
    private String serviceRequestDescription;

    @JsonProperty("offer_id")
    private Long offerId;

    @JsonProperty("final_user_id")
    private Long finalUserId;

    @JsonProperty("payment_id")
    private Long paymentId;

    @JsonProperty("notification_type")
    private NotificationType notificationType;

}
