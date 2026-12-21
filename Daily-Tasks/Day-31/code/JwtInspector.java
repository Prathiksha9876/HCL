import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * Demonstrates JWT segment inspection with synthetic, non-authentic sample data.
 * Decoding does NOT verify a signature and does NOT authenticate a token.
 */
public class JwtInspector {
    public static void main(String[] args) {
        String headerJson = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}";
        String payloadJson = "{\"sub\":\"student-demo\",\"role\":\"STUDENT\",\"iat\":1735689600,\"exp\":1735690500}";
        Base64.Encoder encoder = Base64.getUrlEncoder().withoutPadding();

        String header = encoder.encodeToString(headerJson.getBytes(StandardCharsets.UTF_8));
        String payload = encoder.encodeToString(payloadJson.getBytes(StandardCharsets.UTF_8));
        String signaturePlaceholder = "SYNTHETIC_SIGNATURE_NOT_VALID";
        String sampleToken = header + "." + payload + "." + signaturePlaceholder;

        String[] parts = sampleToken.split("\\.", -1);
        System.out.println("JWT segment count: " + parts.length);
        System.out.println("Header JSON: " + decode(parts[0]));
        System.out.println("Payload JSON: " + decode(parts[1]));
        System.out.println("Signature segment: " + parts[2]);
        System.out.println("Note: signature is a placeholder; this sample is not a valid signed token.");
    }

    private static String decode(String segment) {
        return new String(Base64.getUrlDecoder().decode(segment), StandardCharsets.UTF_8);
    }
}
