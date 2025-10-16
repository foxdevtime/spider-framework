// src/main/java/xyz/foxdevtime/spider/Spider.java

package xyz.foxdevtime.spider;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Optional;

public class Spider {
    private final Path dataFolderPath;
    private PublicKey publicKey;

    /**
     * Инициализирует Spider
     * @param dataFolderPath : путь к папке плагина, где находится license.key и spider.yml
     */
    public Spider(Path dataFolderPath) {
        this.dataFolderPath = dataFolderPath;
    }

    /**
     * Проводит полную проверку лицензии
     * @return : статус лицензии
     */
    public LicenseStatus validate() {
        try {
            if (this.publicKey == null) {
                this.publicKey = loadPublicKey();
            }
            String token = new String(Files.readAllBytes(dataFolderPath.resolve("license.key")));
            Jwts.parserBuilder()
                    .setSigningKey(this.publicKey)
                    .build()
                    .parseClaimsJws(token);

            return LicenseStatus.VALID;
        } catch (IOException e) {
            return LicenseStatus.FILE_NOT_FOUND;
        } catch (ExpiredJwtException e) {
            return LicenseStatus.EXPIRED;
        } catch (SignatureException | MalformedJwtException e) {
            return LicenseStatus.INVALID_SIGNATURE;
        } catch (Exception e) {
            e.printStackTrace();
            return LicenseStatus.INVALID_SIGNATURE;
        }
    }

    /**
     * Подгружает ключ из конфига
     */
    private PublicKey loadPublicKey() throws Exception {
        Optional<String> keyLine = Files.lines(dataFolderPath.resolve("spider.yml"))
                .map(String::trim)
                .filter(line -> line.startsWith("public-key:"))
                .findFirst();

        if (!keyLine.isPresent()) {
            throw new IOException("Строка 'public-key:' не найдена в spider.yml");
        }

        String base64Key = keyLine.get()
                .replace("public-key:", "")
                .replace("\"", "")
                .trim();

        byte[] decodedKey = Base64.getDecoder().decode(base64Key);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decodedKey);
        KeyFactory keyFactory = KeyFactory.getInstance("EC");
        return keyFactory.generatePublic(keySpec);
    }
}