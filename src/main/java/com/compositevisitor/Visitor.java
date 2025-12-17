package com.compositevisitor;

// Interface Visitor
public interface Visitor {
    void visit(Menu menu);
    void visit(MenuItem menuItem);
}
