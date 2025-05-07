// Generated from CompShParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CompShParser}.
 */
public interface CompShParserListener extends ParseTreeListener {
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
	 * Enter a parse tree produced by the {@code StatExecute}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterStatExecute(CompShParser.StatExecuteContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatExecute}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitStatExecute(CompShParser.StatExecuteContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatStdout}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterStatStdout(CompShParser.StatStdoutContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatStdout}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitStatStdout(CompShParser.StatStdoutContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExecuteString}
	 * labeled alternative in {@link CompShParser#execute}.
	 * @param ctx the parse tree
	 */
	void enterExecuteString(CompShParser.ExecuteStringContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExecuteString}
	 * labeled alternative in {@link CompShParser#execute}.
	 * @param ctx the parse tree
	 */
	void exitExecuteString(CompShParser.ExecuteStringContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExecuteId}
	 * labeled alternative in {@link CompShParser#execute}.
	 * @param ctx the parse tree
	 */
	void enterExecuteId(CompShParser.ExecuteIdContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExecuteId}
	 * labeled alternative in {@link CompShParser#execute}.
	 * @param ctx the parse tree
	 */
	void exitExecuteId(CompShParser.ExecuteIdContext ctx);
	/**
	 * Enter a parse tree produced by {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(CompShParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(CompShParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Add}
	 * labeled alternative in {@link CompShParser#exprAdd}.
	 * @param ctx the parse tree
	 */
	void enterAdd(CompShParser.AddContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Add}
	 * labeled alternative in {@link CompShParser#exprAdd}.
	 * @param ctx the parse tree
	 */
	void exitAdd(CompShParser.AddContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Sub}
	 * labeled alternative in {@link CompShParser#exprAdd}.
	 * @param ctx the parse tree
	 */
	void enterSub(CompShParser.SubContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Sub}
	 * labeled alternative in {@link CompShParser#exprAdd}.
	 * @param ctx the parse tree
	 */
	void exitSub(CompShParser.SubContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ToMult}
	 * labeled alternative in {@link CompShParser#exprAdd}.
	 * @param ctx the parse tree
	 */
	void enterToMult(CompShParser.ToMultContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ToMult}
	 * labeled alternative in {@link CompShParser#exprAdd}.
	 * @param ctx the parse tree
	 */
	void exitToMult(CompShParser.ToMultContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Div}
	 * labeled alternative in {@link CompShParser#exprMult}.
	 * @param ctx the parse tree
	 */
	void enterDiv(CompShParser.DivContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Div}
	 * labeled alternative in {@link CompShParser#exprMult}.
	 * @param ctx the parse tree
	 */
	void exitDiv(CompShParser.DivContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Mul}
	 * labeled alternative in {@link CompShParser#exprMult}.
	 * @param ctx the parse tree
	 */
	void enterMul(CompShParser.MulContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Mul}
	 * labeled alternative in {@link CompShParser#exprMult}.
	 * @param ctx the parse tree
	 */
	void exitMul(CompShParser.MulContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ToAtom}
	 * labeled alternative in {@link CompShParser#exprMult}.
	 * @param ctx the parse tree
	 */
	void enterToAtom(CompShParser.ToAtomContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ToAtom}
	 * labeled alternative in {@link CompShParser#exprMult}.
	 * @param ctx the parse tree
	 */
	void exitToAtom(CompShParser.ToAtomContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Parens}
	 * labeled alternative in {@link CompShParser#exprAtom}.
	 * @param ctx the parse tree
	 */
	void enterParens(CompShParser.ParensContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Parens}
	 * labeled alternative in {@link CompShParser#exprAtom}.
	 * @param ctx the parse tree
	 */
	void exitParens(CompShParser.ParensContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Integer}
	 * labeled alternative in {@link CompShParser#exprAtom}.
	 * @param ctx the parse tree
	 */
	void enterInteger(CompShParser.IntegerContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Integer}
	 * labeled alternative in {@link CompShParser#exprAtom}.
	 * @param ctx the parse tree
	 */
	void exitInteger(CompShParser.IntegerContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Real}
	 * labeled alternative in {@link CompShParser#exprAtom}.
	 * @param ctx the parse tree
	 */
	void enterReal(CompShParser.RealContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Real}
	 * labeled alternative in {@link CompShParser#exprAtom}.
	 * @param ctx the parse tree
	 */
	void exitReal(CompShParser.RealContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Text}
	 * labeled alternative in {@link CompShParser#exprAtom}.
	 * @param ctx the parse tree
	 */
	void enterText(CompShParser.TextContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Text}
	 * labeled alternative in {@link CompShParser#exprAtom}.
	 * @param ctx the parse tree
	 */
	void exitText(CompShParser.TextContext ctx);
}