package org.midheaven.application.store.tables;

import org.midheaven.collections.Sequence;
import org.midheaven.lang.Strings;

import java.util.stream.Collectors;

public class EditableIndexMetadata implements IndexMetadata{
    
    private final Sequence<ColumnMetadata> columns;
    private boolean unique;
    private String name;
    
    EditableIndexMetadata(boolean unique, Sequence<ColumnMetadata> columns){
        this.unique = unique;
        this.columns = columns;
        this.name = columns
                   .map(c -> Strings.transform( c.physicalName(), Strings.Casing.CAMEL, Strings.Casing.LOWER))
                  .collect(Collectors.joining("_"));
    }
    
    @Override
    public Sequence<ColumnMetadata> columns(){
        return columns;
    }
    
    @Override
    public boolean isUnique() {
        return unique;
    }
  
    public void setUnique(boolean unique) {
        this.unique = unique;
    }
    
    @Override
    public String name() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
}
