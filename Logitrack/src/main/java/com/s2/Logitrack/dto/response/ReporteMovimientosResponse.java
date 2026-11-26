package com.s2.Logitrack.dto.response;

import java.util.Map;

public record ReporteMovimientosResponse (
    long totalMovimientos,
    Map<String, Long> movimientosPorTipo
){}
