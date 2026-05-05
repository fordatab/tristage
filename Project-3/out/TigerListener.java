// Generated from tiger.g4 by ANTLR 4.12.0
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link TigerParser}.
 */
public interface TigerListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link TigerParser#tiger_program}.
	 * @param ctx the parse tree
	 */
	void enterTiger_program(TigerParser.Tiger_programContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#tiger_program}.
	 * @param ctx the parse tree
	 */
	void exitTiger_program(TigerParser.Tiger_programContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#declaration_segment}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration_segment(TigerParser.Declaration_segmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#declaration_segment}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration_segment(TigerParser.Declaration_segmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#var_declaration}.
	 * @param ctx the parse tree
	 */
	void enterVar_declaration(TigerParser.Var_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#var_declaration}.
	 * @param ctx the parse tree
	 */
	void exitVar_declaration(TigerParser.Var_declarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#funct_declaration}.
	 * @param ctx the parse tree
	 */
	void enterFunct_declaration(TigerParser.Funct_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#funct_declaration}.
	 * @param ctx the parse tree
	 */
	void exitFunct_declaration(TigerParser.Funct_declarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(TigerParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(TigerParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#type_id}.
	 * @param ctx the parse tree
	 */
	void enterType_id(TigerParser.Type_idContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#type_id}.
	 * @param ctx the parse tree
	 */
	void exitType_id(TigerParser.Type_idContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#id_list}.
	 * @param ctx the parse tree
	 */
	void enterId_list(TigerParser.Id_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#id_list}.
	 * @param ctx the parse tree
	 */
	void exitId_list(TigerParser.Id_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#param_list}.
	 * @param ctx the parse tree
	 */
	void enterParam_list(TigerParser.Param_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#param_list}.
	 * @param ctx the parse tree
	 */
	void exitParam_list(TigerParser.Param_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#param}.
	 * @param ctx the parse tree
	 */
	void enterParam(TigerParser.ParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#param}.
	 * @param ctx the parse tree
	 */
	void exitParam(TigerParser.ParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#stat_seq}.
	 * @param ctx the parse tree
	 */
	void enterStat_seq(TigerParser.Stat_seqContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#stat_seq}.
	 * @param ctx the parse tree
	 */
	void exitStat_seq(TigerParser.Stat_seqContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterStat(TigerParser.StatContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitStat(TigerParser.StatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code assignStat}
	 * labeled alternative in {@link TigerParser#idStatTail}.
	 * @param ctx the parse tree
	 */
	void enterAssignStat(TigerParser.AssignStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code assignStat}
	 * labeled alternative in {@link TigerParser#idStatTail}.
	 * @param ctx the parse tree
	 */
	void exitAssignStat(TigerParser.AssignStatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayAssign}
	 * labeled alternative in {@link TigerParser#idStatTail}.
	 * @param ctx the parse tree
	 */
	void enterArrayAssign(TigerParser.ArrayAssignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayAssign}
	 * labeled alternative in {@link TigerParser#idStatTail}.
	 * @param ctx the parse tree
	 */
	void exitArrayAssign(TigerParser.ArrayAssignContext ctx);
	/**
	 * Enter a parse tree produced by the {@code callStat}
	 * labeled alternative in {@link TigerParser#idStatTail}.
	 * @param ctx the parse tree
	 */
	void enterCallStat(TigerParser.CallStatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code callStat}
	 * labeled alternative in {@link TigerParser#idStatTail}.
	 * @param ctx the parse tree
	 */
	void exitCallStat(TigerParser.CallStatContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(TigerParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(TigerParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#orExpr}.
	 * @param ctx the parse tree
	 */
	void enterOrExpr(TigerParser.OrExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#orExpr}.
	 * @param ctx the parse tree
	 */
	void exitOrExpr(TigerParser.OrExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#andExpr}.
	 * @param ctx the parse tree
	 */
	void enterAndExpr(TigerParser.AndExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#andExpr}.
	 * @param ctx the parse tree
	 */
	void exitAndExpr(TigerParser.AndExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#relExpr}.
	 * @param ctx the parse tree
	 */
	void enterRelExpr(TigerParser.RelExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#relExpr}.
	 * @param ctx the parse tree
	 */
	void exitRelExpr(TigerParser.RelExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#addExpr}.
	 * @param ctx the parse tree
	 */
	void enterAddExpr(TigerParser.AddExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#addExpr}.
	 * @param ctx the parse tree
	 */
	void exitAddExpr(TigerParser.AddExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#mulExpr}.
	 * @param ctx the parse tree
	 */
	void enterMulExpr(TigerParser.MulExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#mulExpr}.
	 * @param ctx the parse tree
	 */
	void exitMulExpr(TigerParser.MulExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#unaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterUnaryExpr(TigerParser.UnaryExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#unaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitUnaryExpr(TigerParser.UnaryExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPrimary(TigerParser.PrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPrimary(TigerParser.PrimaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code callExpr}
	 * labeled alternative in {@link TigerParser#primaryTail}.
	 * @param ctx the parse tree
	 */
	void enterCallExpr(TigerParser.CallExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code callExpr}
	 * labeled alternative in {@link TigerParser#primaryTail}.
	 * @param ctx the parse tree
	 */
	void exitCallExpr(TigerParser.CallExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code varOrArray}
	 * labeled alternative in {@link TigerParser#primaryTail}.
	 * @param ctx the parse tree
	 */
	void enterVarOrArray(TigerParser.VarOrArrayContext ctx);
	/**
	 * Exit a parse tree produced by the {@code varOrArray}
	 * labeled alternative in {@link TigerParser#primaryTail}.
	 * @param ctx the parse tree
	 */
	void exitVarOrArray(TigerParser.VarOrArrayContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#relOp}.
	 * @param ctx the parse tree
	 */
	void enterRelOp(TigerParser.RelOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#relOp}.
	 * @param ctx the parse tree
	 */
	void exitRelOp(TigerParser.RelOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#expr_list}.
	 * @param ctx the parse tree
	 */
	void enterExpr_list(TigerParser.Expr_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#expr_list}.
	 * @param ctx the parse tree
	 */
	void exitExpr_list(TigerParser.Expr_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#lvalue}.
	 * @param ctx the parse tree
	 */
	void enterLvalue(TigerParser.LvalueContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#lvalue}.
	 * @param ctx the parse tree
	 */
	void exitLvalue(TigerParser.LvalueContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#lvalue_tail}.
	 * @param ctx the parse tree
	 */
	void enterLvalue_tail(TigerParser.Lvalue_tailContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#lvalue_tail}.
	 * @param ctx the parse tree
	 */
	void exitLvalue_tail(TigerParser.Lvalue_tailContext ctx);
	/**
	 * Enter a parse tree produced by {@link TigerParser#constval}.
	 * @param ctx the parse tree
	 */
	void enterConstval(TigerParser.ConstvalContext ctx);
	/**
	 * Exit a parse tree produced by {@link TigerParser#constval}.
	 * @param ctx the parse tree
	 */
	void exitConstval(TigerParser.ConstvalContext ctx);
}