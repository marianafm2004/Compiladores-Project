// Generated from CompShParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link CompShParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface CompShParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link CompShParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(CompShParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StatExecute}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatExecute(CompShParser.StatExecuteContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StatStdout}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatStdout(CompShParser.StatStdoutContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExecuteString}
	 * labeled alternative in {@link CompShParser#execute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecuteString(CompShParser.ExecuteStringContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExecuteId}
	 * labeled alternative in {@link CompShParser#execute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecuteId(CompShParser.ExecuteIdContext ctx);
	/**
	 * Visit a parse tree produced by {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(CompShParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Add}
	 * labeled alternative in {@link CompShParser#exprAdd}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdd(CompShParser.AddContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Sub}
	 * labeled alternative in {@link CompShParser#exprAdd}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSub(CompShParser.SubContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ToMult}
	 * labeled alternative in {@link CompShParser#exprAdd}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitToMult(CompShParser.ToMultContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Div}
	 * labeled alternative in {@link CompShParser#exprMult}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDiv(CompShParser.DivContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Mul}
	 * labeled alternative in {@link CompShParser#exprMult}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMul(CompShParser.MulContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ToAtom}
	 * labeled alternative in {@link CompShParser#exprMult}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitToAtom(CompShParser.ToAtomContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Parens}
	 * labeled alternative in {@link CompShParser#exprAtom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParens(CompShParser.ParensContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Integer}
	 * labeled alternative in {@link CompShParser#exprAtom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInteger(CompShParser.IntegerContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Real}
	 * labeled alternative in {@link CompShParser#exprAtom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReal(CompShParser.RealContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Text}
	 * labeled alternative in {@link CompShParser#exprAtom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitText(CompShParser.TextContext ctx);
}