package com.midao.kv.biz.service;

import com.midao.framework.common.response.Response;
import com.midao.kv.dto.req.BatchAddCommentContentReqDTO;

public interface CommentContentService {

    /**
     * 批量添加评论内容
     * @param batchAddCommentContentReqDTO
     * @return
     */
    Response<?> batchAddCommentContent(BatchAddCommentContentReqDTO batchAddCommentContentReqDTO);
}