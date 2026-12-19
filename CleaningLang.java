/*--------------------------------------------------------------------------*
 *----									----*
 *----	    This file defines a recursive-descent parser for a simple	----*
 *----	grammar for cleaning ones house.				----*
 *----									----*
 *----		( 1) PARAGRAPH -> STEP PARAGRAPH			----*
 *----		( 2) PARAGRAPH ->					----*
 *----		( 3) STEP -> wash the ITEM period			----*
 *----		( 4) STEP -> sweep the floor period			----*
 *----		( 5) STEP -> mop the floor period			----*
 *----		( 6) STEP -> vacuum the floor period			----*
 *----		( 7) STEP -> straighten the papers period		----*
 *----		( 8) ITEM -> dishes					----*
 *----		( 9) ITEM -> laundry					----*
 *----		(10) ITEM -> bathrooms					----*
 *----									----*
 *----	----	----	----	----	----	----	----	----	----*
 *----									----*
 *----	Version 1.0		2025 April 4		Joseph Phillips	----*
 *----									----*
 *--------------------------------------------------------------------------*/

import java.lang.*;
import java.util.Scanner;

public class CleaningLang {
    // PURPOSE: To parse the non-terminal 'ITEM' from 'tokenizer'.
    protected static void parseItem(TokenStream tokenizer) throws Exception {
        // I. Application validity check:

        // II. Parse:
        // YOUR CODE HERE
        switch (tokenizer.peek()){
            case BATHROOMS -> {
                cleanedItems_global.setHaveBathroomsBeenCleaned();
            }
            case DISHES -> {
                cleanedItems_global.setHaveDishesBeenCleaned();
            }
            case FLOOR -> {
                cleanedItems_global.setHaveFloorsBeenCleaned();
            }
            case LAUNDRY -> {
                cleanedItems_global.setHasLaundryBeenCleaned();
            }
            case PAPERS -> {
                cleanedItems_global.setHavePapersBeenStraightened();
            }
            default -> throw new Exception("Expected Valid Items:\"bathrooms\", \"dishes\", \"floor\", \"laundry\", \"papers\"");
        }
        tokenizer.advance();
        // III. Finished:
    }

    // PURPOSE: To parse the non-terminal 'STEP' from 'tokenizer'.
    protected static void parseStep(TokenStream tokenizer) throws Exception {
        // I. Application validity check:

        // II. Parse:
        // YOUR CODE HERE
        switch (tokenizer.peek()){
            case MOP,SWEEP,VACUUM -> {
                tokenizer.advance();
                tokenizer.readPast(Symbol.symbol_ty.THE);
                if(tokenizer.peek() != Symbol.symbol_ty.FLOOR){
                    throw new Exception("Expected \"floor\"");
                }
                parseItem(tokenizer);
                tokenizer.readPast(Symbol.symbol_ty.PERIOD);
            }
            case STRAIGHTEN -> {
                tokenizer.advance();
                tokenizer.readPast(Symbol.symbol_ty.THE);
                if(tokenizer.peek() != Symbol.symbol_ty.PAPERS){
                    throw new Exception("Expected \"papers\"");
                }
                parseItem(tokenizer);
                tokenizer.readPast(Symbol.symbol_ty.PERIOD);
            }
            case WASH ->{
                tokenizer.advance();
                tokenizer.readPast(Symbol.symbol_ty.THE);
                parseItem(tokenizer);
                tokenizer.readPast(Symbol.symbol_ty.PERIOD);
            }
            default -> throw new Exception("Expected Valid Actions:\"mop\", \"sweep\", \"vacuum\", \"straighten\", \"wash\"");
        }
    }

    // PURPOSE: To parse non-terminal 'PARAGRAPH' from 'tokenizer'.
    protected static void parseParagraph(TokenStream tokenizer) throws Exception {
        // I. Application validity check:

        // II. Attempt to parse Item:
        // YOUR CODE HERE
        switch (tokenizer.peek()){
            case MOP, SWEEP, STRAIGHTEN, WASH, VACUUM -> {
                parseStep(tokenizer);
                parseParagraph(tokenizer);
            }
            case END_OF_INPUT -> {
                return;
            }
            default -> throw new Exception("Expected Valid Actions:\"mop\", \"sweep\", \"vacuum\", \"straighten\", \"wash\"");
        }
        // III. Finished:
    }

    // PURPOSE: To return a string with the expression to compute, either from
    // the command line or the keyboard. 'argc' tells how many arguments
    // were on the command line and 'argv[]' points to those arguments.
    protected static String getInput(String[] args) {
        // I. Application validity check:

        // II. Get input:
        // II.A. Handle command line input:
        if (args.length > 0) {
            return (args[0]);
        }

        // II.B. Handle keyboard input:
        Scanner input = new Scanner(System.in);
        System.out.print("Expression to check: ");

        // III. Finished:
        return (input.nextLine());
    }

    // PURPOSE: To get, and attempt to compute, the expression. The expression
    // may either come from the command line or the keyboard. 'args[]' has
    // the command line arguments. No return value.
    public static void main(String[] args) {
        String input = getInput(args);
        InputCharStream charStream = new InputCharStream(input);

        try {
            TokenStream tokenizer = new TokenStream(charStream);
            parseParagraph(tokenizer);
            cleanedItems_global.describe();
        } catch (Exception error) {
            System.err.println(error.toString());
            System.out.println("Continue to live in filth!");
        }
    }

    // PURPOSE: To keep track of what has been cleaned.
    public static CleanedItems cleanedItems_global = new CleanedItems();
}
