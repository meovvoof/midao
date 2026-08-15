package com.midao.search.biz.service;


import com.midao.framework.common.response.PageResponse;
import com.midao.framework.common.response.Response;
import com.midao.search.biz.model.vo.SearchNoteRespVO;
import com.midao.search.biz.model.vo.SearchNoteReqVO;
import com.midao.search.dto.RebuildNoteDocumentReqDTO;

public interface NoteService {

    /**
     * 搜索笔记
     * @param searchNoteReqVO
     * @return
     */
    PageResponse<SearchNoteRespVO> searchNote(SearchNoteReqVO searchNoteReqVO);

    /**
     * 重建笔记文档
     * @param rebuildNoteDocumentReqDTO
     * @return
     */
    Response<Long> rebuildDocument(RebuildNoteDocumentReqDTO rebuildNoteDocumentReqDTO);
}