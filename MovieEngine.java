import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MovieEngine {

	private static int askLength() {
		while(true) {
			String text  = IO.readln("Enter max movie length in minutes (81min to 187min): ").trim();
			try {
				int minutes = Integer.parseInt(text);
				if (minutes >= 81 && minutes <= 187) {
					return minutes;
				}
			} catch (NumberFormatException e) {

			}
			IO.println("Please Enter A Valid Number!");
		}
	}

	// Used for both genre and language since they're both Strings
	private static String askText(String prompt) {
		while(true) {
			String response = IO.readln(prompt).trim();
			if ( !response.isEmpty() ){
				return response;
			}
			IO.println("Please Enter A Valid Response!");
		}
	}

	// neededScore = how many of the 3 preferences a movie must match to be printed
	private static int matchingMovies (int length, String genre, String language, int neededScore) {
		int matched = 0;
		try {
			Scanner in = new Scanner(new File("movie.txt"));
			while(in.hasNextLine()) {
				String line = in.nextLine().trim();
				if (line.isEmpty()) {
					continue;
				}
				String[] attr = line.split(",");
				if (attr.length != 4) {
					continue;
				}

				String title =  attr[0].trim();
				int movieLength;
				try {
					movieLength = Integer.parseInt(attr[1].trim());
				} catch (NumberFormatException e) {
					continue; // skip lines with a bad length
				}
				String movieLang = attr[2].trim();
				String movieGenre = attr[3].trim();

				int score = 0;
				if (movieLength <= length) {
					score++;
				}
				if (movieLang.equalsIgnoreCase(language)) {
					score++;
				}
				if (movieGenre.equalsIgnoreCase(genre)) {
					score++;
				}

				if (score == neededScore) {
					if (matched == 0) {
						if (neededScore == 3) {
							IO.println("\nShowing movies that match all 3 preferences:\n ");
						} else {
							IO.println("\nSorry nothing matched all 3 of your preferences! Here are some that match 2/3 preferences\n ");
						}
					}
					IO.println(title + ":  " + (movieLength / 60) + "hrs " +
							(movieLength % 60) + "mins   |   " + movieLang + "   |   " + movieGenre + "\n");
					matched++;
				}
			}
			in.close();
		} catch (FileNotFoundException e) {
			IO.println("Could not find movie.txt");
			return -1;
		}
		return matched;
	}


	// Now finally we make the main method which will actually call all the functions we just made

	public static void main (String[] args) {
		IO.println("\nWelcome to the Random Movie Generator!\n");
		boolean playAgain = true;
		while (playAgain) {
			int length = askLength();
	
			String genre = askText("\nEnter your preferred genre from:\n"
			+ "Horror | Animation | Drama\n"
			+ "Thriller | Sci-Fi | Comedy\n"
			+ "Action | Romance | Fantasy\n"
			+ "\nYour choice: ");
			
			String language = askText("\nEnter your preferred language from:\n"
			+ "English | Korean | Japanese | French\n"
			+ "Spanish | Hindi | Italian | Telugu\n"
			+ "\nYour choice: ");
	
			int matched = matchingMovies(length, genre, language, 3);
	
			if (matched == 0) {
				matched = matchingMovies(length, genre, language, 2);
			}
			
			if (matched == 0) {
				IO.println("\nSorry we couldn't find any movies for you. Please try again!");
			} else if (matched == 1) {
				IO.println("Showing 1 movie.");
			} else if (matched > 1) {
				IO.println("Showing " + matched + " movies.");
			}
			
			String answer = IO.readln("\nSearch again? (y/n): ").trim();
			playAgain = answer.equalsIgnoreCase("y");
			IO.println("");
		}
		IO.println("Enjoy your movie!");
	}
}


