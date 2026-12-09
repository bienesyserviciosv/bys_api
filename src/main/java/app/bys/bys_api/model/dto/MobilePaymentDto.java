package app.bys.bys_api.model.dto;

import app.bys.bys_api.error.ErrorMessage;
import app.bys.bys_api.model.enums.BankName;
import app.bys.bys_api.model.enums.PaymentStatus;
import app.bys.bys_api.model.enums.PaymentType;
import app.bys.bys_api.model.enums.PhoneCode;
import app.bys.bys_api.validation.OnCreate;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class MobilePaymentDto {

    @JsonProperty("id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @JsonProperty("bank")
    private BankName bank;

    @JsonProperty("screenshot")
    private String screenshot;

    @JsonProperty("user_id")
    private Long userId;

    @JsonProperty("user_name")
    private String userName;

    @JsonProperty("service_specialization")
    private String serviceSpecialization;

    @JsonProperty("id_number")
    @NotBlank(message = ErrorMessage.EM_EMPTY_FIELD, groups = OnCreate.class)
    private String idNumber;

    @JsonProperty("reference_number")
    @NotBlank(message = ErrorMessage.EM_EMPTY_FIELD, groups = OnCreate.class)
    private String referenceNumber;

    @JsonProperty ("payment_date")
    @NotNull(message = ErrorMessage.EM_EMPTY_FIELD, groups = OnCreate.class)
    private LocalDateTime paymentDate;

    @JsonProperty("phone_code")
    private PhoneCode phoneCode;

    @JsonProperty("phone_number")
    @NotBlank(message = ErrorMessage.EM_EMPTY_FIELD, groups = OnCreate.class)
    private String phoneNumber;

    @JsonProperty("offer_id")
    @NotNull(message = ErrorMessage.EM_EMPTY_FIELD, groups = OnCreate.class)
    private Long offerId;

    @JsonProperty("amount_in_bolivars")
    @NotNull(message = ErrorMessage.EM_EMPTY_FIELD, groups = OnCreate.class)
    private Double amountInBolivars;

    @JsonProperty("amount_in_usd")
    //@NotNull(message = ErrorMessage.EM_EMPTY_FIELD, groups = OnCreate.class)
    private Double amountInUsd;

    @JsonProperty ("payment_type")
    private PaymentType paymentType;

    @JsonProperty("payment_status")
    private PaymentStatus paymentStatus;

    // Verificacion automatica con Bancamiga (solo lectura: la app no puede enviarlos).
    @JsonProperty(value = "bancamiga_verified_at", access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime bancamigaVerifiedAt;

    @JsonProperty(value = "bancamiga_match_source", access = JsonProperty.Access.READ_ONLY)
    private String bancamigaMatchSource;
}
