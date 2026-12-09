package app.bys.bys_api.repository;

import app.bys.bys_api.model.dto.MobilePaymentDto;
import app.bys.bys_api.model.dto.TransferPaymentDto;
import app.bys.bys_api.model.entity.Payment;
import app.bys.bys_api.model.enums.BankName;
import app.bys.bys_api.model.enums.PaymentStatus;
import app.bys.bys_api.model.enums.PaymentType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long>, JpaSpecificationExecutor<Payment> {

    List<Payment> findByPaymentTypeAndPaymentStatusAndPaymentDateAfter(
            PaymentType paymentType, PaymentStatus paymentStatus, LocalDateTime cutoff);

    boolean existsByBancamigaRefpk(String bancamigaRefpk);

    @Query("SELECT COUNT(p) FROM Payment p  WHERE p.paymentStatus = 'ACCEPTED'")
    long countCompletedTransactions();

    @Query("SELECT COUNT(p) FROM Payment p  WHERE p.paymentStatus = 'PENDING'")
    long countPendingTransactions();

    @Query("""
                SELECT new app.bys.bys_api.model.dto.TransferPaymentDto(
                    p.id, p.bank, p.screenshot, fu.id, fu.name, fu.phoneNumber,
                    o.serviceRequest.specialization.specializationType, p.idNumber, p.referenceNumber,
                    p.accountHolderName, p.paymentDate, p.offer.id,
                    p.amountInBolivars, o.price, p.paymentType, p.paymentStatus
                )
                FROM Payment p
                JOIN p.finalUser fu
                JOIN p.offer o
                JOIN p.serviceProvider sp
                WHERE p.paymentType = 'TRANSFER'
                AND (:bank IS NULL OR p.bank = :bank)
                AND (:paymentStatus IS NULL OR p.paymentStatus = :paymentStatus)
                AND (:userIdList IS NULL OR fu.id IN (:userIdList))
                AND (:providerIdList IS NULL OR sp.id IN (:providerIdList))
            """)
    Page<TransferPaymentDto> findTransferPayments(
            @Param("bank") BankName bank,
            @Param("userIdList") List<Long> userIdList,
            @Param("providerIdList") List<Long> providerIdList,
            @Param("paymentStatus") PaymentStatus paymentStatus,
            Pageable pageable);

    @Query("""
                SELECT new app.bys.bys_api.model.dto.MobilePaymentDto(
                    p.id, p.bank, p.screenshot, fu.id, fu.name,
                    o.serviceRequest.specialization.specializationType, p.idNumber, p.referenceNumber,
                    p.paymentDate, p.phoneCode, p.phoneNumber, p.offer.id,
                    p.amountInBolivars, o.price, p.paymentType, p.paymentStatus,
                    p.bancamigaVerifiedAt, p.bancamigaMatchSource
                )
                FROM Payment p
                JOIN p.finalUser fu
                JOIN p.offer o
                JOIN p.serviceProvider sp
                WHERE p.paymentType = 'MOBILE'
                AND (:bank IS NULL OR p.bank = :bank)
                AND (:paymentStatus IS NULL OR p.paymentStatus = :paymentStatus)
                AND (:userIdList IS NULL OR fu.id IN (:userIdList))
                AND (:providerIdList IS NULL OR sp.id IN (:providerIdList))
            """)
    Page<MobilePaymentDto> findMobilePayments(@Param("bank") BankName bank,
                                              @Param("userIdList") List<Long> userIdList,
                                              @Param("providerIdList") List<Long> providerIdList,
                                              @Param("paymentStatus") PaymentStatus paymentStatus,
                                              Pageable pageable);

    // Pagos en linea por C2P: misma forma que los pagos moviles (banco, telefono, cedula, referencia)
    @Query("""
                SELECT new app.bys.bys_api.model.dto.MobilePaymentDto(
                    p.id, p.bank, p.screenshot, fu.id, fu.name,
                    o.serviceRequest.specialization.specializationType, p.idNumber, p.referenceNumber,
                    p.paymentDate, p.phoneCode, p.phoneNumber, p.offer.id,
                    p.amountInBolivars, o.price, p.paymentType, p.paymentStatus,
                    p.bancamigaVerifiedAt, p.bancamigaMatchSource
                )
                FROM Payment p
                JOIN p.finalUser fu
                JOIN p.offer o
                JOIN p.serviceProvider sp
                WHERE p.paymentType = 'C2P'
                AND (:bank IS NULL OR p.bank = :bank)
                AND (:paymentStatus IS NULL OR p.paymentStatus = :paymentStatus)
                AND (:userIdList IS NULL OR fu.id IN (:userIdList))
                AND (:providerIdList IS NULL OR sp.id IN (:providerIdList))
            """)
    Page<MobilePaymentDto> findC2pPayments(@Param("bank") BankName bank,
                                           @Param("userIdList") List<Long> userIdList,
                                           @Param("providerIdList") List<Long> providerIdList,
                                           @Param("paymentStatus") PaymentStatus paymentStatus,
                                           Pageable pageable);
}
