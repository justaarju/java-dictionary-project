import java.util.*;

public class Dictionary {
    private HashMap<String, ArrayList<DictionaryEntry>> dictionaryMap;
    
    public Dictionary() {
        dictionaryMap = new HashMap<>();
        loadData();
    }
    
    private void loadData() {
        for (DictionaryData entry : DictionaryData.values()) {
            String keyword = entry.getKeyword().toLowerCase();
            DictionaryEntry dictEntry = new DictionaryEntry(
                entry.getPartOfSpeech(),
                entry.getDefinition()
            );
            
            if (dictionaryMap.containsKey(keyword)) {
                dictionaryMap.get(keyword).add(dictEntry);
            } else {
                ArrayList<DictionaryEntry> entryList = new ArrayList<>();
                entryList.add(dictEntry);
                dictionaryMap.put(keyword, entryList);
            }
        }
    }
    
    public ArrayList<DictionaryEntry> search(String keyword) {
        return dictionaryMap.get(keyword.toLowerCase());
    }
    
    public int getKeywordCount() {
        return dictionaryMap.size();
    }
    
    public int getDefinitionCount() {
        int count = 0;
        for (ArrayList<DictionaryEntry> entries : dictionaryMap.values()) {
            count += entries.size();
        }
        return count;
    }
}