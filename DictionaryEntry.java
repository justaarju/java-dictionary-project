public class DictionaryEntry {
    private String partOfSpeech;
    private String definition;
    
    public DictionaryEntry(String partOfSpeech, String definition) {
        this.partOfSpeech = partOfSpeech;
        this.definition = definition;
    }
    
    public String getPartOfSpeech() {
        return partOfSpeech;
    }
    
    public String getDefinition() {
        return definition;
    }
}