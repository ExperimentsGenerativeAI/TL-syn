// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Parser/Gemini-2.5-pro/R/src/Anasint2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint2}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface Anasint2Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint2#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Anasint2.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#variables_section}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariables_section(Anasint2.Variables_sectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#assignments_section}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignments_section(Anasint2.Assignments_sectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(Anasint2.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#type_specifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_specifier(Anasint2.Type_specifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#id_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitId_list(Anasint2.Id_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(Anasint2.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(Anasint2.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#integer_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInteger_expression(Anasint2.Integer_expressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#boolean_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBoolean_expression(Anasint2.Boolean_expressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#list_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_expression(Anasint2.List_expressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#list_literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_literal(Anasint2.List_literalContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#list_elements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_elements(Anasint2.List_elementsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#element}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElement(Anasint2.ElementContext ctx);
}