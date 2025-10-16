// src/main/java/xyz/foxdevtime/spider/devkit/GenerateKeysCommand.java

package xyz.foxdevtime.spider.devkit;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;

public class GenerateKeysCommand {
    public static void execute() {
        System.out.println("--- Генерация Ключей ---");

        try {
            KeyPairGenerator keyGen = KeyPairGenerator.getInstance("EC");
            keyGen.initialize(256); // bit
            KeyPair pair = keyGen.generateKeyPair();
            PrivateKey privateKey = pair.getPrivate();
            PublicKey publicKey = pair.getPublic();
            String privateKeyBase64 = Base64.getEncoder().encodeToString(privateKey.getEncoded());
            String publicKeyBase64 = Base64.getEncoder().encodeToString(publicKey.getEncoded());

            Files.write(Paths.get("private.key"), privateKeyBase64.getBytes());
            Files.write(Paths.get("public.key"), publicKeyBase64.getBytes());

            System.out.println("=) Ключи сгенерированы и сохранены в текущей папке!");
            System.out.println("\n[ВАЖНО]:");
            System.out.println("  -> Файл 'private.key' - ВАШ СЕКРЕТНЫЙ КЛЮЧ. Храните его надежно и никому не показывайте");
            System.out.println("  -> Содержимое файла 'public.key' нужно скопировать и вставить в 'spider.yml' вашего плагина");
        } catch (Exception e) {
            System.out.println("=( Произошла ошибка при генерации ключей:");
            e.printStackTrace();
        }
    }
}
