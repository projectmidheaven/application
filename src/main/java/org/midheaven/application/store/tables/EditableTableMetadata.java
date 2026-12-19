package org.midheaven.application.store.tables;

import org.midheaven.collections.Association;
import org.midheaven.collections.Enumerable;
import org.midheaven.collections.ResizableAssociation;
import org.midheaven.collections.ResizableSequence;
import org.midheaven.collections.Sequence;
import org.midheaven.lang.Check;

public class EditableTableMetadata implements TableMetadata {
    
    private final String logicName;
    private final ResizableAssociation<String , EditableColumnMetadata> columns = Association.builder().concurrent().empty();
    private EditableColumnMetadata primaryColumn;
    private String physicalName;
    private ResizableSequence<IndexMetadata> indexes = Sequence.builder().resizable().empty();
    
    public EditableTableMetadata(String logicTableName){
        this.logicName = logicTableName;
        this.physicalName = TableCasing.toTableCasing(logicTableName);
    }
    
    @Override
    public String logicName() {
        return logicName;
    }
    
    @Override
    public String physicalName() {
        return physicalName;
    }
    
    public void setPhysicalName(String physicalName){
        this.physicalName = physicalName;
    }
    
    @Override
    public Enumerable<ColumnMetadata> columns() {
        return columns.values().ofType(ColumnMetadata.class);
    }
    
    @Override
    public EditableColumnMetadata column(String name) {
        return columns.getValue(name).orNull();
    }
    
    @Override
    public EditableColumnMetadata primaryColumn() {
        return primaryColumn;
    }
    
    @Override
    public Enumerable<ColumnMetadata> columnsByPrefix(String prefix) {
        return columns.filter(entry -> entry.key().startsWith(prefix))
                   .map(Association.Entry::value);
    }
    
    @Override
    public Sequence<IndexMetadata> composedIndexes() {
        return indexes;
    }
    
    public EditableIndexMetadata addComposedUniqueIndex(String first, String second, String ... others) {
        Check.argumentIsNotBlank(first,"first");
        Check.argumentIsNotBlank(second,"second");
        
        return addIndex(true, Enumerable.single(first).concatElement(second).concat(Enumerable.from(others)));
    }
    
    public EditableIndexMetadata addComposedIndex(String first, String second, String ... others) {
        Check.argumentIsNotBlank(first,"first");
        Check.argumentIsNotBlank(second,"second");
        
       return addIndex(false, Enumerable.single(first).concatElement(second).concat(Enumerable.from(others)));
    }
    
    private EditableIndexMetadata addIndex(boolean isUnique, Enumerable<String> columnNames) {
        
        var index = new EditableIndexMetadata(isUnique, columnNames.map(name -> (ColumnMetadata)column(name)).toSequence());
        
        this.indexes.add(index);
        
        return index;
    }
    
    public EditableTableMetadata addColumn(ColumnMetadata columnMetadata){
        EditableColumnMetadata editableColumn = new EditableColumnMetadata(columnMetadata);
        this.columns.putValue(columnMetadata.logicName(), editableColumn);
        if (columnMetadata.isPrimary()){
            if (this.primaryColumn != null){
                throw new IllegalStateException("Primary column was already set");
            }
            this.primaryColumn = editableColumn;
        }
        return this;
    }
}
