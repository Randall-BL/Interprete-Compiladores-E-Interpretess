package com.miorganizacion.simple.interprete.ast;

import java.util.Map;

public class Var_Ref implements ASTNode {
	
	private String name;
	

	public Var_Ref(String name) {
		super();
		this.name = name;
	}


	@Override
	public Object execute(Map<String, Object> symbolTable) {
		return symbolTable.get(name);
	}

}
