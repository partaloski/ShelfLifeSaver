package com.partaloski.common.utils.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.partaloski.common.exception.*;
import com.partaloski.common.model.common.HttpStatus;
import com.partaloski.common.model.function.FunctionResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;
import static com.partaloski.common.utils.common.LoggerStringsContainer.RESPONSE_JSON_FAILED;

public class FunctionResponseMapper {
    private FunctionResponseMapper() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }
    private static final ObjectMapper objectMapper = getObjectMapper();

    private static ObjectMapper getObjectMapper() {
        var objectMapper = new ObjectMapper();

        objectMapper.registerModule(new JavaTimeModule());

        return objectMapper;
    }
    private static final Logger logger = LoggerFactory.getLogger(FunctionResponseMapper.class);

    public static FunctionResponse ok(Object data){
        return FunctionResponse.builder()
                .body(getBodyAsString(data))
                .statusCode(HttpStatus.OK.getStatus())
                .build();
    }

    public static FunctionResponse created(Object data){
        return FunctionResponse.builder()
                .body(getBodyAsString(data))
                .statusCode(HttpStatus.CREATED.getStatus())
                .build();
    }

    public static FunctionResponse deleted(Object data){
        return FunctionResponse.builder()
                .body(getBodyAsString(data))
                .statusCode(HttpStatus.NO_CONTENT.getStatus())
                .build();
    }

    public static FunctionResponse error(Exception exception){
        if(exception instanceof AlreadyExistsException alreadyExistsException){
            return FunctionResponse
                    .builder()
                    .body(alreadyExistsException.getMessage())
                    .statusCode(alreadyExistsException.getResultCode().getStatus())
                    .build();
        }
        if(exception instanceof BadRequestException badRequestException){
            return FunctionResponse
                    .builder()
                    .body(badRequestException.getMessage())
                    .statusCode(badRequestException.getResultCode().getStatus())
                    .build();
        }
        if(exception instanceof NotFoundException notFoundException){
            return FunctionResponse
                    .builder()
                    .body(notFoundException.getMessage())
                    .statusCode(notFoundException.getResultCode().getStatus())
                    .build();
        }
        if(exception instanceof NotValidException notValidException){
            return FunctionResponse
                    .builder()
                    .body(notValidException.getMessage())
                    .statusCode(notValidException.getResultCode().getStatus())
                    .build();
        }
        if(exception instanceof NotImplementedException notImplementedException){
            return FunctionResponse
                    .builder()
                    .body(notImplementedException.getMessage())
                    .statusCode(notImplementedException.getResultCode().getStatus())
                    .build();
        }
        else{
            return serverError(exception);
        }
    }

    public static FunctionResponse serverError(Exception exception){
        return FunctionResponse.builder()
                .body(exception.getMessage())
                .statusCode(HttpStatus.SERVER_ERROR.getStatus())
                .build();
    }

    private static String getBodyAsString(Object body){
        try{
            return objectMapper.writeValueAsString(body);
        }
        catch (Exception e){
            logger.error(RESPONSE_JSON_FAILED, e.getMessage());
            return "";
        }
    }
}
