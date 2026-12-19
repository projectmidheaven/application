package org.midheaven.application.store.tables;

import org.midheaven.collections.Sequence;

public interface IndexMetadata {
    
    Sequence<ColumnMetadata> columns();
    boolean isUnique();
    String name();
}
