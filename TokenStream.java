/*-------------------------------------------------------------------------*
 *---									---*
 *---		TokenStream.java					---*
 *---									---*
 *---	    This file defines a class that creates a stream of Symbol	---*
 *---	instances from an input.					---*
 *---									---*
 *---	----	----	----	----	----	----	----	----	---*
 *---									---*
 *---	Version 1a					Joseph Phillips	---*
 *---									---*
 *-------------------------------------------------------------------------*/

import	java.util.HashMap;

//  PURPOSE:  To implement an interface that gathers characters into lexemes.
class	TokenStream
{
  //  I.  Member vars:
  //  PURPOSE:  To represent the string delimitor character.
  final
  public
  char	QUOTE_CHAR		= 0x22;

  //  PURPOSE:  To represent the decimal point character.
  final
  public
  char	DECIMAL_PT_CHAR		= '.';

  //  PURPOSE:  To hold the source of the character input.
  private
  InputCharStream	inputCharStream_;

  //  PURPOSE:  To hold the lastest lexeme parsed.
  private
  Symbol	   	lastParsed_;

  //  PURPOSE:  To hold the keyword string to symbol_ty mapping.
  private
  HashMap<String,Symbol.symbol_ty>
			keywordToSymbolTMap_;

  //  II.  Disallowed auto-generated methods:

  //  III.  Protected methods:
  //  PURPOSE:  To return a pointer representing a scanned string constant.
  //	No parameters.
  protected
  Symbol	scanString	()
  				throws Exception
  {
    StringBuilder	lex		= new StringBuilder();
    boolean		haveFoundEnd	= false;

    //  Advance past first quote:
    inputCharStream_.advance();

    while  ( !inputCharStream_.isAtEnd() )
    {
      char	c = inputCharStream_.peek();

      inputCharStream_.advance();

      if  (c == QUOTE_CHAR)
      {
	haveFoundEnd	= true;
	break;
      }

      lex.append(c);
    }

    if  (!haveFoundEnd)
    {
      throw new Exception("Non-terminated string constant");
    }

    return(new Symbol(lex.toString()));
  }


  //  PURPOSE:  To return a pointer representing a scanned number.  No
  //	parameters.
  protected
  Symbol   	scanNumber	()
  {
    boolean		haveSeenDecimalPt	= false;
    StringBuilder	lex			= new StringBuilder();
    char		c;

    for  ( c = inputCharStream_.peek();
	   Character.isDigit(c) || ((c==DECIMAL_PT_CHAR) && !haveSeenDecimalPt);
	   c = inputCharStream_.peek()
	 )
    {
      lex.append(c);
      haveSeenDecimalPt	 = (c==DECIMAL_PT_CHAR);
      inputCharStream_.advance();
    }

    return(new Symbol(Double.parseDouble(lex.toString())));
  }


  //  PURPOSE:  To return a pointer to a Symbol instance representing an
  //	address.
  protected
  Symbol	scanIdentifier	()
  {
    char		c;
    StringBuilder	lex	= new StringBuilder();

    lex.append(Character.toLowerCase(inputCharStream_.peek()));
    inputCharStream_.advance();

    for  ( c = inputCharStream_.peek();
	   Character.isAlphabetic(c) || Character.isDigit(c) || (c == '_');
	   c = inputCharStream_.peek()
	 )
    {
      lex.append(Character.toLowerCase(c));
      inputCharStream_.advance();
    }

    if  ( keywordToSymbolTMap_.containsKey(lex.toString()) )
      return(new Symbol(keywordToSymbolTMap_.get(lex.toString())));

    String	keywords;
    boolean	isFirst	= true;

    return(new Symbol(Symbol.symbol_ty.IDENTIFIER));
  }


