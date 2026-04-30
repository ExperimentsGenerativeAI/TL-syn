// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Parser/Gemini-2.5-pro/R/src/Anasint2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint2}.
 */
public interface Anasint2Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint2#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Anasint2.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Anasint2.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#variables_section}.
	 * @param ctx the parse tree
	 */
	void enterVariables_section(Anasint2.Variables_sectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#variables_section}.
	 * @param ctx the parse tree
	 */
	void exitVariables_section(Anasint2.Variables_sectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#assignments_section}.
	 * @param ctx the parse tree
	 */
	void enterAssignments_section(Anasint2.Assignments_sectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#assignments_section}.
	 * @param ctx the parse tree
	 */
	void exitAssignments_section(Anasint2.Assignments_sectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(Anasint2.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(Anasint2.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#type_specifier}.
	 * @param ctx the parse tree
	 */
	void enterType_specifier(Anasint2.Type_specifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#type_specifier}.
	 * @param ctx the parse tree
	 */
	void exitType_specifier(Anasint2.Type_specifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#id_list}.
	 * @param ctx the parse tree
	 */
	void enterId_list(Anasint2.Id_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#id_list}.
	 * @param ctx the parse tree
	 */
	void exitId_list(Anasint2.Id_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(Anasint2.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(Anasint2.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(Anasint2.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(Anasint2.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#integer_expression}.
	 * @param ctx the parse tree
	 */
	void enterInteger_expression(Anasint2.Integer_expressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#integer_expression}.
	 * @param ctx the parse tree
	 */
	void exitInteger_expression(Anasint2.Integer_expressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#boolean_expression}.
	 * @param ctx the parse tree
	 */
	void enterBoolean_expression(Anasint2.Boolean_expressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#boolean_expression}.
	 * @param ctx the parse tree
	 */
	void exitBoolean_expression(Anasint2.Boolean_expressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#list_expression}.
	 * @param ctx the parse tree
	 */
	void enterList_expression(Anasint2.List_expressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#list_expression}.
	 * @param ctx the parse tree
	 */
	void exitList_expression(Anasint2.List_expressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#list_literal}.
	 * @param ctx the parse tree
	 */
	void enterList_literal(Anasint2.List_literalContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#list_literal}.
	 * @param ctx the parse tree
	 */
	void exitList_literal(Anasint2.List_literalContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#list_elements}.
	 * @param ctx the parse tree
	 */
	void enterList_elements(Anasint2.List_elementsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#list_elements}.
	 * @param ctx the parse tree
	 */
	void exitList_elements(Anasint2.List_elementsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#element}.
	 * @param ctx the parse tree
	 */
	void enterElement(Anasint2.ElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#element}.
	 * @param ctx the parse tree
	 */
	void exitElement(Anasint2.ElementContext ctx);
}