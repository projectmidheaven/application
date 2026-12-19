package org.midheaven.application.store.tables;

public final class SubConstraint extends TableQueryWhere implements ColumnConstraint {
    
    SubConstraint(AbstractStoreSearch parent, LogicOperator operator, TableMetadata tableMetadata) {
        super(parent, tableMetadata, new ListConstraint(operator));
    }
    
    
    public ListConstraint constraints(){
        return super.columnConstraints;
    }
}