  //  PURPOSE:  To return a pointer representing a scanned Symbol, or to return
  //	'new Symbol(Symbol.symbol_ty.END_OF_INPUT)' if the '*this' is at
  //	the end-of-input.  No parameters.
  protected
  Symbol	scanner		()
  				throws Exception
  {
    while  ( Character.isWhitespace(inputCharStream_.peek()) )
      inputCharStream_.advance();

    if  ( inputCharStream_.isAtEnd() )
      return( new Symbol(Symbol.symbol_ty.END_OF_INPUT) );

    if  ( inputCharStream_.peek() == QUOTE_CHAR )
      return( scanString() );

    if  ( Character.isDigit(inputCharStream_.peek()) )
      return( scanNumber() );

    if  ( Character.isAlphabetic(inputCharStream_.peek())	||
	  (inputCharStream_.peek() == '_')
	)
      return( scanIdentifier() );

    char	ch	= inputCharStream_.peek();
    Symbol	symbol	= null;

    inputCharStream_.advance();

    switch  (ch)
    {
    case '(' :
      symbol	= new Symbol(Symbol.symbol_ty.BEGIN_PAREN);
      break;

    case ')' :
      symbol	= new Symbol(Symbol.symbol_ty.END_PAREN);
      break;

    case ',' :
      symbol	= new Symbol(Symbol.symbol_ty.COMMA);
      break;

    case '.' :
      symbol	= new Symbol(Symbol.symbol_ty.PERIOD);
      break;

    case '!' :
      symbol	= new Symbol(Symbol.symbol_ty.EXCLAIMATION);
      break;

    default :
      throw new Exception("Unexpected character in input");
    }

    return(symbol);
  }

  //  IV.  Constructor(s), assignment op(s), factory(s) and destructor:
  //  PURPOSE:  To initialize '*this' to tokenize given characters read from
  //  	'newInputCharStream'.  No parameters.
  public
  TokenStream			(InputCharStream	newInputCharStream
				)
  				throws Exception
  {
    inputCharStream_	= newInputCharStream;
    lastParsed_		= null;
    keywordToSymbolTMap_= new HashMap<String,Symbol.symbol_ty>();

    keywordToSymbolTMap_.put("wash",	Symbol.symbol_ty.WASH);
    keywordToSymbolTMap_.put("sweep",	Symbol.symbol_ty.SWEEP);
    keywordToSymbolTMap_.put("mop",	Symbol.symbol_ty.MOP);
    keywordToSymbolTMap_.put("vacuum",	Symbol.symbol_ty.VACUUM);
    keywordToSymbolTMap_.put("straighten",Symbol.symbol_ty.STRAIGHTEN);

    keywordToSymbolTMap_.put("the",	Symbol.symbol_ty.THE);

    keywordToSymbolTMap_.put("floor",	Symbol.symbol_ty.FLOOR);
    keywordToSymbolTMap_.put("papers",	Symbol.symbol_ty.PAPERS);
    keywordToSymbolTMap_.put("dishes",	Symbol.symbol_ty.DISHES);
    keywordToSymbolTMap_.put("laundry",	Symbol.symbol_ty.LAUNDRY);
    keywordToSymbolTMap_.put("bathrooms",Symbol.symbol_ty.BATHROOMS);

    advance();
  }

  //  V.  Accessors:

  //  VI.  Mutators:

  //  VII.  Methods that do main and misc work of class:
  //  PURPOSE:  To return the 'symbol_ty' of the 'Symbol' instance that is next
  //	in the symbol stream.  No parameters.
  public
  Symbol.symbol_ty
		peek		()
  				throws Exception
  {
    if  (lastParsed_ == null)
      lastParsed_	= scanner();

    return(lastParsed_.getType());
  }

  //  PURPOSE:  To return the pointer to the old Symbol at that was at the
  //	front of the symbol stream, and then to internally advance to the next
  //	Symbol instance (if not already at the end).  No parameters.
  public
  Symbol	advance		()
  				throws Exception
  {
    Symbol	toReturn	= lastParsed_;

    lastParsed_	= scanner();
    return(toReturn);
  }

  //  PURPOSE:  To read past the symbol 'symbol', or to throw an exception if
  //	that symbol is not next.  No return value.
  public
  void		readPast	(Symbol.symbol_ty	symbol
  				)
  				throws Exception
  {
    if  (peek() != symbol)
    {
      throw new Exception("Expected \"" + Symbol.getSymbolName(symbol) + "\"");
    }

    advance();
  }
};
