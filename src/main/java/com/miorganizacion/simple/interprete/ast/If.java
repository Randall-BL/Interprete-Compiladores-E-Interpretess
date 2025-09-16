package com.miorganizacion.simple.interprete.ast;

import java.util.List;
import java.util.Map;

public class If implements ASTNode {
	private ASTNode condition;
	private List<ASTNode> body;
	private List<ASTNode> elseBody;
	

	public If(ASTNode condition, List<ASTNode> body, List<ASTNode> elseBody) {
		super();
		this.condition = condition;
		this.body = body;
		this.elseBody = elseBody;
	}





	@Override
	public Object execute(Map<String, Object> symbolTable) {
	    Object condResult = condition.execute(symbolTable);
	    if (condResult instanceof Boolean) {
	        if ((Boolean) condResult) { // Cast a Boolean, unboxing automático a boolean
	            for (ASTNode n : body) {
	                n.execute(symbolTable);
	            }
	        } else {
	            for (ASTNode n : elseBody) {
	                n.execute(symbolTable);
	            }
	        }
	    } else {
	        throw new RuntimeException("If condition must evaluate to a boolean");
	    }
	    return null;
	}

}
