package com.midao.count.api;

import com.midao.count.constant.ApiConstants;
import com.midao.count.dto.FindNoteCountsByIdRespDTO;
import com.midao.count.dto.FindNoteCountsByIdsReqDTO;
import com.midao.count.dto.FindUserCountsByIdReqDTO;
import com.midao.count.dto.FindUserCountsByIdRespDTO;
import com.midao.count.fallback.CountFeignApiFallback;
import com.midao.framework.common.response.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = ApiConstants.SERVICE_NAME, fallback = CountFeignApiFallback.class)
public interface CountFeignApi {

    String PREFIX = "/count";

    /**
     * 查询用户计数
     *
     * @param findUserCountsByIdReqDTO
     * @return
     */
    @PostMapping(value = PREFIX + "/user/data")
    Response<FindUserCountsByIdRespDTO> findUserCount(@RequestBody FindUserCountsByIdReqDTO findUserCountsByIdReqDTO);

    /**
     * 批量查询笔记计数
     *
     * @param findNoteCountsByIdsReqDTO
     * @return
     */
    @PostMapping(value = PREFIX + "/notes/data")
    Response<List<FindNoteCountsByIdRespDTO>> findNotesCount(@RequestBody FindNoteCountsByIdsReqDTO findNoteCountsByIdsReqDTO);

}
