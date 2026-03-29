import java.util.*;

public class DictionaryApp {
    private static Dictionary dictionary;
    private static Scanner scanner;
    private static int searchNumber = 1;
    
    public static void main(String[] args) {
        System.out.println("Loading data...");
        dictionary = new Dictionary();
        System.out.println("Loading completed...");
        System.out.println();
        
        System.out.println("DICTIONARY 340 JAVA Keywords: " + dictionary.getKeywordCount() + 
                          " Definitions: " + dictionary.getDefinitionCount());
        System.out.println();
        
        scanner = new Scanner(System.in);
        
        while (true) {
            System.out.print("Search [" + searchNumber + "]: ");
            String userInput = scanner.nextLine();
            
            if (userInput.equals("!q")) {
                System.out.println("THANK YOU");
                break;
            } 
            else if (userInput.equals("!help")) {
                System.out.println();
                System.out.println("PARAMETER HOW-TO, please enter:");
                System.out.println("1. A search key - then 2. An optional part of speech - then");
                System.out.println("3. An optional 'distinct' - then 4. An optional 'reverse'");
                System.out.println("|");
            } 
            else if (userInput.trim().isEmpty()) {
                System.out.println();
                System.out.println("PARAMETER HOW-TO, please enter:");
                System.out.println("1. A search key - then 2. An optional part of speech - then");
                System.out.println("3. An optional 'distinct' - then 4. An optional 'reverse'");
                System.out.println("|");
            }
            else {
                processSearch(userInput);
                System.out.println("|");
            }
            
            searchNumber++;
        }
        
        scanner.close();
    }
    
    private static void processSearch(String userInput) {
        String[] inputParts = userInput.split(" ");
        String searchWord = inputParts[0];
        
        ArrayList<DictionaryEntry> searchResults = dictionary.search(searchWord);
        
        if (searchResults == null || searchResults.isEmpty()) {
            System.out.println();
            System.out.println("<NOT FOUND> To be considered for the next release. Thank you.");
            return;
        }
        
        ArrayList<DictionaryEntry> filteredResults = new ArrayList<>(searchResults);
        
        if (inputParts.length > 1) {
            String secondParam = inputParts[1].toLowerCase();
            
            if (secondParam.equals("noun") || secondParam.equals("verb") || 
                secondParam.equals("adjective") || secondParam.equals("adverb") ||
                secondParam.equals("conjunction") || secondParam.equals("interjection") ||
                secondParam.equals("preposition") || secondParam.equals("pronoun")) {
                
                ArrayList<DictionaryEntry> tempList = new ArrayList<>();
                for (DictionaryEntry entry : filteredResults) {
                    if (entry.getPartOfSpeech().toLowerCase().equals(secondParam)) {
                        tempList.add(entry);
                    }
                }
                filteredResults = tempList;
            }
            else if (!secondParam.equals("distinct") && !secondParam.equals("reverse")) {
                System.out.println();
                System.out.println("<The entered 2nd parameter '" + secondParam + "' is NOT a part of speech.>");
                System.out.println("<The entered 2nd parameter '" + secondParam + "' is NOT 'distinct'.>");
                System.out.println("<The entered 2nd parameter '" + secondParam + "' is NOT 'reverse'.>");
                System.out.println("<The entered 2nd parameter '" + secondParam + "' was disregarded.>");
                System.out.println("<The 2nd parameter should be a part of speech or 'distinct' or 'reverse'.>");
            }
            
            if (inputParts.length > 2) {
                String thirdParam = inputParts[2].toLowerCase();
                if (!thirdParam.equals("distinct") && !thirdParam.equals("reverse")) {
                    System.out.println("<The entered 3rd parameter '" + thirdParam + "' is NOT 'distinct'.>");
                    System.out.println("<The entered 3rd parameter '" + thirdParam + "' is NOT 'reverse'.>");
                    System.out.println("<The entered 3rd parameter '" + thirdParam + "' was disregarded.>");
                    System.out.println("<The 3rd parameter should be 'distinct' or 'reverse'.>");
                }
            }
            
            if (inputParts.length > 3) {
                String fourthParam = inputParts[3].toLowerCase();
                if (!fourthParam.equals("reverse")) {
                    System.out.println("<The entered 4th parameter '" + fourthParam + "' is NOT 'reverse'.>");
                    System.out.println("<The entered 4th parameter '" + fourthParam + "' was disregarded.>");
                    System.out.println("<The 4th parameter should be 'reverse'.>");
                }
            }
        }
        
        if (userInput.toLowerCase().contains("distinct")) {
            ArrayList<DictionaryEntry> uniqueEntries = new ArrayList<>();
            ArrayList<String> seenDefinitions = new ArrayList<>();
            
            for (DictionaryEntry entry : filteredResults) {
                String definition = entry.getDefinition();
                if (!seenDefinitions.contains(definition)) {
                    uniqueEntries.add(entry);
                    seenDefinitions.add(definition);
                }
            }
            filteredResults = uniqueEntries;
        }
        
        if (userInput.toLowerCase().contains("reverse")) {
            Collections.reverse(filteredResults);
        }
        
        System.out.println();
        if (filteredResults.isEmpty()) {
            System.out.println("<NOT FOUND> To be considered for the next release. Thank you.");
        } else {
            for (DictionaryEntry entry : filteredResults) {
                String capitalizedWord = searchWord.substring(0,1).toUpperCase() + 
                                        searchWord.substring(1).toLowerCase();
                System.out.println(capitalizedWord + " [" + entry.getPartOfSpeech() + "]: " + 
                                  entry.getDefinition());
            }
        }
    }
}