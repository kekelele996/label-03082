package com.notebook.dto;

import lombok.Data;

import java.util.List;

@Data
public class BatchMoveDTO {
    private List<Long> ids;
    private Long categoryId;
}
