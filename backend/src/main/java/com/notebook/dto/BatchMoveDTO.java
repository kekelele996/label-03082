package com.notebook.dto;

import java.util.List;

public class BatchMoveDTO {
    private List<Long> ids;
    private Long categoryId;

    public List<Long> getIds() {
        return ids;
    }

    public void setIds(List<Long> ids) {
        this.ids = ids;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}
