package com.hmall.api.client;

import com.hmall.api.vo.CartVO;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;
import java.util.List;

@FeignClient(value = "cart-service",path = "/carts")
public interface CartClient {

    @GetMapping
    public List<CartVO> queryMyCarts();

    @DeleteMapping
    public void deleteCartItemByIds(@RequestParam("ids") Collection<Long> ids);

}


