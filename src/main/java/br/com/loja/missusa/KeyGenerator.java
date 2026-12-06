package br.com.loja.missusa;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;


public class KeyGenerator {
    public static void main(String[]  args) throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        KeyPair pair = generator.generateKeyPair();

        Path pasta = Path.of("src", "main", "resources");
        Files.createDirectories(pasta);

        Files.writeString(pasta.resolve("app.key"),
                montarPem("PRIVATE KEY", pair.getPrivate().getEncoded()), StandardCharsets.UTF_8);
        Files.writeString(pasta.resolve("app.pub"),
                montarPem("PUBLIC KEY", pair.getPublic().getEncoded()), StandardCharsets.UTF_8);

        System.out.println("Chaves geradas em:" + pasta.toAbsolutePath());
    }

    private static String montarPem(String tipo, byte[] codificado) {
        String base64 = Base64.getMimeEncoder(64, "\n".getBytes(StandardCharsets.UTF_8))
                .encodeToString(codificado);
        return "-----BEGIN " + tipo + "-----\n" + base64 + "\n-----END " + tipo + "-----\n";
    }

}