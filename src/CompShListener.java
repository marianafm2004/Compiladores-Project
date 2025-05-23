// Generated from CompSh.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CompShParser}.
 */
public interface CompShListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CompShParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(CompShParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link CompShParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(CompShParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatDeclaration}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterStatDeclaration(CompShParser.StatDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatDeclaration}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitStatDeclaration(CompShParser.StatDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatExpr}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterStatExpr(CompShParser.StatExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatExpr}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitStatExpr(CompShParser.StatExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link CompShParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(CompShParser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link CompShParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(CompShParser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprParens}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprParens(CompShParser.ExprParensContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprParens}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprParens(CompShParser.ExprParensContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprInt}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprInt(CompShParser.ExprIntContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprInt}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprInt(CompShParser.ExprIntContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprFloat}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprFloat(CompShParser.ExprFloatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprFloat}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprFloat(CompShParser.ExprFloatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprStderr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprStderr(CompShParser.ExprStderrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprStderr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprStderr(CompShParser.ExprStderrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprPipe}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprPipe(CompShParser.ExprPipeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprPipe}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprPipe(CompShParser.ExprPipeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprStr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprStr(CompShParser.ExprStrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprStr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprStr(CompShParser.ExprStrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprMulDiv}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprMulDiv(CompShParser.ExprMulDivContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprMulDiv}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprMulDiv(CompShParser.ExprMulDivContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprUnary}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprUnary(CompShParser.ExprUnaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprUnary}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprUnary(CompShParser.ExprUnaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprPipeAssignement}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprPipeAssignement(CompShParser.ExprPipeAssignementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprPipeAssignement}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprPipeAssignement(CompShParser.ExprPipeAssignementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprExecute}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprExecute(CompShParser.ExprExecuteContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprExecute}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprExecute(CompShParser.ExprExecuteContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprStdin}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprStdin(CompShParser.ExprStdinContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprStdin}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprStdin(CompShParser.ExprStdinContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprTypeCast}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprTypeCast(CompShParser.ExprTypeCastContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprTypeCast}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprTypeCast(CompShParser.ExprTypeCastContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprStdout}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprStdout(CompShParser.ExprStdoutContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprStdout}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprStdout(CompShParser.ExprStdoutContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprNL}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprNL(CompShParser.ExprNLContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprNL}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprNL(CompShParser.ExprNLContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprId}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprId(CompShParser.ExprIdContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprId}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprId(CompShParser.ExprIdContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprPlusMinus}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprPlusMinus(CompShParser.ExprPlusMinusContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprPlusMinus}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprPlusMinus(CompShParser.ExprPlusMinusContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DollarChannel}
	 * labeled alternative in {@link CompShParser#channel}.
	 * @param ctx the parse tree
	 */
	void enterDollarChannel(CompShParser.DollarChannelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DollarChannel}
	 * labeled alternative in {@link CompShParser#channel}.
	 * @param ctx the parse tree
	 */
	void exitDollarChannel(CompShParser.DollarChannelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StdoutChannel}
	 * labeled alternative in {@link CompShParser#channel}.
	 * @param ctx the parse tree
	 */
	void enterStdoutChannel(CompShParser.StdoutChannelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StdoutChannel}
	 * labeled alternative in {@link CompShParser#channel}.
	 * @param ctx the parse tree
	 */
	void exitStdoutChannel(CompShParser.StdoutChannelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StderrChannel}
	 * labeled alternative in {@link CompShParser#channel}.
	 * @param ctx the parse tree
	 */
	void enterStderrChannel(CompShParser.StderrChannelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StderrChannel}
	 * labeled alternative in {@link CompShParser#channel}.
	 * @param ctx the parse tree
	 */
	void exitStderrChannel(CompShParser.StderrChannelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExitChannel}
	 * labeled alternative in {@link CompShParser#channel}.
	 * @param ctx the parse tree
	 */
	void enterExitChannel(CompShParser.ExitChannelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExitChannel}
	 * labeled alternative in {@link CompShParser#channel}.
	 * @param ctx the parse tree
	 */
	void exitExitChannel(CompShParser.ExitChannelContext ctx);
}