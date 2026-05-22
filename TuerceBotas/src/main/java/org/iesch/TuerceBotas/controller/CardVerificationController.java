package org.iesch.TuerceBotas.controller;

import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.CardState;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador para verificación pública de carnets
 * Endpoint: GET /verify/carnet?numero=XXX&nombre=YYY&estado=ZZZ&uuid=WWW
 * Retorna: HTML con los datos del carnet
 * No requiere autenticación
 */
@RestController
@RequestMapping("/verify")
@RequiredArgsConstructor
public class CardVerificationController {

    /**
     * Verificar carnet desde código QR
     * URL: http://192.168.1.111:8080/verify/carnet?numero=12345&nombre=Juan&estado=ACTIVE&uuid=xxx
     * 
     * @param numero Número del carnet
     * @param nombre Nombre del propietario
     * @param estado Estado del carnet (ACTIVE, LOST, STOLEN, etc)
     * @param uuid UUID único del carnet
     * @return Página HTML con los datos verificados
     */
    @GetMapping(value = "/carnet", produces = MediaType.TEXT_HTML_VALUE + ";charset=UTF-8")
    public ResponseEntity<String> verifyCard(
            @RequestParam(required = true) String numero,
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) String uuid) {

        // Validar entrada
        if (numero == null || numero.trim().isEmpty()) {
            return ResponseEntity.status(400).body(getErrorPage("Número de carnet no proporcionado"));
        }

        // Escapar parámetros para evitar XSS
        String numeroEscapado = escapeHtml(numero);
        String nombreEscapado = escapeHtml(nombre != null ? nombre : "");
        String estadoEscapado = escapeHtml(estado != null ? estado : "");

        // Generar página HTML
        String html = generateCarnetHtml(numeroEscapado, nombreEscapado, estadoEscapado);

        return ResponseEntity
                .ok()
                .header("Content-Type", "text/html; charset=UTF-8")
                .body(html);
    }

    /**
     * Health check para verificar que el endpoint existe
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("{\"status\":\"ok\",\"service\":\"card-verification\"}");
    }

    /**
     * Generar HTML de la página de verificación
     */
    private String generateCarnetHtml(String numero, String nombre, String estado) {
        EstadoInfo estadoInfo = mapearEstado(estado);

        return String.format("""
                <!DOCTYPE html>
                <html lang="es">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Verificación de Carnet - Tuercebotas FC</title>
                    <style>
                        * {
                            margin: 0;
                            padding: 0;
                            box-sizing: border-box;
                        }

                        html, body {
                            height: 100%%;
                            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'Roboto', 'Oxygen', 'Ubuntu', 'Cantarell', sans-serif;
                        }

                        body {
                            background: linear-gradient(135deg, #1E5C1E 0%%, #2D7D2D 100%%);
                            display: flex;
                            align-items: center;
                            justify-content: center;
                            padding: 20px;
                            min-height: 100vh;
                        }

                        .container {
                            background: white;
                            border-radius: 24px;
                            box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
                            max-width: 450px;
                            width: 100%%;
                            overflow: hidden;
                            animation: slideUp 0.5s ease-out;
                        }

                        @keyframes slideUp {
                            from {
                                opacity: 0;
                                transform: translateY(30px);
                            }
                            to {
                                opacity: 1;
                                transform: translateY(0);
                            }
                        }

                        .header {
                            background: linear-gradient(135deg, #1E5C1E 0%%, #2D7D2D 100%%);
                            padding: 30px 20px;
                            text-align: center;
                        }

                        .header h1 {
                            color: white;
                            font-size: 24px;
                            margin-bottom: 8px;
                            font-weight: 600;
                        }

                        .header p {
                            color: rgba(255, 255, 255, 0.8);
                            font-size: 14px;
                        }

                        .status-section {
                            padding: 40px 20px;
                            text-align: center;
                            border-bottom: 1px solid #f0f0f0;
                        }

                        .status-icon {
                            width: 80px;
                            height: 80px;
                            margin: 0 auto 20px;
                            border-radius: 50%%;
                            display: flex;
                            align-items: center;
                            justify-content: center;
                            font-size: 40px;
                            background: %s;
                        }

                        .status-text {
                            font-size: 32px;
                            font-weight: bold;
                            color: %s;
                            margin-bottom: 8px;
                        }

                        .status-subtext {
                            color: #888;
                            font-size: 13px;
                            margin-top: 4px;
                        }

                        .details-section {
                            padding: 30px 20px;
                        }

                        .detail-item {
                            margin-bottom: 24px;
                            padding-bottom: 24px;
                            border-bottom: 1px solid #f0f0f0;
                            border-left: 4px solid %s;
                            padding-left: 16px;
                        }

                        .detail-item:last-child {
                            margin-bottom: 0;
                            padding-bottom: 0;
                            border-bottom: none;
                        }

                        .detail-label {
                            color: #999;
                            font-size: 12px;
                            text-transform: uppercase;
                            letter-spacing: 0.5px;
                            margin-bottom: 8px;
                            font-weight: 500;
                        }

                        .detail-value {
                            color: #222;
                            font-size: 18px;
                            font-weight: 600;
                            word-break: break-word;
                        }

                        .footer {
                            padding: 20px;
                            background: #f9f9f9;
                            text-align: center;
                            border-top: 1px solid #f0f0f0;
                        }

                        .footer p {
                            color: #999;
                            font-size: 12px;
                        }

                        .footer small {
                            display: block;
                            margin-top: 8px;
                            color: #bbb;
                        }

                        .info-box {
                            background: #f0f4ff;
                            border-left: 4px solid #3b82f6;
                            padding: 16px;
                            border-radius: 8px;
                            margin-top: 20px;
                            font-size: 13px;
                            color: #1e40af;
                            line-height: 1.6;
                        }

                        .info-box.warning {
                            background: #fef2f2;
                            border-left-color: #ef4444;
                            color: #7f1d1d;
                        }

                        .info-box.alert {
                            background: #fffbeb;
                            border-left-color: #f59e0b;
                            color: #78350f;
                        }

                        @media (max-width: 480px) {
                            .container {
                                border-radius: 16px;
                            }

                            .status-text {
                                font-size: 28px;
                            }

                            .detail-value {
                                font-size: 16px;
                            }

                            .header h1 {
                                font-size: 20px;
                            }
                        }
                    </style>
                </head>
                <body>
                    <div class="container">
                        <!-- Header -->
                        <div class="header">
                            <h1>🛡️ Tuercebotas FC</h1>
                            <p>Verificación de Carnet</p>
                        </div>

                        <!-- Status Section -->
                        <div class="status-section">
                            <div class="status-icon">%s</div>
                            <div class="status-text">%s</div>
                            <div class="status-subtext">Carnet %s</div>
                        </div>

                        <!-- Details Section -->
                        <div class="details-section">
                            <div class="detail-item">
                                <div class="detail-label">Número de Carnet</div>
                                <div class="detail-value">%s</div>
                            </div>

                            %s

                            <div class="detail-item">
                                <div class="detail-label">Estado</div>
                                <div class="detail-value" style="color: %s;">%s</div>
                            </div>

                            %s
                        </div>

                        <!-- Footer -->
                        <div class="footer">
                            <p>✓ Verificación completada a las %s</p>
                            <small>Tuercebotas FC © 2024</small>
                        </div>
                    </div>
                </body>
                </html>
                """,
                estadoInfo.bgLight,
                estadoInfo.color,
                estadoInfo.color,
                estadoInfo.icono,
                estadoInfo.texto,
                estado.equals("ACTIVE") ? "verificado exitosamente" : "en estado especial",
                numero,
                getNombreHtml(nombre),
                estadoInfo.color,
                estadoInfo.texto,
                getWarningHtml(estado),
                java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))
        );
    }

    /**
     * Generar HTML para el nombre si está disponible
     */
    private String getNombreHtml(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return "";
        }
        return String.format("""
                <div class="detail-item">
                    <div class="detail-label">Propietario</div>
                    <div class="detail-value">%s</div>
                </div>
                """, nombre);
    }

    /**
     * Generar HTML para warnings según el estado
     */
    private String getWarningHtml(String estado) {
        if ("STOLEN".equals(estado)) {
            return """
                    <div class="info-box warning">
                        ⚠️ <strong>Atención:</strong> Este carnet ha sido reportado como robado. 
                        Por favor, reporta este incidente a Tuercebotas FC.
                    </div>
                    """;
        }
        if ("LOST".equals(estado)) {
            return """
                    <div class="info-box alert">
                        ℹ️ <strong>Información:</strong> Este carnet ha sido reportado como perdido. 
                        Contacta con la administración del club.
                    </div>
                    """;
        }
        return "";
    }

    /**
     * Página de error
     */
    private String getErrorPage(String mensaje) {
        return String.format("""
                <!DOCTYPE html>
                <html lang="es">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Error - Tuercebotas FC</title>
                    <style>
                        * { margin: 0; padding: 0; box-sizing: border-box; }
                        html, body { height: 100%%; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'Roboto'; }
                        body {
                            background: linear-gradient(135deg, #1E5C1E 0%%, #2D7D2D 100%%);
                            display: flex;
                            align-items: center;
                            justify-content: center;
                            padding: 20px;
                            min-height: 100vh;
                        }
                        .container {
                            background: white;
                            border-radius: 24px;
                            box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
                            max-width: 450px;
                            padding: 40px 20px;
                            text-align: center;
                        }
                        .error-icon {
                            font-size: 64px;
                            margin-bottom: 20px;
                        }
                        h1 {
                            color: #ef4444;
                            font-size: 24px;
                            margin-bottom: 12px;
                        }
                        p {
                            color: #666;
                            font-size: 15px;
                            line-height: 1.6;
                        }
                    </style>
                </head>
                <body>
                    <div class="container">
                        <div class="error-icon">❌</div>
                        <h1>Error de Verificación</h1>
                        <p>%s</p>
                    </div>
                </body>
                </html>
                """, mensaje);
    }

    /**
     * Mapear estado a información de visualización
     */
    private EstadoInfo mapearEstado(String estado) {
        if (estado == null || estado.isEmpty()) {
            return new EstadoInfo("Desconocido", "#6b7280", "?", "#6b728015");
        }

        return switch (estado.toUpperCase()) {
            case "ACTIVE" -> new EstadoInfo("Activo", "#22c55e", "✓", "#22c55e15");
            case "INACTIVE" -> new EstadoInfo("Inactivo", "#6b7280", "○", "#6b728015");
            case "SUSPENDED" -> new EstadoInfo("Suspendido", "#f59e0b", "⊘", "#f59e0b15");
            case "EXPIRED" -> new EstadoInfo("Expirado", "#ef4444", "⏳", "#ef444415");
            case "LOST" -> new EstadoInfo("Perdido", "#f59e0b", "❓", "#f59e0b15");
            case "STOLEN" -> new EstadoInfo("Robado", "#ef4444", "⚠️", "#ef444415");
            case "REMAKING" -> new EstadoInfo("Renovando", "#3b82f6", "⟳", "#3b82f515");
            default -> new EstadoInfo("Desconocido", "#6b7280", "?", "#6b728015");
        };
    }

    /**
     * Escapar HTML para prevenir XSS
     */
    private String escapeHtml(String text) {
        if (text == null) return "";
        return text
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#039;");
    }

    /**
     * Clase interna para almacenar información del estado
     */
    private static class EstadoInfo {
        String texto;
        String color;
        String icono;
        String bgLight;

        EstadoInfo(String texto, String color, String icono, String bgLight) {
            this.texto = texto;
            this.color = color;
            this.icono = icono;
            this.bgLight = bgLight;
        }
    }
}
