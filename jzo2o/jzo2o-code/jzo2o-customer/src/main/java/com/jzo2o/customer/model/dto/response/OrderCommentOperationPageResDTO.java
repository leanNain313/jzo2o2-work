package com.jzo2o.customer.model.dto.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 运营端订单评价分页响应
 */
@Data
@ApiModel("运营端订单评价分页响应")
public class OrderCommentOperationPageResDTO {

    @ApiModelProperty("订单id")
    private Long orderId;

    @ApiModelProperty("服务项id")
    private Long serveItemId;

    @ApiModelProperty("服务名称")
    private String serveItemName;

    @ApiModelProperty("服务人员id")
    private Long staffId;

    @ApiModelProperty("服务人员名称")
    private String staffName;

    @ApiModelProperty("评价人id")
    private Long userId;

    @ApiModelProperty("评价人昵称")
    private String userName;

    @ApiModelProperty("评价人头像")
    private String userAvatar;

    @ApiModelProperty("服务评分")
    private Integer serviceScore;

    @ApiModelProperty("评分等级，1：差评，2：中评，3：好评")
    private Integer scoreLevel;

    @ApiModelProperty("评价内容")
    private String content;

    @ApiModelProperty("评价图片")
    private List<String> imageList;

    @ApiModelProperty("评价时间")
    private LocalDateTime createdAt;

    @ApiModelProperty("预约服务开始时间")
    private LocalDateTime serveStartTime;

    @ApiModelProperty("服务地址")
    private String serveAddress;
}
