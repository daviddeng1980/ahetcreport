package com.etc.daily.common;

import lombok.Data;

@Data
public class PageQuery {
    private Long current = 1L;
    private Long size = 10L;

    public Long getOffset() {
        return (current - 1) * size;
    }
}
