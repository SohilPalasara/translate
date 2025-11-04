package com.T2T.TRANSLATE.utill;

import com.T2T.TRANSLATE.dto.PaginationModel;
import com.T2T.TRANSLATE.dto.ResponseModel;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
public class CommonResponse implements Serializable {

    public static ResponseModel createResponse(HttpStatus status, String message, Object data, Object error) {

        return ResponseModel.builder()
                .status(status)
                .message(message)
                .data(data)
                .errors(error)
                .build();
    }

    public static PaginationModel paginationResult(Page<?> page) {
        return (page == null)
                ? new PaginationModel(0L, 0, 0, 0)
                : new PaginationModel(
                page.getTotalElements(),
                page.getNumber() + 1,
                page.getTotalPages(),
                page.getSize()
        );
    }


    // response with pagination
    public static ResponseModel createResponse(HttpStatus status, String message, Object data, Object page,Object error) {
        return ResponseModel.builder()
                .status(status)
                .message(message)
                .data(data)
                .page(page)
                .errors(error)
                .build();
    }
}
