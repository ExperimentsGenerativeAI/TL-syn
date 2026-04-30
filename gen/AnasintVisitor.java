// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Parser/Gemini-2.5-pro/R/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AnasintVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Anasint.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#variable_declarations}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariable_declarations(Anasint.Variable_declarationsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(Anasint.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(Anasint.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#assignment_sequence}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment_sequence(Anasint.Assignment_sequenceContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(Anasint.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#function_call}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunction_call(Anasint.Function_callContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList(Anasint.ListContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(Anasint.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#boolean_literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBoolean_literal(Anasint.Boolean_literalContext ctx);
}