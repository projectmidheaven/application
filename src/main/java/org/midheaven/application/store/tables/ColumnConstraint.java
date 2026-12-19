package org.midheaven.application.store.tables;

public sealed interface ColumnConstraint permits ListConstraint, SortConstraint, SubConstraint, ValueConstraint {

}
