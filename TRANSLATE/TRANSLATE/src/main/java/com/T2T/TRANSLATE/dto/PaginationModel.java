package com.T2T.TRANSLATE.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data

@AllArgsConstructor

@NoArgsConstructor

@Builder

public class PaginationModel implements Serializable {

    private long totalElements;   // total records

    private int currentPage;      // current page number

    private int totalPages;       // total pages

    private int pageSize;         // number of elements in current page

}