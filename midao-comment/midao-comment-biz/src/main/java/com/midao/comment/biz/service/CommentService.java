package com.midao.comment.biz.service;

import com.midao.comment.biz.model.vo.PublishCommentReqVO;
import com.midao.framework.common.response.Response;

public interface CommentService {

    /**
     * 发布评论
     * @param publishCommentReqVO
     * @return
     */
    Response<?> publishComment(PublishCommentReqVO publishCommentReqVO);
}