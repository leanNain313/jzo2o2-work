package com.jzo2o.customer.model.dto.request;

import com.jzo2o.common.model.dto.PageQueryDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 运营端订单评价分页查询请求
 */
@Data
@ApiModel("运营端订单评价分页查询请求")
public class OrderCommentOperationPageReqDTO extends PageQueryDTO {

    @ApiModelProperty("订单id")
    private Long orderId;

    @ApiModelProperty("服务项id")
    private Long serveItemId;

    @ApiModelProperty("服务人员id")
    private Long staffId;

    @ApiModelProperty("评价人id")
    private Long userId;

    @ApiModelProperty("评分等级，1：差评(<=2)，2：中评(=3)，3：好评(>=4)")
    private Integer scoreLevel;

    @ApiModelProperty("评价开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime minCreatedAt;

    @ApiModelProperty("评价结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime maxCreatedAt;
}
