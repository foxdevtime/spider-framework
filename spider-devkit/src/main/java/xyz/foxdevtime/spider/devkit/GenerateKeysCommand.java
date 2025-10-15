// src/main/java/xyz/foxdevtime/spider/devkit/GenerateKeysCommand.java

package xyz.foxdevtime.spider.devkit;

public class GenerateKeysCommand {
    public static void execute() {
        // TODO: Реализовать генерацию ECDSA ключей
        // TODO: Сохранение in private.key, public.key
        System.out.println("--- Генерация Ключей ---");
        System.out.println("ВНИМАНИЕ: Логика генерации ещё не реализована!");
        System.out.println("\nЗдесь будет сгенерирована пара ключей:");
        System.out.println("  ? public.key: Поместите его в ресурсы вашего плагина (spider.yml)");
        System.out.println("  ? private.key: ХРАНИТЬ В НАДЁЖНОМ МЕСТЕ И НИКОМУ НЕ ПЕРЕДАВАТЬ! Он нужен для подписи лицензий");
    }
}
