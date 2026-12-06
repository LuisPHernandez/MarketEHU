package web.util;

import java.util.List;

/**
 * Textos en español de los estados de una oferta.
 * Sale.status guarda un índice (0..3) dentro de esta lista.
 */
public final class SaleStatus {

    private static final List<String> LABELS = List.of("Nuevo", "Muy bueno", "Aceptable", "Lo ha dado todo");

    private SaleStatus() {
    }

    public static List<String> labels() {
        return LABELS;
    }

    public static String label(int status) {
        if (status < 0 || status >= LABELS.size()) {
            return "Desconocido";
        }
        return LABELS.get(status);
    }
}