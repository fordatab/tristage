// Generated from C:/Users/ugcir/Downloads/Project-3-20250530T065136Z-1-001/Project-3/tiger.g4 by ANTLR 4.12.0
package tiger.antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link tigerParser}.
 */
public interface tigerListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link tigerParser#tiger_program}.
	 * @param ctx the parse tree
	 */
	void enterTiger_program(tigerParser.Tiger_programContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#tiger_program}.
	 * @param ctx the parse tree
	 */
	void exitTiger_program(tigerParser.Tiger_programContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#declaration_segment}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration_segment(tigerParser.Declaration_segmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#declaration_segment}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration_segment(tigerParser.Declaration_segmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#var_declaration}.
	 * @param ctx the parse tree
	 */
	void enterVar_declaration(tigerParser.Var_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#var_declaration}.
	 * @param ctx the parse tree
	 */
	void exitVar_declaration(tigerParser.Var_declarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#funct_declaration}.
	 * @param ctx the parse tree
	 */
	void enterFunct_declaration(tigerParser.Funct_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#funct_declaration}.
	 * @param ctx the parse tree
	 */
	void exitFunct_declaration(tigerParser.Funct_declarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(tigerParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(tigerParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#type_id}.
	 * @param ctx the parse tree
	 */
	void enterType_id(tigerParser.Type_idContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#type_id}.
	 * @param ctx the parse tree
	 */
	void exitType_id(tigerParser.Type_idContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#id_list}.
	 * @param ctx the parse tree
	 */
	void enterId_list(tigerParser.Id_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#id_list}.
	 * @param ctx the parse tree
	 */
	void exitId_list(tigerParser.Id_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#param_list}.
	 * @param ctx the parse tree
	 */
	void enterParam_list(tigerParser.Param_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#param_list}.
	 * @param ctx the parse tree
	 */
	void exitParam_list(tigerParser.Param_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#param}.
	 * @param ctx the parse tree
	 */
	void enterParam(tigerParser.ParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#param}.
	 * @param ctx the parse tree
	 */
	void exitParam(tigerParser.ParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#stat_seq}.
	 * @param ctx the parse tree
	 */
	void enterStat_seq(tigerParser.Stat_seqContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#stat_seq}.
	 * @param ctx the parse tree
	 */
	void exitStat_seq(tigerParser.Stat_seqContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterStat(tigerParser.StatContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitStat(tigerParser.StatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code assignStat}
	 * labeled alternative in {@link tigerParser#idStatTail}.
	 * @param ctx the parse tree
	 */
	void enterAssignStat(tigerParser.AssignStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code assignStat}
	 * labeled alternative in {@link tigerParser#idStatTail}.
	 * @param ctx the parse tree
	 */
	void exitAssignStat(tigerParser.AssignStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayAssign}
	 * labeled alternative in {@link tigerParser#idStatTail}.
	 * @param ctx the parse tree
	 */
	void enterArrayAssign(tigerParser.ArrayAssignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayAssign}
	 * labeled alternative in {@link tigerParser#idStatTail}.
	 * @param ctx the parse tree
	 */
	void exitArrayAssign(tigerParser.ArrayAssignContext ctx);
	/**
	 * Enter a parse tree produced by the {@code callStat}
	 * labeled alternative in {@link tigerParser#idStatTail}.
	 * @param ctx the parse tree
	 */
	void enterCallStat(tigerParser.CallStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code callStat}
	 * labeled alternative in {@link tigerParser#idStatTail}.
	 * @param ctx the parse tree
	 */
	void exitCallStat(tigerParser.CallStatContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(tigerParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(tigerParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#orExpr}.
	 * @param ctx the parse tree
	 */
	void enterOrExpr(tigerParser.OrExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#orExpr}.
	 * @param ctx the parse tree
	 */
	void exitOrExpr(tigerParser.OrExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#andExpr}.
	 * @param ctx the parse tree
	 */
	void enterAndExpr(tigerParser.AndExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#andExpr}.
	 * @param ctx the parse tree
	 */
	void exitAndExpr(tigerParser.AndExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#relExpr}.
	 * @param ctx the parse tree
	 */
	void enterRelExpr(tigerParser.RelExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#relExpr}.
	 * @param ctx the parse tree
	 */
	void exitRelExpr(tigerParser.RelExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#addExpr}.
	 * @param ctx the parse tree
	 */
	void enterAddExpr(tigerParser.AddExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#addExpr}.
	 * @param ctx the parse tree
	 */
	void exitAddExpr(tigerParser.AddExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#mulExpr}.
	 * @param ctx the parse tree
	 */
	void enterMulExpr(tigerParser.MulExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#mulExpr}.
	 * @param ctx the parse tree
	 */
	void exitMulExpr(tigerParser.MulExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#unaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterUnaryExpr(tigerParser.UnaryExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#unaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitUnaryExpr(tigerParser.UnaryExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPrimary(tigerParser.PrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPrimary(tigerParser.PrimaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code callExpr}
	 * labeled alternative in {@link tigerParser#primaryTail}.
	 * @param ctx the parse tree
	 */
	void enterCallExpr(tigerParser.CallExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code callExpr}
	 * labeled alternative in {@link tigerParser#primaryTail}.
	 * @param ctx the parse tree
	 */
	void exitCallExpr(tigerParser.CallExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code varOrArray}
	 * labeled alternative in {@link tigerParser#primaryTail}.
	 * @param ctx the parse tree
	 */
	void enterVarOrArray(tigerParser.VarOrArrayContext ctx);
	/**
	 * Exit a parse tree produced by the {@code varOrArray}
	 * labeled alternative in {@link tigerParser#primaryTail}.
	 * @param ctx the parse tree
	 */
	void exitVarOrArray(tigerParser.VarOrArrayContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#relOp}.
	 * @param ctx the parse tree
	 */
	void enterRelOp(tigerParser.RelOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#relOp}.
	 * @param ctx the parse tree
	 */
	void exitRelOp(tigerParser.RelOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#expr_list}.
	 * @param ctx the parse tree
	 */
	void enterExpr_list(tigerParser.Expr_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#expr_list}.
	 * @param ctx the parse tree
	 */
	void exitExpr_list(tigerParser.Expr_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#lvalue}.
	 * @param ctx the parse tree
	 */
	void enterLvalue(tigerParser.LvalueContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#lvalue}.
	 * @param ctx the parse tree
	 */
	void exitLvalue(tigerParser.LvalueContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#lvalue_tail}.
	 * @param ctx the parse tree
	 */
	void enterLvalue_tail(tigerParser.Lvalue_tailContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#lvalue_tail}.
	 * @param ctx the parse tree
	 */
	void exitLvalue_tail(tigerParser.Lvalue_tailContext ctx);
	/**
	 * Enter a parse tree produced by {@link tigerParser#constval}.
	 * @param ctx the parse tree
	 */
	void enterConstval(tigerParser.ConstvalContext ctx);
	/**
	 * Exit a parse tree produced by {@link tigerParser#constval}.
	 * @param ctx the parse tree
	 */
	void exitConstval(tigerParser.ConstvalContext ctx);
}