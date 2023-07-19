package com.partaloski.common.utils.mapper;

import com.partaloski.common.exception.*;
import com.partaloski.common.model.common.HttpStatus;
import com.partaloski.common.model.function.FunctionResponse;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class FunctionResponseMapper {
    private FunctionResponseMapper() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static FunctionResponse<Object> ok(Object data){
        return FunctionResponse.builder()
                .payload(data)
                .status(HttpStatus.OK.getStatus())
                .build();
    }

    public static FunctionResponse<Object> created(Object data){
        return FunctionResponse.builder()
                .payload(data)
                .status(HttpStatus.CREATED.getStatus())
                .build();
    }

    public static FunctionResponse<Object> deleted(Object data){
        return FunctionResponse.builder()
                .payload(data)
                .status(HttpStatus.NO_CONTENT.getStatus())
                .build();
    }

    public static FunctionResponse<Object> error(Exception exception){
        if(exception instanceof AlreadyExistsException alreadyExistsException){
            return FunctionResponse
                    .builder()
                    .payload(alreadyExistsException.getMessage())
                    .status(alreadyExistsException.getResultCode().getStatus())
                    .build();
        }
        if(exception instanceof BadRequestException badRequestException){
            return FunctionResponse
                    .builder()
                    .payload(badRequestException.getMessage())
                    .status(badRequestException.getResultCode().getStatus())
                    .build();
        }
        if(exception instanceof NotFoundException notFoundException){
            return FunctionResponse
                    .builder()
                    .payload(notFoundException.getMessage())
                    .status(notFoundException.getResultCode().getStatus())
                    .build();
        }
        if(exception instanceof NotValidException notValidException){
            return FunctionResponse
                    .builder()
                    .payload(notValidException.getMessage())
                    .status(notValidException.getResultCode().getStatus())
                    .build();
        }
        if(exception instanceof NotImplementedException notImplementedException){
            return FunctionResponse
                    .builder()
                    .payload(notImplementedException.getMessage())
                    .status(notImplementedException.getResultCode().getStatus())
                    .build();
        }
        else{
            return serverError(exception);
        }
    }

    public static FunctionResponse<Object> serverError(Exception exception){
        return FunctionResponse.builder()
                .payload(exception.getMessage())
                .status(HttpStatus.SERVER_ERROR.getStatus())
                .build();
    }
}
