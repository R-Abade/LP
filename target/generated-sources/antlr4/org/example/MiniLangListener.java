// Generated from MiniLang.g4 by ANTLR 4.13.1

package org.example;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MiniLangParser}.
 */
public interface MiniLangListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(MiniLangParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(MiniLangParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#mainStart}.
	 * @param ctx the parse tree
	 */
	void enterMainStart(MiniLangParser.MainStartContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#mainStart}.
	 * @param ctx the parse tree
	 */
	void exitMainStart(MiniLangParser.MainStartContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#codeBlock}.
	 * @param ctx the parse tree
	 */
	void enterCodeBlock(MiniLangParser.CodeBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#codeBlock}.
	 * @param ctx the parse tree
	 */
	void exitCodeBlock(MiniLangParser.CodeBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#code}.
	 * @param ctx the parse tree
	 */
	void enterCode(MiniLangParser.CodeContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#code}.
	 * @param ctx the parse tree
	 */
	void exitCode(MiniLangParser.CodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleDeclaration}
	 * labeled alternative in {@link MiniLangParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterSimpleDeclaration(MiniLangParser.SimpleDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleDeclaration}
	 * labeled alternative in {@link MiniLangParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitSimpleDeclaration(MiniLangParser.SimpleDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code listDeclaration}
	 * labeled alternative in {@link MiniLangParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterListDeclaration(MiniLangParser.ListDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code listDeclaration}
	 * labeled alternative in {@link MiniLangParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitListDeclaration(MiniLangParser.ListDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayDeclaration}
	 * labeled alternative in {@link MiniLangParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterArrayDeclaration(MiniLangParser.ArrayDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayDeclaration}
	 * labeled alternative in {@link MiniLangParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitArrayDeclaration(MiniLangParser.ArrayDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code matrixDeclarationStmt}
	 * labeled alternative in {@link MiniLangParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterMatrixDeclarationStmt(MiniLangParser.MatrixDeclarationStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code matrixDeclarationStmt}
	 * labeled alternative in {@link MiniLangParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitMatrixDeclarationStmt(MiniLangParser.MatrixDeclarationStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code matrixDeclarationNew}
	 * labeled alternative in {@link MiniLangParser#matrixDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMatrixDeclarationNew(MiniLangParser.MatrixDeclarationNewContext ctx);
	/**
	 * Exit a parse tree produced by the {@code matrixDeclarationNew}
	 * labeled alternative in {@link MiniLangParser#matrixDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMatrixDeclarationNew(MiniLangParser.MatrixDeclarationNewContext ctx);
	/**
	 * Enter a parse tree produced by the {@code matrixDeclarationInit}
	 * labeled alternative in {@link MiniLangParser#matrixDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMatrixDeclarationInit(MiniLangParser.MatrixDeclarationInitContext ctx);
	/**
	 * Exit a parse tree produced by the {@code matrixDeclarationInit}
	 * labeled alternative in {@link MiniLangParser#matrixDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMatrixDeclarationInit(MiniLangParser.MatrixDeclarationInitContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#variableList}.
	 * @param ctx the parse tree
	 */
	void enterVariableList(MiniLangParser.VariableListContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#variableList}.
	 * @param ctx the parse tree
	 */
	void exitVariableList(MiniLangParser.VariableListContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(MiniLangParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(MiniLangParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#variable}.
	 * @param ctx the parse tree
	 */
	void enterVariable(MiniLangParser.VariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#variable}.
	 * @param ctx the parse tree
	 */
	void exitVariable(MiniLangParser.VariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#arraySize}.
	 * @param ctx the parse tree
	 */
	void enterArraySize(MiniLangParser.ArraySizeContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#arraySize}.
	 * @param ctx the parse tree
	 */
	void exitArraySize(MiniLangParser.ArraySizeContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#arrayAssignment}.
	 * @param ctx the parse tree
	 */
	void enterArrayAssignment(MiniLangParser.ArrayAssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#arrayAssignment}.
	 * @param ctx the parse tree
	 */
	void exitArrayAssignment(MiniLangParser.ArrayAssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#arrayLine}.
	 * @param ctx the parse tree
	 */
	void enterArrayLine(MiniLangParser.ArrayLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#arrayLine}.
	 * @param ctx the parse tree
	 */
	void exitArrayLine(MiniLangParser.ArrayLineContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleAssignment}
	 * labeled alternative in {@link MiniLangParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterSimpleAssignment(MiniLangParser.SimpleAssignmentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleAssignment}
	 * labeled alternative in {@link MiniLangParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitSimpleAssignment(MiniLangParser.SimpleAssignmentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code assignmentWithDeclaration}
	 * labeled alternative in {@link MiniLangParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentWithDeclaration(MiniLangParser.AssignmentWithDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code assignmentWithDeclaration}
	 * labeled alternative in {@link MiniLangParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentWithDeclaration(MiniLangParser.AssignmentWithDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#whileLoop}.
	 * @param ctx the parse tree
	 */
	void enterWhileLoop(MiniLangParser.WhileLoopContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#whileLoop}.
	 * @param ctx the parse tree
	 */
	void exitWhileLoop(MiniLangParser.WhileLoopContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#forLoop}.
	 * @param ctx the parse tree
	 */
	void enterForLoop(MiniLangParser.ForLoopContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#forLoop}.
	 * @param ctx the parse tree
	 */
	void exitForLoop(MiniLangParser.ForLoopContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#forAssignment}.
	 * @param ctx the parse tree
	 */
	void enterForAssignment(MiniLangParser.ForAssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#forAssignment}.
	 * @param ctx the parse tree
	 */
	void exitForAssignment(MiniLangParser.ForAssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#ifExpression}.
	 * @param ctx the parse tree
	 */
	void enterIfExpression(MiniLangParser.IfExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#ifExpression}.
	 * @param ctx the parse tree
	 */
	void exitIfExpression(MiniLangParser.IfExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#elseIfPart}.
	 * @param ctx the parse tree
	 */
	void enterElseIfPart(MiniLangParser.ElseIfPartContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#elseIfPart}.
	 * @param ctx the parse tree
	 */
	void exitElseIfPart(MiniLangParser.ElseIfPartContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#elsePart}.
	 * @param ctx the parse tree
	 */
	void enterElsePart(MiniLangParser.ElsePartContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#elsePart}.
	 * @param ctx the parse tree
	 */
	void exitElsePart(MiniLangParser.ElsePartContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#orExpression}.
	 * @param ctx the parse tree
	 */
	void enterOrExpression(MiniLangParser.OrExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#orExpression}.
	 * @param ctx the parse tree
	 */
	void exitOrExpression(MiniLangParser.OrExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#andExpression}.
	 * @param ctx the parse tree
	 */
	void enterAndExpression(MiniLangParser.AndExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#andExpression}.
	 * @param ctx the parse tree
	 */
	void exitAndExpression(MiniLangParser.AndExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code notExpr}
	 * labeled alternative in {@link MiniLangParser#notExpression}.
	 * @param ctx the parse tree
	 */
	void enterNotExpr(MiniLangParser.NotExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code notExpr}
	 * labeled alternative in {@link MiniLangParser#notExpression}.
	 * @param ctx the parse tree
	 */
	void exitNotExpr(MiniLangParser.NotExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code notPassthrough}
	 * labeled alternative in {@link MiniLangParser#notExpression}.
	 * @param ctx the parse tree
	 */
	void enterNotPassthrough(MiniLangParser.NotPassthroughContext ctx);
	/**
	 * Exit a parse tree produced by the {@code notPassthrough}
	 * labeled alternative in {@link MiniLangParser#notExpression}.
	 * @param ctx the parse tree
	 */
	void exitNotPassthrough(MiniLangParser.NotPassthroughContext ctx);
	/**
	 * Enter a parse tree produced by the {@code relational}
	 * labeled alternative in {@link MiniLangParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void enterRelational(MiniLangParser.RelationalContext ctx);
	/**
	 * Exit a parse tree produced by the {@code relational}
	 * labeled alternative in {@link MiniLangParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void exitRelational(MiniLangParser.RelationalContext ctx);
	/**
	 * Enter a parse tree produced by the {@code relationalPassthrough}
	 * labeled alternative in {@link MiniLangParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void enterRelationalPassthrough(MiniLangParser.RelationalPassthroughContext ctx);
	/**
	 * Exit a parse tree produced by the {@code relationalPassthrough}
	 * labeled alternative in {@link MiniLangParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void exitRelationalPassthrough(MiniLangParser.RelationalPassthroughContext ctx);
	/**
	 * Enter a parse tree produced by the {@code mathPassthrough}
	 * labeled alternative in {@link MiniLangParser#mathExpression}.
	 * @param ctx the parse tree
	 */
	void enterMathPassthrough(MiniLangParser.MathPassthroughContext ctx);
	/**
	 * Exit a parse tree produced by the {@code mathPassthrough}
	 * labeled alternative in {@link MiniLangParser#mathExpression}.
	 * @param ctx the parse tree
	 */
	void exitMathPassthrough(MiniLangParser.MathPassthroughContext ctx);
	/**
	 * Enter a parse tree produced by the {@code addSub}
	 * labeled alternative in {@link MiniLangParser#mathExpression}.
	 * @param ctx the parse tree
	 */
	void enterAddSub(MiniLangParser.AddSubContext ctx);
	/**
	 * Exit a parse tree produced by the {@code addSub}
	 * labeled alternative in {@link MiniLangParser#mathExpression}.
	 * @param ctx the parse tree
	 */
	void exitAddSub(MiniLangParser.AddSubContext ctx);
	/**
	 * Enter a parse tree produced by the {@code termPassthrough}
	 * labeled alternative in {@link MiniLangParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTermPassthrough(MiniLangParser.TermPassthroughContext ctx);
	/**
	 * Exit a parse tree produced by the {@code termPassthrough}
	 * labeled alternative in {@link MiniLangParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTermPassthrough(MiniLangParser.TermPassthroughContext ctx);
	/**
	 * Enter a parse tree produced by the {@code mulDiv}
	 * labeled alternative in {@link MiniLangParser#term}.
	 * @param ctx the parse tree
	 */
	void enterMulDiv(MiniLangParser.MulDivContext ctx);
	/**
	 * Exit a parse tree produced by the {@code mulDiv}
	 * labeled alternative in {@link MiniLangParser#term}.
	 * @param ctx the parse tree
	 */
	void exitMulDiv(MiniLangParser.MulDivContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parentheses}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterParentheses(MiniLangParser.ParenthesesContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parentheses}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitParentheses(MiniLangParser.ParenthesesContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numberFactor}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterNumberFactor(MiniLangParser.NumberFactorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numberFactor}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitNumberFactor(MiniLangParser.NumberFactorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code variableFactor}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterVariableFactor(MiniLangParser.VariableFactorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code variableFactor}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitVariableFactor(MiniLangParser.VariableFactorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code booleanTrue}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterBooleanTrue(MiniLangParser.BooleanTrueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code booleanTrue}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitBooleanTrue(MiniLangParser.BooleanTrueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code booleanFalse}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterBooleanFalse(MiniLangParser.BooleanFalseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code booleanFalse}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitBooleanFalse(MiniLangParser.BooleanFalseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code stringFactor}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterStringFactor(MiniLangParser.StringFactorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code stringFactor}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitStringFactor(MiniLangParser.StringFactorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code charFactor}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterCharFactor(MiniLangParser.CharFactorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code charFactor}
	 * labeled alternative in {@link MiniLangParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitCharFactor(MiniLangParser.CharFactorContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#number}.
	 * @param ctx the parse tree
	 */
	void enterNumber(MiniLangParser.NumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#number}.
	 * @param ctx the parse tree
	 */
	void exitNumber(MiniLangParser.NumberContext ctx);
}