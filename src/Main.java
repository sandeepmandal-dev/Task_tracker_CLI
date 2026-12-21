import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if(args.length == 0){
            System.out.println("Usage: task-cli <command> [arguments]");
            return;
        }

        String command = args[0];
        switch (command){
            case "add":
                if(args.length < 2){
                    System.out.println("Error: description required");
                    return;
                }
                System.out.println("Add: " + args[1]);
                break;
            case "update":
                System.out.println("Update not implemented yet");
                break;

            case "delete":
                System.out.println("Delete not implemented yet");
                break;

            case "mark-in-progress":;
            case "mark-done":;
            case "list":
                System.out.println(command + " not implemented yet");
                break;
            default:
                System.out.println("Unknown command: " + command);
        }

    }
}