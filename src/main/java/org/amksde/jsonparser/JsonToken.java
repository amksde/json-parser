package org.amksde.jsonparser;

public enum JsonToken {
    OPEN_BRACE('{'),
    CLOSE_BRACE('}'),
    DOUBLE_QUOTE('"'),
    SINGLE_QUOTE('\''),
    COLON(':'),
    ARRAY_START('['),
    ARRAY_END(']'),
    REVERSE_SOLIDUS('\\'),
    SOLIDUS('/'),
    BACKSPACE('b')


    private Character token;

    JsonToken(Character token) {
        this.token = token;
    }
}
