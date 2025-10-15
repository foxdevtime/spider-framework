// src/main/java/xyz/foxdevtime/spider/Spider.java

package xyz.foxdevtime.spider;

import java.nio.file.Path;

public class Spider {
    private final Path dataFolderPath;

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
        // TODO: Реализовать логику чтения файлов и валидации JWT
        System.out.println("Путь к данным: " + dataFolderPath.toString());
        System.out.println("ВНИМАНИЕ: Логика валидации ещё не реализована!");
        return LicenseStatus.FILE_NOT_FOUND; // Заглушка
    }
}