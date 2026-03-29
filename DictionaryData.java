public enum DictionaryData {
    ARROW("Arrow", "noun", "Here is one arrow: <IMG> -=>> </IMG>"),
    
    BOOK_NOUN1("Book", "noun", "A set of pages."),
    BOOK_NOUN2("Book", "noun", "A written work published in printed or electronic form."),
    BOOK_VERB1("Book", "verb", "To arrange for someone to have a seat on a plane."),
    BOOK_VERB2("Book", "verb", "To arrange something on a particular date."),
    
    DISTINCT_ADJ1("Distinct", "adjective", "Familiar. Worked in Java."),
    DISTINCT_ADJ2("Distinct", "adjective", "Unique. No duplicates. Clearly different or of a different kind."),
    DISTINCT_ADV("Distinct", "adverb", "Uniquely. Written \"distinctly\"."),
    DISTINCT_NOUN1("Distinct", "noun", "A keyword in this assignment."),
    DISTINCT_NOUN2("Distinct", "noun", "A keyword in this assignment."),
    DISTINCT_NOUN3("Distinct", "noun", "A keyword in this assignment."),
    DISTINCT_NOUN4("Distinct", "noun", "An advanced search option."),
    DISTINCT_NOUN5("Distinct", "noun", "Distinct is a parameter in this assignment."),
    
    REVERSE_ADJ1("Reverse", "adjective", "On back side."),
    REVERSE_ADJ2("Reverse", "adjective", "Opposite to usual or previous arrangement."),
    REVERSE_NOUN1("Reverse", "noun", "A dictionary program's parameter."),
    REVERSE_NOUN2("Reverse", "noun", "Change to opposite direction."),
    REVERSE_NOUN3("Reverse", "noun", "The opposite."),
    REVERSE_NOUN4("Reverse", "noun", "To be updated..."),
    REVERSE_NOUN5("Reverse", "noun", "To be updated..."),
    REVERSE_NOUN6("Reverse", "noun", "To be updated..."),
    REVERSE_NOUN7("Reverse", "noun", "To be updated..."),
    REVERSE_VERB1("Reverse", "verb", "Change something to opposite."),
    REVERSE_VERB2("Reverse", "verb", "Go back"),
    REVERSE_VERB3("Reverse", "verb", "Revoke ruling."),
    REVERSE_VERB4("Reverse", "verb", "To be updated..."),
    REVERSE_VERB5("Reverse", "verb", "To be updated..."),
    REVERSE_VERB6("Reverse", "verb", "Turn something inside out."),
    
    PLACEHOLDER_ADJ1("Placeholder", "adjective", "To be updated..."),
    PLACEHOLDER_ADJ2("Placeholder", "adjective", "To be updated..."),
    PLACEHOLDER_ADV("Placeholder", "adverb", "To be updated..."),
    PLACEHOLDER_CONJ("Placeholder", "conjunction", "To be updated..."),
    PLACEHOLDER_INTJ("Placeholder", "interjection", "To be updated..."),
    PLACEHOLDER_NOUN1("Placeholder", "noun", "To be updated..."),
    PLACEHOLDER_NOUN2("Placeholder", "noun", "To be updated..."),
    PLACEHOLDER_NOUN3("Placeholder", "noun", "To be updated..."),
    PLACEHOLDER_PREP("Placeholder", "preposition", "To be updated..."),
    PLACEHOLDER_PRON("Placeholder", "pronoun", "To be updated..."),
    PLACEHOLDER_VERB("Placeholder", "verb", "To be updated..."),
    
    ALGORITHM1("Algorithm", "noun", "A step-by-step procedure for solving a problem."),
    ALGORITHM2("Algorithm", "noun", "A process or set of rules to be followed."),
    ARRAY1("Array", "noun", "A collection of elements stored in memory."),
    ARRAY2("Array", "noun", "A data structure that stores multiple values."),
    CLASS1("Class", "noun", "A blueprint for creating objects."),
    CLASS2("Class", "noun", "A template that defines variables and methods."),
    CODE1("Code", "noun", "Instructions written in a programming language."),
    CODE2("Code", "verb", "To write instructions for a computer program."),
    COMPILER1("Compiler", "noun", "A program that translates source code into bytecode."),
    COMPILER2("Compiler", "noun", "Software that converts high-level language to machine code."),
    DATA1("Data", "noun", "Information processed by a computer program."),
    DATA2("Data", "noun", "Values passed to programs via input."),
    EXCEPTION1("Exception", "noun", "An event that disrupts normal program flow."),
    EXCEPTION2("Exception", "noun", "A problem that occurs during program execution."),
    INHERITANCE("Inheritance", "noun", "A mechanism where one class acquires properties of another."),
    INTERFACE("Interface", "noun", "A reference type containing abstract methods."),
    JAVA("Java", "noun", "A high-level programming language."),
    LOOP("Loop", "noun", "A sequence of instructions repeated until a condition is met."),
    METHOD("Method", "noun", "A block of code that performs a specific task."),
    OBJECT("Object", "noun", "An instance of a class."),
    POLYMORPHISM("Polymorphism", "noun", "The ability of objects to take multiple forms."),
    RECURSION("Recursion", "noun", "A method that calls itself to solve a problem.");
    
    private String keyword;
    private String partOfSpeech;
    private String definition;
    
    private DictionaryData(String keyword, String partOfSpeech, String definition) {
        this.keyword = keyword;
        this.partOfSpeech = partOfSpeech;
        this.definition = definition;
    }
    
    public String getKeyword() {
        return keyword;
    }
    
    public String getPartOfSpeech() {
        return partOfSpeech;
    }
    
    public String getDefinition() {
        return definition;
    }
}