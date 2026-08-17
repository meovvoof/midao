package com.midao.comment.biz.service;

import com.midao.comment.biz.model.vo.FindCommentItemRespVO;
import com.midao.comment.biz.model.vo.FindCommentPageListReqVO;
import com.midao.comment.biz.model.vo.PublishCommentReqVO;
import com.midao.framework.common.response.PageResponse;
import com.midao.framework.common.response.Response;

public interface CommentService {

    /**
     * 发布评论
     * @param publishCommentReqVO
     * @return
     */
    Response<?> publishComment(PublishCommentReqVO publishCommentReqVO);

    /**
     * 评论列表分页查询
     * @param findCommentPageListReqVO
     * @return
     */
    PageResponse<FindCommentItemRespVO> findCommentPageList(FindCommentPageListReqVO findCommentPageListReqVO);

}