package com.lld.file_system;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class FileSystemApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(FileSystemApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Initializing File System...");
		FileSystem fileSystem = new FileSystem();
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println("\n--- File System Menu ---");
			System.out.println("1. Create Path (create <path>)");
			System.out.println("2. Delete Path (delete <path>)");
			System.out.println("3. Set File Content (set <path> <content>)");
			System.out.println("4. Get File Content (get <path>)");
			System.out.println("5. Display File System (display)");
			System.out.println("6. Exit (exit)");
			System.out.print("Enter command: ");

			String line = scanner.nextLine();
			String[] parts = line.split(" ", 3);
			String command = parts[0];

			switch (command) {
				case "create":
					if (parts.length > 1) {
						boolean created = fileSystem.createPath(parts[1]);
						System.out.println("Path creation status: " + created);
					} else {
						System.out.println("Invalid command. Usage: create <path>");
					}
					break;
				case "delete":
					if (parts.length > 1) {
						boolean deleted = fileSystem.deletePath(parts[1]);
						System.out.println("Path deletion status: " + deleted);
					} else {
						System.out.println("Invalid command. Usage: delete <path>");
					}
					break;
				case "set":
					if (parts.length > 2) {
						boolean success = fileSystem.setFileContent(parts[1], parts[2]);
						System.out.println("Set content status: " + success);
					} else {
						System.out.println("Invalid command. Usage: set <path> <content>");
					}
					break;
				case "get":
					if (parts.length > 1) {
						String content = fileSystem.getFileContent(parts[1]);
						System.out.println("Content: " + (content.isEmpty() ? "File not found or content is empty." : content));
					} else {
						System.out.println("Invalid command. Usage: get <path>");
					}
					break;
				case "display":
					fileSystem.display();
					break;
				case "exit":
					System.out.println("Exiting File System.");
					scanner.close();
					return;
				default:
					System.out.println("Unknown command.");
					break;
			}
		}
	}
}
