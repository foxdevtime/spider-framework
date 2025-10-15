package xyz.foxdevtime.spider.devkit;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Использование: java -jar spider-devkit.jar [command]");
            System.out.println("Команды:");
            System.out.println("  generate-keys   - Сгенерировать пару ECDSA ключей");
            System.out.println("  sign            - Подписать лицензию");
            return;
        }

        String command = args[0];
        switch (command) {
            case "generate-keys":
                GenerateKeysCommand.execute();
                break;
            case "sign":
                SignCommand.execute();
                break;
            default:
                System.out.println("Неизвестная команда: " + command);
        }
    }
}