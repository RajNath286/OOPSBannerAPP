/*
public class OOPSBannerApp {
	public static void main(String[] args) {
		System.out.println("OOPS");
	}
}
*/

/*
class OOPSBannerApp {
    public static void main() {
        System.out.println("*********   *********   *********  *********");
	    System.out.println("*       *   *       *   *       *  *        ");    
		System.out.println("*       *   *       *   *       *  *        ");
		System.out.println("*       *   *       *   *********  *********");
		System.out.println("*       *   *       *   *                  *");
	    System.out.println("*       *   *       *   *                  *");
		System.out.println("*********   *********   *          *********");
    }
}
*/

/*
class OOPSBannerApp {

    
    public static void printBanner() {

        String line1 = String.join(" ", 
                "OOOOOOO",   "OOOOOOO",   "PPPPPPP",   "SSSSSSS");

        String line2 = String.join(" ", 
                "O     O",   "O     O",   "P     P",   "S");

        String line3 = String.join(" ", 
                "O     O",   "O     O",   "PPPPPPP",   "SSSSSSS");

        String line4 = String.join(" ", 
                "O     O",   "O     O",   "P      ",   "      S");

        String line5 = String.join(" ", 
                "OOOOOOO",   "OOOOOOO",   "P      ",   "SSSSSSS");

        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);
        System.out.println(line4);
        System.out.println(line5);
    }

    public static void main(String[] args) {
        printBanner();   
    }
}
    */

 /*class OOPSBannerApp 
{
    public static void main() 
    {
        String[] banner = {
            "*********   *********   *********  *********",
            "*       *   *       *   *       *  *        ",
            "*       *   *       *   *       *  *        ",
            "*       *   *       *   *********  *********",
            "*       *   *       *   *                  *",
            "*       *   *       *   *                  *",
            "*********   *********   *          *********"
        };

        for (int i = 0; i < banner.length; i++) 
        {
            System.out.println(banner[i]);
        }
    }
} */

    /*public class OOPSBannerApp {

    public static void main(String[] args) {

        String[] banner = {
                String.join("", "*","*","*","*","*","*","*","*"),
                String.join("", "*"," ","O","O","P","S"," ","*"),
                String.join("", "*"," "," "," "," "," "," ","*"),
                String.join("", "*","*","*","*","*","*","*","*")
        };

        for (String line : banner) {
            System.out.println(line);
        }
    }
}*/

/* public class OOPSBannerApp {

    public static void main(String[] args) {

        String[][] banner = {
                buildO(),
                buildO(),   
                buildP(),
                buildS()
        };
        printBanner(banner);
    }

    public static String[] buildO() {
        return new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        };
    }

    public static String[] buildP() {
        return new String[]{
                "****** ",
                "*     *",
                "****** ",
                "*      ",
                "*      "
        };
    }

    public static String[] buildS() {
        return new String[]{
                " ***** ",
                "*      ",
                " ***** ",
                "      *",
                " ***** "
        };
    }

    public static void printBanner(String[][] letters) {

        int rows = letters[0].length;

        for (int i = 0; i < rows; i++) {
            for (String[] letter : letters) {
                System.out.print(letter[i] + "  ");
            }
            System.out.println();
        }
    }
} */

    import java.util.HashMap;
import java.util.Map;

public class OOPSBannerApp {

    public static void main(String[] args) {

        String word = "OOPS";

        CharacterPatternMap patternMap = new CharacterPatternMap();

        printBanner(word, patternMap);
    }

    public static void printBanner(String word, CharacterPatternMap map) {

        int rows = map.getPattern('O').getPattern().length;

        for (int i = 0; i < rows; i++) {

            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {
                CharacterPattern cp = map.getPattern(ch);
                line.append(cp.getPattern()[i]).append("  ");
            }

            System.out.println(line);
        }
    }


    static class CharacterPattern {

        private char character;
        private String[] pattern;

        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    static class CharacterPatternMap {

        private Map<Character, CharacterPattern> patternMap;

        public CharacterPatternMap() {
            patternMap = new HashMap<>();
            initializePatterns();
        }

        private void initializePatterns() {

            patternMap.put('O', new CharacterPattern('O', new String[]{
                    " ***** ",
                    "*     *",
                    "*     *",
                    "*     *",
                    " ***** "
            }));

            patternMap.put('P', new CharacterPattern('P', new String[]{
                    "****** ",
                    "*     *",
                    "****** ",
                    "*      ",
                    "*      "
            }));

            patternMap.put('S', new CharacterPattern('S', new String[]{
                    " ***** ",
                    "*      ",
                    " ***** ",
                    "      *",
                    " ***** "
            }));
        }

        public CharacterPattern getPattern(char ch) {
            return patternMap.get(ch);
        }
    }
}