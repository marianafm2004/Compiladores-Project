// Generated from CompSh.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link CompShParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface CompShVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link CompShParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(CompShParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StatDeclaration}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatDeclaration(CompShParser.StatDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StatExpr}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatExpr(CompShParser.StatExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link CompShParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(CompShParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprParens}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprParens(CompShParser.ExprParensContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprInt}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprInt(CompShParser.ExprIntContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprFloat}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprFloat(CompShParser.ExprFloatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprStderr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStderr(CompShParser.ExprStderrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprPipe}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprPipe(CompShParser.ExprPipeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprStr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStr(CompShParser.ExprStrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprMulDiv}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprMulDiv(CompShParser.ExprMulDivContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprUnary}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprUnary(CompShParser.ExprUnaryContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprPipeAssignement}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprPipeAssignement(CompShParser.ExprPipeAssignementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprExecute}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprExecute(CompShParser.ExprExecuteContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprStdin}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStdin(CompShParser.ExprStdinContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprTypeCast}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprTypeCast(CompShParser.ExprTypeCastContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprStdout}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStdout(CompShParser.ExprStdoutContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprNL}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprNL(CompShParser.ExprNLContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprId}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprId(CompShParser.ExprIdContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprPlusMinus}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprPlusMinus(CompShParser.ExprPlusMinusContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DollarChannel}
	 * labeled alternative in {@link CompShParser#channel}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDollarChannel(CompShParser.DollarChannelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StdoutChannel}
	 * labeled alternative in {@link CompShParser#channel}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStdoutChannel(CompShParser.StdoutChannelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StderrChannel}
	 * labeled alternative in {@link CompShParser#channel}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStderrChannel(CompShParser.StderrChannelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExitChannel}
	 * labeled alternative in {@link CompShParser#channel}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExitChannel(CompShParser.ExitChannelContext ctx);
}