package com.etc.daily.vo;

import lombok.Data;

import java.util.List;

@Data
public class MenuVO {
    private Long id;
    private Long parentId;
    private String menuName;
    private Integer menuType;
    private String icon;
    private String path;
    private String component;
    private String permission;
    private Integer sortOrder;
    private List<MenuVO> children;
}
