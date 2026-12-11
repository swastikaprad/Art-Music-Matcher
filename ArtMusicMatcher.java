import java.util.Scanner;

enum Mood {
    CALM("Calm and relaxed"),
    ENERGETIC("Energetic and upbeat"),
    REFLECTIVE("Reflective and thoughtful");

    private final String label;

    Mood(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}

enum ArtMovement {
    RENAISSANCE("Renaissance", "c. 1400-1600",
            "A rebirth of classical ideas. Artists like Leonardo da Vinci and Raphael focused on balance, perspective and realism.",
            "Palestrina - Sicut cervus", "Tielman Susato - Danserye", "Josquin des Prez - Mille regretz"),

    BAROQUE("Baroque", "c. 1600-1750",
            "Dramatic, ornate and full of movement and strong light. Think Caravaggio and Rembrandt.",
            "J.S. Bach - Air on the G String", "Vivaldi - Summer (Presto), The Four Seasons", "Handel - Lascia ch'io pianga"),

    ROMANTICISM("Romanticism", "c. 1800-1850",
            "Emotion over logic, with awe at the power of nature. Think Turner, Delacroix and Caspar David Friedrich.",
            "Chopin - Nocturne in E-flat major, Op. 9 No. 2", "Liszt - Hungarian Rhapsody No. 2", "Tchaikovsky - Symphony No. 6 (Pathetique), final movement"),

    IMPRESSIONISM("Impressionism", "c. 1860s-1880s",
            "Capturing fleeting light and everyday moments with loose brushstrokes. Think Monet and Renoir.",
            "Debussy - Clair de Lune", "Ravel - Bolero", "Ravel - Pavane pour une infante defunte"),

    EXPRESSIONISM("Expressionism", "early 1900s",
            "Distorted shapes and bold colours that show inner emotion rather than reality. Think Edvard Munch and Egon Schiele.",
            "Schoenberg - Verklarte Nacht", "Stravinsky - The Rite of Spring", "Berg - Violin Concerto"),

    CUBISM("Cubism", "c. 1907-1920s",
            "Objects broken into geometric shapes and shown from several angles at once. Picasso and Braque led it.",
            "Satie - Gymnopedie No. 1", "Stravinsky - Petrushka", "Satie - Gnossienne No. 1"),

    SURREALISM("Surrealism", "1920s onwards",
            "Dreams and the unconscious mind, where logic does not apply. Think Dali and Magritte.",
            "Radiohead - Everything in Its Right Place", "The Beatles - I Am the Walrus", "Pink Floyd - Shine On You Crazy Diamond"),

    POP_ART("Pop Art", "1950s-1960s",
            "Everyday consumer culture and mass media turned into art. Think Andy Warhol and Roy Lichtenstein.",
            "The Velvet Underground - Sunday Morning", "Chuck Berry - Johnny B. Goode", "Simon & Garfunkel - The Sound of Silence");

    private final String displayName;
    private final String period;
    private final String description;
    private final String[] music; // order matches Mood: CALM, ENERGETIC, REFLECTIVE

    ArtMovement(String displayName, String period, String description,
                String calmPick, String energeticPick, String reflectivePick) {
        this.displayName = displayName;
        this.period = period;
        this.description = description;
        this.music = new String[] {calmPick, energeticPick, reflectivePick};
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getPeriod() {
        return period;
    }

    public String getDescription() {
        return description;
    }

    // The ordinal of the mood (0, 1 or 2) picks the matching song
    public String getMusicFor(Mood mood) {
        return music[mood.ordinal()];
    }
}

class Question {
    private final String text;
    private final String[] options;
    private final ArtMovement[] movements;

    public Question(String text, String[] options, ArtMovement[] movements) {
        this.text = text;
        this.options = options;
        this.movements = movements;
    }

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        return options;
    }

    public ArtMovement getMovement(int optionIndex) {
        return movements[optionIndex];
    }
}

public class ArtMusicMatcher {

