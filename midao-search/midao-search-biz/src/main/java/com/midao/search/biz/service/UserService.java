package com.midao.search.biz.service;

import com.midao.framework.common.response.PageResponse;
import com.midao.framework.common.response.Response;
import com.midao.search.biz.model.vo.SearchUserReqVO;
import com.midao.search.biz.model.vo.SearchUserRespVO;
import com.midao.search.dto.RebuildUserDocumentReqDTO;

public interface UserService {

    /**
     * 搜索用户
     * @param searchUserReqVO
     * @return
     */
    PageResponse<SearchUserRespVO> searchUser(SearchUserReqVO searchUserReqVO);

    /**
     * 重建用户文档
     * @param rebuildUserDocumentReqDTO
     * @return
     */
    Response<Long> rebuildDocument(RebuildUserDocumentReqDTO rebuildUserDocumentReqDTO);
}