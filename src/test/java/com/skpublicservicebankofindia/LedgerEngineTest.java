package com.skpublicservicebankofindia;

import com.skpublicservicebankofindia.ledger.LedgerEngine;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class LedgerEngineTest {

    @Test
    public void testInvalidAmountThrowsException() {
        LedgerEngine engine = new LedgerEngine();
        assertThrows(IllegalArgumentException.class, () -> {
            engine.executeTransfer("1000000001", "1000000002", BigDecimal.ZERO, "INTERNAL", "WEB", "IDEM-1");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            engine.executeTransfer("1000000001", "1000000002", new BigDecimal("-50.00"), "INTERNAL", "WEB", "IDEM-2");
        });
    }
}
