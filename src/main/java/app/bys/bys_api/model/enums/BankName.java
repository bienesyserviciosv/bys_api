package app.bys.bys_api.model.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

import java.util.Arrays;

@Getter
public enum BankName {
    BANK_100_PORCIENTO("100% Banco", "0156"),
    BANK_BANCAMIGA("Bancamiga", "0172"),
    BANK_BANCARIBE("BanCaribe", "0114"),
    BANK_ACTIVO("Banco Activo", "0171"),
    BANK_DIGITAL_TRABAJADORES("Banco Digital de los Trabajadores", "0175"),
    BANK_CARONI("Banco Caroní", "0128"),
    BANK_VENEZUELA("Banco de Venezuela", "0102"),
    BANK_TESORO("Banco del Tesoro", "0163"),
    BANK_EXTERIOR("Banco Exterior", "0115"),
    BANK_MERCANTIL("Banco Mercantil", "0105"),
    BANK_NACIONAL_CREDITO("Banco Nacional de Crédito (BNC)", "0191"),
    BANK_PLAZA("Banco Plaza", "0138"),
    BANK_SOFITASA("Banco Sofitasa", "0137"),
    BANK_VENEZOLANO_CREDITO("Banco Venezolano de Credito", "0104"),
    BANK_BANCRECER("Bancrecer", "0168"),
    BANK_BANESCO("Banesco", "0134"),
    BANK_BANFANB("BANFANB", "0177"),
    BANK_BANPLUS("Banplus", "0174"),
    BANK_BBVA_PROVINCIAL("BBVA Provincial", "0108"),
    BANK_BFC("BFC Banco Fondo Común", "0151"),
    BANK_DELSUR("DELSUR", "0157"),
    BANK_R4("R4", "0169"),
    BANK_BANGENTE("Bangente", "0146"),;

    @JsonValue
    private final String displayName;

    // Código bancario (SUDEBAN) que espera la API de Bancamiga en "Bank"/"BancoOrig".
    // Sin código, el pago móvil de ese banco no se puede verificar automáticamente.
    private final String bancamigaCode;

    BankName(String displayName, String bancamigaCode) {
        this.displayName = displayName;
        this.bancamigaCode = bancamigaCode;
    }

    public static BankName fromBancamigaCode(String code) {
        return Arrays.stream(BankName.values())
                .filter(b -> b.bancamigaCode != null && b.bancamigaCode.equalsIgnoreCase(code))
                .findFirst()
                .orElse(null);
    }

    public static BankName fromDisplayName(String input) {
        return Arrays.stream(BankName.values())
                .filter(b -> b.displayName.equalsIgnoreCase(input))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid bank name: " + input));
    }


}
