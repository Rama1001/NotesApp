package com.notes;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class NotesManager {

	private static final String FILE_NAME = "notes.txt";

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int choice;

		do {
			System.out.println("=== Notes App ===");
			System.out.println("1. Write Note");
			System.out.println("2. View Notes");
			System.out.println("3. Exit");
			System.out.print("Choose an option: ");
			choice = sc.nextInt();
			sc.nextLine(); // Consume newline

			switch (choice) {
			case 1:
				writeNote(sc);
				break;
			case 2:
				readNotes();
				break;
			case 3:
				System.out.println("Exiting Notes App...");
				break;
			default:
				System.out.println("Invalid option. Try again.");
			}

		} while (choice != 3);

		sc.close();
	}

	// Method to write a note
	public static void writeNote(Scanner sc) {
		System.out.println("Enter your note (single line): ");
		String note = sc.nextLine();

		try (FileWriter fw = new FileWriter(FILE_NAME, true); // append = true
				BufferedWriter bw = new BufferedWriter(fw)) {
			bw.write(note);
			bw.newLine();
			System.out.println("Note saved successfully.");
		} catch (IOException e) {
			System.out.println("Error writing note: " + e.getMessage());
		}
	}

	// Method to read all notes
	public static void readNotes() {
		System.out.println("=== Your Notes ===");

		try (FileReader fr = new FileReader(FILE_NAME); BufferedReader br = new BufferedReader(fr)) {

			String line;
			boolean isEmpty = true;
			while ((line = br.readLine()) != null) {
				System.out.println("- " + line);
				isEmpty = false;
			}

			if (isEmpty) {
				System.out.println("No notes found.");
			}

		} catch (FileNotFoundException e) {
			System.out.println("Notes file not found. No notes written yet.");
		} catch (IOException e) {
			System.out.println("Error reading notes: " + e.getMessage());
		}
	}
}
