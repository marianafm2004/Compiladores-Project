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
	 * Enter a parse tree produced by the {@code StatAssignment}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterStatAssignment(CompShParser.StatAssignmentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatAssignment}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitStatAssignment(CompShParser.StatAssignmentContext ctx);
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
	 * Enter a parse tree produced by the {@code AssignmentDefault}
	 * labeled alternative in {@link CompShParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentDefault(CompShParser.AssignmentDefaultContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AssignmentDefault}
	 * labeled alternative in {@link CompShParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentDefault(CompShParser.AssignmentDefaultContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AssignmentDeclare}
	 * labeled alternative in {@link CompShParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentDeclare(CompShParser.AssignmentDeclareContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AssignmentDeclare}
	 * labeled alternative in {@link CompShParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentDeclare(CompShParser.AssignmentDeclareContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AssignmentExpr}
	 * labeled alternative in {@link CompShParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentExpr(CompShParser.AssignmentExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AssignmentExpr}
	 * labeled alternative in {@link CompShParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentExpr(CompShParser.AssignmentExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprPipeAssignment}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprPipeAssignment(CompShParser.ExprPipeAssignmentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprPipeAssignment}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprPipeAssignment(CompShParser.ExprPipeAssignmentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprConvert}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprConvert(CompShParser.ExprConvertContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprConvert}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprConvert(CompShParser.ExprConvertContext ctx);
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
	 * Enter a parse tree produced by the {@code ExprPipeCast}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprPipeCast(CompShParser.ExprPipeCastContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprPipeCast}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprPipeCast(CompShParser.ExprPipeCastContext ctx);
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
	 * Enter a parse tree produced by the {@code PipePrograma}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterPipePrograma(CompShParser.PipeProgramaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PipePrograma}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitPipePrograma(CompShParser.PipeProgramaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprPipeInputCast}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprPipeInputCast(CompShParser.ExprPipeInputCastContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprPipeInputCast}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprPipeInputCast(CompShParser.ExprPipeInputCastContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprPipeInputOuput}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprPipeInputOuput(CompShParser.ExprPipeInputOuputContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprPipeInputOuput}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprPipeInputOuput(CompShParser.ExprPipeInputOuputContext ctx);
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
	 * Enter a parse tree produced by the {@code ExprPipeOutput}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprPipeOutput(CompShParser.ExprPipeOutputContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprPipeOutput}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprPipeOutput(CompShParser.ExprPipeOutputContext ctx);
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
	 * Enter a parse tree produced by the {@code ExprPipeExpr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprPipeExpr(CompShParser.ExprPipeExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprPipeExpr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprPipeExpr(CompShParser.ExprPipeExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PipeSimples}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterPipeSimples(CompShParser.PipeSimplesContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PipeSimples}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitPipeSimples(CompShParser.PipeSimplesContext ctx);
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
	 * Enter a parse tree produced by the {@code ProgramCreation}
	 * labeled alternative in {@link CompShParser#program_expr}.
	 * @param ctx the parse tree
	 */
	void enterProgramCreation(CompShParser.ProgramCreationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ProgramCreation}
	 * labeled alternative in {@link CompShParser#program_expr}.
	 * @param ctx the parse tree
	 */
	void exitProgramCreation(CompShParser.ProgramCreationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ProgramVariable}
	 * labeled alternative in {@link CompShParser#program_expr}.
	 * @param ctx the parse tree
	 */
	void enterProgramVariable(CompShParser.ProgramVariableContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ProgramVariable}
	 * labeled alternative in {@link CompShParser#program_expr}.
	 * @param ctx the parse tree
	 */
	void exitProgramVariable(CompShParser.ProgramVariableContext ctx);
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
	/**
	 * Enter a parse tree produced by the {@code Stdout}
	 * labeled alternative in {@link CompShParser#output}.
	 * @param ctx the parse tree
	 */
	void enterStdout(CompShParser.StdoutContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Stdout}
	 * labeled alternative in {@link CompShParser#output}.
	 * @param ctx the parse tree
	 */
	void exitStdout(CompShParser.StdoutContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Stderr}
	 * labeled alternative in {@link CompShParser#output}.
	 * @param ctx the parse tree
	 */
	void enterStderr(CompShParser.StderrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Stderr}
	 * labeled alternative in {@link CompShParser#output}.
	 * @param ctx the parse tree
	 */
	void exitStderr(CompShParser.StderrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Stdin}
	 * labeled alternative in {@link CompShParser#input}.
	 * @param ctx the parse tree
	 */
	void enterStdin(CompShParser.StdinContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Stdin}
	 * labeled alternative in {@link CompShParser#input}.
	 * @param ctx the parse tree
	 */
	void exitStdin(CompShParser.StdinContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TypeCast}
	 * labeled alternative in {@link CompShParser#cast}.
	 * @param ctx the parse tree
	 */
	void enterTypeCast(CompShParser.TypeCastContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TypeCast}
	 * labeled alternative in {@link CompShParser#cast}.
	 * @param ctx the parse tree
	 */
	void exitTypeCast(CompShParser.TypeCastContext ctx);
}