// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Parser/Gemini-2.5-pro/R/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint}.
 */
public interface AnasintListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Anasint.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Anasint.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#variable_declarations}.
	 * @param ctx the parse tree
	 */
	void enterVariable_declarations(Anasint.Variable_declarationsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#variable_declarations}.
	 * @param ctx the parse tree
	 */
	void exitVariable_declarations(Anasint.Variable_declarationsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(Anasint.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(Anasint.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#type}.
	 * @param ctx the parse tree
	 */
	void enterType(Anasint.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#type}.
	 * @param ctx the parse tree
	 */
	void exitType(Anasint.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#assignment_sequence}.
	 * @param ctx the parse tree
	 */
	void enterAssignment_sequence(Anasint.Assignment_sequenceContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#assignment_sequence}.
	 * @param ctx the parse tree
	 */
	void exitAssignment_sequence(Anasint.Assignment_sequenceContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(Anasint.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(Anasint.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#function_call}.
	 * @param ctx the parse tree
	 */
	void enterFunction_call(Anasint.Function_callContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#function_call}.
	 * @param ctx the parse tree
	 */
	void exitFunction_call(Anasint.Function_callContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#list}.
	 * @param ctx the parse tree
	 */
	void enterList(Anasint.ListContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#list}.
	 * @param ctx the parse tree
	 */
	void exitList(Anasint.ListContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(Anasint.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(Anasint.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#boolean_literal}.
	 * @param ctx the parse tree
	 */
	void enterBoolean_literal(Anasint.Boolean_literalContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#boolean_literal}.
	 * @param ctx the parse tree
	 */
	void exitBoolean_literal(Anasint.Boolean_literalContext ctx);
}