package org.midheaven.application.store;

public class DataNotUniqueException extends StoreException {
    
    private final String indexName;
  
    public DataNotUniqueException(String indexName) {
        super("Cannot create index " + indexName + " since data is not unique");
        this.indexName = indexName;
    }
    
    public String indexName() {
        return indexName;
    }
    
}
