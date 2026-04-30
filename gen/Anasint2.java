// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Parser/Gemini-2.5-pro/R/src/Anasint2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class Anasint2 extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		VARIABLES=1, ASSIGNMENTS=2, APPEND=3, ADD=4, MINUS=5, TIMES=6, AND=7, 
		OR=8, NOT=9, HLIST=10, ILIST=11, BLIST=12, INTEGER_TYPE=13, BOOLEAN_TYPE=14, 
		BOOLEAN=15, INTEGER=16, ID=17, ASSIGN=18, LPAREN=19, RPAREN=20, LBRACK=21, 
		RBRACK=22, COMMA=23, SEMICOLON=24, WS=25, COMMENT=26;
	public static final int
		RULE_program = 0, RULE_variables_section = 1, RULE_assignments_section = 2, 
		RULE_declaration = 3, RULE_type_specifier = 4, RULE_id_list = 5, RULE_assignment = 6, 
		RULE_expression = 7, RULE_integer_expression = 8, RULE_boolean_expression = 9, 
		RULE_list_expression = 10, RULE_list_literal = 11, RULE_list_elements = 12, 
		RULE_element = 13;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "variables_section", "assignments_section", "declaration", 
			"type_specifier", "id_list", "assignment", "expression", "integer_expression", 
			"boolean_expression", "list_expression", "list_literal", "list_elements", 
			"element"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'VARIABLES'", "'ASSIGNMENTS'", "'append'", "'add'", "'minus'", 
			"'times'", "'and'", "'or'", "'not'", "'HList'", "'IList'", "'BList'", 
			"'Integer'", "'Boolean'", null, null, null, "'='", "'('", "')'", "'['", 
			"']'", "','", "';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "VARIABLES", "ASSIGNMENTS", "APPEND", "ADD", "MINUS", "TIMES", 
			"AND", "OR", "NOT", "HLIST", "ILIST", "BLIST", "INTEGER_TYPE", "BOOLEAN_TYPE", 
			"BOOLEAN", "INTEGER", "ID", "ASSIGN", "LPAREN", "RPAREN", "LBRACK", "RBRACK", 
			"COMMA", "SEMICOLON", "WS", "COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Anasint2.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public Anasint2(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public Variables_sectionContext variables_section() {
			return getRuleContext(Variables_sectionContext.class,0);
		}
		public Assignments_sectionContext assignments_section() {
			return getRuleContext(Assignments_sectionContext.class,0);
		}
		public TerminalNode EOF() { return getToken(Anasint2.EOF, 0); }
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(28);
			variables_section();
			setState(29);
			assignments_section();
			setState(30);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Variables_sectionContext extends ParserRuleContext {
		public TerminalNode VARIABLES() { return getToken(Anasint2.VARIABLES, 0); }
		public List<DeclarationContext> declaration() {
			return getRuleContexts(DeclarationContext.class);
		}
		public DeclarationContext declaration(int i) {
			return getRuleContext(DeclarationContext.class,i);
		}
		public Variables_sectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variables_section; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterVariables_section(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitVariables_section(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitVariables_section(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Variables_sectionContext variables_section() throws RecognitionException {
		Variables_sectionContext _localctx = new Variables_sectionContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_variables_section);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(32);
			match(VARIABLES);
			setState(34); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(33);
				declaration();
				}
				}
				setState(36); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 31744L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Assignments_sectionContext extends ParserRuleContext {
		public TerminalNode ASSIGNMENTS() { return getToken(Anasint2.ASSIGNMENTS, 0); }
		public List<AssignmentContext> assignment() {
			return getRuleContexts(AssignmentContext.class);
		}
		public AssignmentContext assignment(int i) {
			return getRuleContext(AssignmentContext.class,i);
		}
		public Assignments_sectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignments_section; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterAssignments_section(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitAssignments_section(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitAssignments_section(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Assignments_sectionContext assignments_section() throws RecognitionException {
		Assignments_sectionContext _localctx = new Assignments_sectionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_assignments_section);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(38);
			match(ASSIGNMENTS);
			setState(40); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(39);
				assignment();
				}
				}
				setState(42); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==ID );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationContext extends ParserRuleContext {
		public Type_specifierContext type_specifier() {
			return getRuleContext(Type_specifierContext.class,0);
		}
		public Id_listContext id_list() {
			return getRuleContext(Id_listContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Anasint2.SEMICOLON, 0); }
		public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_declaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(44);
			type_specifier();
			setState(45);
			id_list();
			setState(46);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_specifierContext extends ParserRuleContext {
		public TerminalNode HLIST() { return getToken(Anasint2.HLIST, 0); }
		public TerminalNode ILIST() { return getToken(Anasint2.ILIST, 0); }
		public TerminalNode BLIST() { return getToken(Anasint2.BLIST, 0); }
		public TerminalNode INTEGER_TYPE() { return getToken(Anasint2.INTEGER_TYPE, 0); }
		public TerminalNode BOOLEAN_TYPE() { return getToken(Anasint2.BOOLEAN_TYPE, 0); }
		public Type_specifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_specifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterType_specifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitType_specifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitType_specifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_specifierContext type_specifier() throws RecognitionException {
		Type_specifierContext _localctx = new Type_specifierContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_type_specifier);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(48);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 31744L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Id_listContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(Anasint2.ID); }
		public TerminalNode ID(int i) {
			return getToken(Anasint2.ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Anasint2.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Anasint2.COMMA, i);
		}
		public Id_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_id_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterId_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitId_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitId_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Id_listContext id_list() throws RecognitionException {
		Id_listContext _localctx = new Id_listContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_id_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(50);
			match(ID);
			setState(55);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(51);
				match(COMMA);
				setState(52);
				match(ID);
				}
				}
				setState(57);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(Anasint2.ID, 0); }
		public TerminalNode ASSIGN() { return getToken(Anasint2.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Anasint2.SEMICOLON, 0); }
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterAssignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitAssignment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitAssignment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_assignment);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(58);
			match(ID);
			setState(59);
			match(ASSIGN);
			setState(60);
			expression();
			setState(61);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public Integer_expressionContext integer_expression() {
			return getRuleContext(Integer_expressionContext.class,0);
		}
		public Boolean_expressionContext boolean_expression() {
			return getRuleContext(Boolean_expressionContext.class,0);
		}
		public List_expressionContext list_expression() {
			return getRuleContext(List_expressionContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_expression);
		try {
			setState(66);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(63);
				integer_expression();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(64);
				boolean_expression();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(65);
				list_expression();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Integer_expressionContext extends ParserRuleContext {
		public TerminalNode ADD() { return getToken(Anasint2.ADD, 0); }
		public TerminalNode LPAREN() { return getToken(Anasint2.LPAREN, 0); }
		public List<Integer_expressionContext> integer_expression() {
			return getRuleContexts(Integer_expressionContext.class);
		}
		public Integer_expressionContext integer_expression(int i) {
			return getRuleContext(Integer_expressionContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(Anasint2.COMMA, 0); }
		public TerminalNode RPAREN() { return getToken(Anasint2.RPAREN, 0); }
		public TerminalNode MINUS() { return getToken(Anasint2.MINUS, 0); }
		public TerminalNode TIMES() { return getToken(Anasint2.TIMES, 0); }
		public TerminalNode INTEGER() { return getToken(Anasint2.INTEGER, 0); }
		public TerminalNode ID() { return getToken(Anasint2.ID, 0); }
		public Integer_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_integer_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterInteger_expression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitInteger_expression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitInteger_expression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Integer_expressionContext integer_expression() throws RecognitionException {
		Integer_expressionContext _localctx = new Integer_expressionContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_integer_expression);
		try {
			setState(91);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ADD:
				enterOuterAlt(_localctx, 1);
				{
				setState(68);
				match(ADD);
				setState(69);
				match(LPAREN);
				setState(70);
				integer_expression();
				setState(71);
				match(COMMA);
				setState(72);
				integer_expression();
				setState(73);
				match(RPAREN);
				}
				break;
			case MINUS:
				enterOuterAlt(_localctx, 2);
				{
				setState(75);
				match(MINUS);
				setState(76);
				match(LPAREN);
				setState(77);
				integer_expression();
				setState(78);
				match(COMMA);
				setState(79);
				integer_expression();
				setState(80);
				match(RPAREN);
				}
				break;
			case TIMES:
				enterOuterAlt(_localctx, 3);
				{
				setState(82);
				match(TIMES);
				setState(83);
				match(LPAREN);
				setState(84);
				integer_expression();
				setState(85);
				match(COMMA);
				setState(86);
				integer_expression();
				setState(87);
				match(RPAREN);
				}
				break;
			case INTEGER:
				enterOuterAlt(_localctx, 4);
				{
				setState(89);
				match(INTEGER);
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 5);
				{
				setState(90);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Boolean_expressionContext extends ParserRuleContext {
		public TerminalNode AND() { return getToken(Anasint2.AND, 0); }
		public TerminalNode LPAREN() { return getToken(Anasint2.LPAREN, 0); }
		public List<Boolean_expressionContext> boolean_expression() {
			return getRuleContexts(Boolean_expressionContext.class);
		}
		public Boolean_expressionContext boolean_expression(int i) {
			return getRuleContext(Boolean_expressionContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(Anasint2.COMMA, 0); }
		public TerminalNode RPAREN() { return getToken(Anasint2.RPAREN, 0); }
		public TerminalNode OR() { return getToken(Anasint2.OR, 0); }
		public TerminalNode NOT() { return getToken(Anasint2.NOT, 0); }
		public TerminalNode BOOLEAN() { return getToken(Anasint2.BOOLEAN, 0); }
		public TerminalNode ID() { return getToken(Anasint2.ID, 0); }
		public Boolean_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_boolean_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterBoolean_expression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitBoolean_expression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitBoolean_expression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Boolean_expressionContext boolean_expression() throws RecognitionException {
		Boolean_expressionContext _localctx = new Boolean_expressionContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_boolean_expression);
		try {
			setState(114);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case AND:
				enterOuterAlt(_localctx, 1);
				{
				setState(93);
				match(AND);
				setState(94);
				match(LPAREN);
				setState(95);
				boolean_expression();
				setState(96);
				match(COMMA);
				setState(97);
				boolean_expression();
				setState(98);
				match(RPAREN);
				}
				break;
			case OR:
				enterOuterAlt(_localctx, 2);
				{
				setState(100);
				match(OR);
				setState(101);
				match(LPAREN);
				setState(102);
				boolean_expression();
				setState(103);
				match(COMMA);
				setState(104);
				boolean_expression();
				setState(105);
				match(RPAREN);
				}
				break;
			case NOT:
				enterOuterAlt(_localctx, 3);
				{
				setState(107);
				match(NOT);
				setState(108);
				match(LPAREN);
				setState(109);
				boolean_expression();
				setState(110);
				match(RPAREN);
				}
				break;
			case BOOLEAN:
				enterOuterAlt(_localctx, 4);
				{
				setState(112);
				match(BOOLEAN);
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 5);
				{
				setState(113);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class List_expressionContext extends ParserRuleContext {
		public TerminalNode APPEND() { return getToken(Anasint2.APPEND, 0); }
		public TerminalNode LPAREN() { return getToken(Anasint2.LPAREN, 0); }
		public List<List_expressionContext> list_expression() {
			return getRuleContexts(List_expressionContext.class);
		}
		public List_expressionContext list_expression(int i) {
			return getRuleContext(List_expressionContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(Anasint2.COMMA, 0); }
		public TerminalNode RPAREN() { return getToken(Anasint2.RPAREN, 0); }
		public List_literalContext list_literal() {
			return getRuleContext(List_literalContext.class,0);
		}
		public TerminalNode ID() { return getToken(Anasint2.ID, 0); }
		public List_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterList_expression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitList_expression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitList_expression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_expressionContext list_expression() throws RecognitionException {
		List_expressionContext _localctx = new List_expressionContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_list_expression);
		try {
			setState(125);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case APPEND:
				enterOuterAlt(_localctx, 1);
				{
				setState(116);
				match(APPEND);
				setState(117);
				match(LPAREN);
				setState(118);
				list_expression();
				setState(119);
				match(COMMA);
				setState(120);
				list_expression();
				setState(121);
				match(RPAREN);
				}
				break;
			case LBRACK:
				enterOuterAlt(_localctx, 2);
				{
				setState(123);
				list_literal();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 3);
				{
				setState(124);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class List_literalContext extends ParserRuleContext {
		public TerminalNode LBRACK() { return getToken(Anasint2.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(Anasint2.RBRACK, 0); }
		public List_elementsContext list_elements() {
			return getRuleContext(List_elementsContext.class,0);
		}
		public List_literalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterList_literal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitList_literal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitList_literal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_literalContext list_literal() throws RecognitionException {
		List_literalContext _localctx = new List_literalContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_list_literal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(127);
			match(LBRACK);
			setState(129);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 230384L) != 0)) {
				{
				setState(128);
				list_elements();
				}
			}

			setState(131);
			match(RBRACK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class List_elementsContext extends ParserRuleContext {
		public List<ElementContext> element() {
			return getRuleContexts(ElementContext.class);
		}
		public ElementContext element(int i) {
			return getRuleContext(ElementContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Anasint2.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Anasint2.COMMA, i);
		}
		public List_elementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_elements; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterList_elements(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitList_elements(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitList_elements(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_elementsContext list_elements() throws RecognitionException {
		List_elementsContext _localctx = new List_elementsContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_list_elements);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(133);
			element();
			setState(138);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(134);
				match(COMMA);
				setState(135);
				element();
				}
				}
				setState(140);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElementContext extends ParserRuleContext {
		public Integer_expressionContext integer_expression() {
			return getRuleContext(Integer_expressionContext.class,0);
		}
		public Boolean_expressionContext boolean_expression() {
			return getRuleContext(Boolean_expressionContext.class,0);
		}
		public ElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_element; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ElementContext element() throws RecognitionException {
		ElementContext _localctx = new ElementContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_element);
		try {
			setState(143);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(141);
				integer_expression();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(142);
				boolean_expression();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u001a\u0092\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0004\u0001#\b\u0001\u000b\u0001\f\u0001"+
		"$\u0001\u0002\u0001\u0002\u0004\u0002)\b\u0002\u000b\u0002\f\u0002*\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0005\u00056\b\u0005\n\u0005\f\u00059\t"+
		"\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0003\u0007C\b\u0007\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0003\b\\\b\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\ts\b"+
		"\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0003\n~\b\n\u0001\u000b\u0001\u000b\u0003\u000b\u0082\b\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0005\f\u0089\b\f\n\f\f\f\u008c"+
		"\t\f\u0001\r\u0001\r\u0003\r\u0090\b\r\u0001\r\u0000\u0000\u000e\u0000"+
		"\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u0000"+
		"\u0001\u0001\u0000\n\u000e\u0095\u0000\u001c\u0001\u0000\u0000\u0000\u0002"+
		" \u0001\u0000\u0000\u0000\u0004&\u0001\u0000\u0000\u0000\u0006,\u0001"+
		"\u0000\u0000\u0000\b0\u0001\u0000\u0000\u0000\n2\u0001\u0000\u0000\u0000"+
		"\f:\u0001\u0000\u0000\u0000\u000eB\u0001\u0000\u0000\u0000\u0010[\u0001"+
		"\u0000\u0000\u0000\u0012r\u0001\u0000\u0000\u0000\u0014}\u0001\u0000\u0000"+
		"\u0000\u0016\u007f\u0001\u0000\u0000\u0000\u0018\u0085\u0001\u0000\u0000"+
		"\u0000\u001a\u008f\u0001\u0000\u0000\u0000\u001c\u001d\u0003\u0002\u0001"+
		"\u0000\u001d\u001e\u0003\u0004\u0002\u0000\u001e\u001f\u0005\u0000\u0000"+
		"\u0001\u001f\u0001\u0001\u0000\u0000\u0000 \"\u0005\u0001\u0000\u0000"+
		"!#\u0003\u0006\u0003\u0000\"!\u0001\u0000\u0000\u0000#$\u0001\u0000\u0000"+
		"\u0000$\"\u0001\u0000\u0000\u0000$%\u0001\u0000\u0000\u0000%\u0003\u0001"+
		"\u0000\u0000\u0000&(\u0005\u0002\u0000\u0000\')\u0003\f\u0006\u0000(\'"+
		"\u0001\u0000\u0000\u0000)*\u0001\u0000\u0000\u0000*(\u0001\u0000\u0000"+
		"\u0000*+\u0001\u0000\u0000\u0000+\u0005\u0001\u0000\u0000\u0000,-\u0003"+
		"\b\u0004\u0000-.\u0003\n\u0005\u0000./\u0005\u0018\u0000\u0000/\u0007"+
		"\u0001\u0000\u0000\u000001\u0007\u0000\u0000\u00001\t\u0001\u0000\u0000"+
		"\u000027\u0005\u0011\u0000\u000034\u0005\u0017\u0000\u000046\u0005\u0011"+
		"\u0000\u000053\u0001\u0000\u0000\u000069\u0001\u0000\u0000\u000075\u0001"+
		"\u0000\u0000\u000078\u0001\u0000\u0000\u00008\u000b\u0001\u0000\u0000"+
		"\u000097\u0001\u0000\u0000\u0000:;\u0005\u0011\u0000\u0000;<\u0005\u0012"+
		"\u0000\u0000<=\u0003\u000e\u0007\u0000=>\u0005\u0018\u0000\u0000>\r\u0001"+
		"\u0000\u0000\u0000?C\u0003\u0010\b\u0000@C\u0003\u0012\t\u0000AC\u0003"+
		"\u0014\n\u0000B?\u0001\u0000\u0000\u0000B@\u0001\u0000\u0000\u0000BA\u0001"+
		"\u0000\u0000\u0000C\u000f\u0001\u0000\u0000\u0000DE\u0005\u0004\u0000"+
		"\u0000EF\u0005\u0013\u0000\u0000FG\u0003\u0010\b\u0000GH\u0005\u0017\u0000"+
		"\u0000HI\u0003\u0010\b\u0000IJ\u0005\u0014\u0000\u0000J\\\u0001\u0000"+
		"\u0000\u0000KL\u0005\u0005\u0000\u0000LM\u0005\u0013\u0000\u0000MN\u0003"+
		"\u0010\b\u0000NO\u0005\u0017\u0000\u0000OP\u0003\u0010\b\u0000PQ\u0005"+
		"\u0014\u0000\u0000Q\\\u0001\u0000\u0000\u0000RS\u0005\u0006\u0000\u0000"+
		"ST\u0005\u0013\u0000\u0000TU\u0003\u0010\b\u0000UV\u0005\u0017\u0000\u0000"+
		"VW\u0003\u0010\b\u0000WX\u0005\u0014\u0000\u0000X\\\u0001\u0000\u0000"+
		"\u0000Y\\\u0005\u0010\u0000\u0000Z\\\u0005\u0011\u0000\u0000[D\u0001\u0000"+
		"\u0000\u0000[K\u0001\u0000\u0000\u0000[R\u0001\u0000\u0000\u0000[Y\u0001"+
		"\u0000\u0000\u0000[Z\u0001\u0000\u0000\u0000\\\u0011\u0001\u0000\u0000"+
		"\u0000]^\u0005\u0007\u0000\u0000^_\u0005\u0013\u0000\u0000_`\u0003\u0012"+
		"\t\u0000`a\u0005\u0017\u0000\u0000ab\u0003\u0012\t\u0000bc\u0005\u0014"+
		"\u0000\u0000cs\u0001\u0000\u0000\u0000de\u0005\b\u0000\u0000ef\u0005\u0013"+
		"\u0000\u0000fg\u0003\u0012\t\u0000gh\u0005\u0017\u0000\u0000hi\u0003\u0012"+
		"\t\u0000ij\u0005\u0014\u0000\u0000js\u0001\u0000\u0000\u0000kl\u0005\t"+
		"\u0000\u0000lm\u0005\u0013\u0000\u0000mn\u0003\u0012\t\u0000no\u0005\u0014"+
		"\u0000\u0000os\u0001\u0000\u0000\u0000ps\u0005\u000f\u0000\u0000qs\u0005"+
		"\u0011\u0000\u0000r]\u0001\u0000\u0000\u0000rd\u0001\u0000\u0000\u0000"+
		"rk\u0001\u0000\u0000\u0000rp\u0001\u0000\u0000\u0000rq\u0001\u0000\u0000"+
		"\u0000s\u0013\u0001\u0000\u0000\u0000tu\u0005\u0003\u0000\u0000uv\u0005"+
		"\u0013\u0000\u0000vw\u0003\u0014\n\u0000wx\u0005\u0017\u0000\u0000xy\u0003"+
		"\u0014\n\u0000yz\u0005\u0014\u0000\u0000z~\u0001\u0000\u0000\u0000{~\u0003"+
		"\u0016\u000b\u0000|~\u0005\u0011\u0000\u0000}t\u0001\u0000\u0000\u0000"+
		"}{\u0001\u0000\u0000\u0000}|\u0001\u0000\u0000\u0000~\u0015\u0001\u0000"+
		"\u0000\u0000\u007f\u0081\u0005\u0015\u0000\u0000\u0080\u0082\u0003\u0018"+
		"\f\u0000\u0081\u0080\u0001\u0000\u0000\u0000\u0081\u0082\u0001\u0000\u0000"+
		"\u0000\u0082\u0083\u0001\u0000\u0000\u0000\u0083\u0084\u0005\u0016\u0000"+
		"\u0000\u0084\u0017\u0001\u0000\u0000\u0000\u0085\u008a\u0003\u001a\r\u0000"+
		"\u0086\u0087\u0005\u0017\u0000\u0000\u0087\u0089\u0003\u001a\r\u0000\u0088"+
		"\u0086\u0001\u0000\u0000\u0000\u0089\u008c\u0001\u0000\u0000\u0000\u008a"+
		"\u0088\u0001\u0000\u0000\u0000\u008a\u008b\u0001\u0000\u0000\u0000\u008b"+
		"\u0019\u0001\u0000\u0000\u0000\u008c\u008a\u0001\u0000\u0000\u0000\u008d"+
		"\u0090\u0003\u0010\b\u0000\u008e\u0090\u0003\u0012\t\u0000\u008f\u008d"+
		"\u0001\u0000\u0000\u0000\u008f\u008e\u0001\u0000\u0000\u0000\u0090\u001b"+
		"\u0001\u0000\u0000\u0000\n$*7B[r}\u0081\u008a\u008f";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}