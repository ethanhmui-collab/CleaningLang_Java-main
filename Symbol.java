/*-------------------------------------------------------------------------*
 *---									---*
 *---		Symbol.java						---*
 *---									---*
 *---	    This file defines a class that represents a typed Symbol,	---*
 *---	including the represented string or number.			---*
 *---									---*
 *---	----	----	----	----	----	----	----	----	---*
 *---									---*
 *---	Version 1a					Joseph Phillips	---*
 *---									---*
 *-------------------------------------------------------------------------*/

//  PURPOSE:  To represent a parsed symbol, and any associated data.
class		Symbol
{
  //  PURPOSE:  To represent the different lexemes in the language.
  public
  enum		symbol_ty
		{
		  END_OF_INPUT,

		  WASH,
		  SWEEP,
		  MOP,
		  VACUUM,
		  STRAIGHTEN,

		  THE,

		  FLOOR,
		  PAPERS,
		  DISHES,
		  LAUNDRY,
		  BATHROOMS,

		  PERIOD,
		  EXCLAIMATION,
		  NUMBER,
		  IDENTIFIER,
		  STRING,
		  BEGIN_PAREN,
		  END_PAREN,
		  COMMA
		}

  final
  private
  static
  String	SYMBOL_NAME_ARRAY[]	=
  		{
		  "<EOF>",

		  "Wash",
		  "Sweep",
		  "Mop",
		  "Vacuum",
		  "Straighten",

		  "the",

		  "floor",
		  "papers",
		  "dishes",
		  "laundry",
		  "bathrooms",

		  ".",
		  "!",
		  "a number",
		  "an identifier",
		  "a string",
		  "(",
		  ")",
		  ","
		};


  //  I.  Member vars:
  //  PURPOSE:  To tell the type of symbol that '*this' represents.
  private
  symbol_ty			symbol_;

  //  PURPOSE:  To hold the address of a string associated with '*this' symbol
  //	(if there is one).
  private
  String			string_;

  //  PURPOSE:  To hold the number associated with '*this' symbol (if there
  //	is one).
  private
  double			number_;

  //  II.  Disallowed auto-generated methods:

  //  III.  Protected methods:

  //  IV.  Constructor(s), assignment op(s), factory(s) and destructor:
  //  PURPOSE:  To initialize '*this' to hold symbol 'newSymbol'.  No return
  //	value.
  public
  Symbol			(symbol_ty	newSymbol
				)
  {
    symbol_	= newSymbol;
    string_	= null;
    number_	= 0.0;
  }


  //  PURPOSE:  To initialize '*this' to hold string 'newString'.  No return
  //	value.
  public
  Symbol			(String	newString
  				)
  {
    symbol_	= symbol_ty.STRING;
    string_	= newString;
    number_	= 0.0;
  }
				
  //  PURPOSE:  To initialize '*this' to hold number 'newNumber'.  No return
  //	value.
  public
  Symbol			(double	newNumber
				)
  {
    symbol_	= symbol_ty.NUMBER;
    string_	= null;
    number_	= newNumber;
  }


  //  V.  Accessors:
  //  PURPOSE:  To return the type associated with '*this' Symbol.  No
  //  	parameters.
  public
  symbol_ty	getType		()
				{ return(symbol_); }

  //  PURPOSE:  To return a reference to the string stored at '*this' Symbol,
  //	or a reference to the empty string if '*this' is not a string.
  public
  String	getString	()
  {
    return( (string_ == null) ? "" : string_ );
  }


  //  PURPOSE:  To return the number stored at '*this' Symbol, or '0' if
  //	'*this' does not represent a number.
  public
  double	getNumber	()
				{ return(number_); }

  //  PURPOSE:  To return the name of symbol 'symbol'.
  public
  static
  String	getSymbolName	(symbol_ty	symbol
  				)
  {
    return(SYMBOL_NAME_ARRAY[symbol.ordinal()]);
  }

};
