package org.amksde.jsonparser;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.amksde.jsonparser.JsonTokenType.SUB_TOKEN;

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
    BACKSPACE('b', SUB_TOKEN),
    FORM_FEED('f', SUB_TOKEN),
    LINE_FEED('n', SUB_TOKEN),
    CARRIAGE_RETURN('r', SUB_TOKEN),
    HORIZONTAL_TAB('t', SUB_TOKEN),
    HEX_PREFIX('u', SUB_TOKEN);


    private final Character token;
    private final JsonTokenType jsonTokenType;

    JsonToken(Character token) {
        this(token, JsonTokenType.TOKEN);
    }

    JsonToken(Character token, JsonTokenType jsonTokenType) {
       this.token = token;
       this.jsonTokenType = jsonTokenType;
    }

    public Character getToken() {
        return token;
    }

    public JsonTokenType getJsonTokenType() {
        return jsonTokenType;
    }

    private static final Map<Character, JsonToken> mp = Stream.of(values()).collect(Collectors.toMap(JsonToken::getToken, Function.identity()));

}
