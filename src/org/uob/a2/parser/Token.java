package org.uob.a2.parser;

/**
 * Represents a token in the parsing process, consisting of a {@code TokenType} and an optional value.
 * 
 * <p>
 * Tokens are used to represent the smallest units of meaning in the command input,
 * such as keywords, or variables.
 * </p>
 */
public class Token {

    private TokenType tokenType;
    private String value;

    // Constructs a new Token with the specified type and value.
    public Token(TokenType tokenType, String value){
        this.tokenType = tokenType;
        this.value = value;
    }


    // Constructs a new Token with the specified type and no associated value.
    public Token(TokenType tokenType){
        this.tokenType = tokenType;
    }


    // Retrieves the type of this token.
    public TokenType getTokenType(){
        return tokenType;
    }


    // Retrieves the value of this token, if applicable.
    public String getValue(){
        if(value==null){
            return null;
        }
        else{
            return value;
        }
    }
   
}