    // Keeps asking until the user types a number between min and max
    private static int readChoice(Scanner sc, int min, int max) {
        while (true) {
            System.out.print("Your choice (" + min + "-" + max + "): ");
            try {
                int choice = Integer.parseInt(sc.nextLine().trim());
                if (choice >= min && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                // not a number, fall through to the message below
            }
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }

    // Builds the 8 questions. Each option points to one art movement.
    private static Question[] buildQuestions() {
        ArtMovement ren = ArtMovement.RENAISSANCE;
        ArtMovement bar = ArtMovement.BAROQUE;
        ArtMovement rom = ArtMovement.ROMANTICISM;
        ArtMovement imp = ArtMovement.IMPRESSIONISM;
        ArtMovement exp = ArtMovement.EXPRESSIONISM;
        ArtMovement cub = ArtMovement.CUBISM;
        ArtMovement sur = ArtMovement.SURREALISM;
        ArtMovement pop = ArtMovement.POP_ART;

        return new Question[] {
            new Question("Your ideal free Saturday is...",
                new String[] {
                    "Studying quietly in a library or gallery",
                    "A grand dinner with candles, music and drama",
                    "Walking alone through a stormy forest or cliffs",
                    "Sitting by a lake, watching the light change"},
                new ArtMovement[] {ren, bar, rom, imp}),

            new Question("Which sounds most like your mind?",
                new String[] {
                    "I feel everything loudly and deeply",
                    "I like to see a problem from many angles at once",
                    "It is full of strange dreams and odd connections",
                    "I love everyday things: brands, snacks, memes"},
                new ArtMovement[] {exp, cub, sur, pop}),

            new Question("Pick a room to live in:",
                new String[] {
                    "Symmetrical, balanced and harmonious",
                    "Rich, ornate, with dramatic lighting",
                    "Bold colours and jagged, unusual shapes",
                    "Bright, graphic and covered in posters"},
                new ArtMovement[] {ren, bar, exp, pop}),

            new Question("A friend would describe you as...",
                new String[] {
                    "Dreamy, passionate and in love with nature",
                    "Calm, someone who notices small beautiful moments",
                    "Analytical, someone who breaks things apart to understand them",
                    "Unpredictable, funny and a little strange"},
                new ArtMovement[] {rom, imp, cub, sur}),

            new Question("How do you handle stress?",
                new String[] {
                    "Plan carefully and think it through logically",
                    "Let it all out through music, art or a good cry",
                    "Escape to nature and be alone for a while",
                    "Laugh it off and scroll something fun"},
                new ArtMovement[] {ren, exp, rom, pop}),

            new Question("Your favourite kind of story is...",
                new String[] {
                    "Grand historical epics about power and rivalry",
                    "Gentle slice-of-life moments",
                    "Mind-bending puzzles with big twists",
                    "Dream-like tales where the rules do not apply"},
                new ArtMovement[] {bar, imp, cub, sur}),

            new Question("Which would you rather create?",
                new String[] {
                    "A perfectly balanced portrait",
                    "A painting of a fleeting moment of light",
                    "A fierce, emotional self-portrait",
                    "A colourful collage of pop-culture icons"},
                new ArtMovement[] {ren, imp, exp, pop}),

            new Question("What do you value most?",
                new String[] {
                    "Wonder at nature's power and beauty",
                    "Drama and grandeur",
                    "New ways of seeing the world",
                    "Total freedom of the imagination"},
                new ArtMovement[] {rom, bar, cub, sur})
        };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("****ART, MUSIC AND PERSONALITY MATCHER****");
        System.out.println("Answer a short quiz and tell me your mood.");
        System.out.println("I will find your art movement and a song to match your mood.\n");

        // 1. Ask for today's mood
        System.out.println("How are you feeling today?");
        Mood[] moods = Mood.values();
        for (int i = 0; i < moods.length; i++) {
            System.out.println((i + 1) + ") " + moods[i].getLabel());
        }
        Mood chosenMood = moods[readChoice(sc, 1, moods.length) - 1];

        // 2. Run the quiz and add up the scores
        Question[] questions = buildQuestions();
        int[] scores = new int[ArtMovement.values().length];

        for (int q = 0; q < questions.length; q++) {
            System.out.println("\nQuestion " + (q + 1) + " of " + questions.length);
            System.out.println(questions[q].getText());
            String[] options = questions[q].getOptions();
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ") " + options[i]);
            }
            int answer = readChoice(sc, 1, options.length);
            ArtMovement picked = questions[q].getMovement(answer - 1);
            scores[picked.ordinal()]++;
        }

        // 3. Find the highest score (winner) and the second highest (runner-up)
        int best = 0;
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > scores[best]) {
                best = i;
            }
        }
        int second = -1;
        for (int i = 0; i < scores.length; i++) {
            if (i != best && (second == -1 || scores[i] > scores[second])) {
                second = i;
            }
        }

        ArtMovement[] movements = ArtMovement.values();
        ArtMovement winner = movements[best];
        ArtMovement runnerUp = movements[second];
        int matchPercent = (scores[best] * 100) / questions.length;

        // 4. Show the result
        System.out.println("\n==================== YOUR RESULT ====================");
        System.out.println("Your art movement: " + winner.getDisplayName()
                + " (" + winner.getPeriod() + ")");
        System.out.println("Match strength: " + matchPercent + "% of your answers");
        System.out.println(winner.getDescription());

        System.out.println("\nYour mood today: " + chosenMood.getLabel());
        System.out.println("Listen to: " + winner.getMusicFor(chosenMood));

        System.out.println("\nOther " + winner.getDisplayName() + " picks for other moods:");
        for (Mood mood : moods) {
            if (mood != chosenMood) {
                System.out.println("- " + mood.getLabel() + ": " + winner.getMusicFor(mood));
            }
        }

        System.out.println("\nRunner-up movement: " + runnerUp.getDisplayName()
                + " (" + runnerUp.getPeriod() + ")");
        System.out.println("=====================================================");

        sc.close();
    }
}