package com.taakey.fts.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * 合并深度数据的 DTO 对象
 */
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class MergeDepthDto {

    /**
     * 合并类型
     */
    private String mergeType;

    /**
     * 合并精度
     */
    private BigDecimal value;
}