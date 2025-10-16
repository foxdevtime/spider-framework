// src/main/java/xyz/foxdevtime/spider/devkit/SignCommand.java

package xyz.foxdevtime.spider.devkit;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.Date;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class SignCommand {
    public static void execute() {
        System.out.println("--- Подпись Новой Лицензии ---");

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите ID клиента: ");
            String clientId = scanner.nextLine();
            System.out.print("Введите срок действия лицензии (в днях): ");
            int daysValid = scanner.nextInt();

            if (daysValid <= 0) {
                System.out.println("=( Срок действия должен быть положительным числом");
                return;
            }

            System.out.println("\n... Загрузка private.key из текущей папки...");

            byte[] keyBytes = Files.readAllBytes(Paths.get("private.key"));
            String privateKeyBase64 = new String(keyBytes);
            byte[] decodedKey = Base64.getDecoder().decode(privateKeyBase64);

            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(decodedKey);
            KeyFactory keyFactory = KeyFactory.getInstance("EC");
            PrivateKey privateKey = keyFactory.generatePrivate(keySpec);

            System.out.println("=) Приватный ключ успешно загружен");
            System.out.println("... Создание и подпись лицензии (JWT)...");

            long nowMillis = System.currentTimeMillis();
            Date now = new Date(nowMillis);
            long expMillis = nowMillis + TimeUnit.DAYS.toMillis(daysValid);
            Date exp = new Date(expMillis);

            String jwtToken = Jwts.builder()
                    .setSubject(clientId)
                    .setIssuedAt(now)     // time create
                    .setExpiration(exp)   // time expire
                    .signWith(privateKey, SignatureAlgorithm.ES256)
                    .compact();

            Files.write(Paths.get("license.key"), jwtToken.getBytes());
            System.out.println("\n=D УСПЕХ! Лицензия сгенерирована!");
            System.out.println("  -> Файл 'license.key' сохранен в текущем каталоге");
            System.out.println("  -> Передайте этот файл клиенту '" + clientId + "'!");
            System.out.println("  -> Лицензия действительна " + daysValid + " дней");
        } catch (Exception e) {
            System.out.println("\n=( Произошла критическая ошибка:");
            System.out.println("  -> Убедитесь, что файл 'private.key' находится в той же папке, откуда вы запускаете команду!");
            e.printStackTrace();
        }
    }
}
