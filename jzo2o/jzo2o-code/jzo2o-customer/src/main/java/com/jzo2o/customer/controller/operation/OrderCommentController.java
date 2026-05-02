package com.jzo2o.customer.controller.operation;

import com.jzo2o.common.model.PageResult;
import com.jzo2o.customer.model.dto.request.OrderCommentOperationPageReqDTO;
import com.jzo2o.customer.model.dto.response.OrderCommentOperationPageResDTO;
import com.jzo2o.customer.service.IOrderCommentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 运营端订单评价相关接口
 */
@RestController("operationOrderCommentController")
@RequestMapping("/operation/order-comment")
@Api(tags = "运营端 - 订单评价相关接口")
public class OrderCommentController {

    @Resource
    private IOrderCommentService orderCommentService;

    @GetMapping("/page")
    @ApiOperation("分页查询订单评价")
    public PageResult<OrderCommentOperationPageResDTO> page(OrderCommentOperationPageReqDTO reqDTO) {
        return orderCommentService.operationPage(reqDTO);
    }
}
