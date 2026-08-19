package com.midao.count.biz.service;

import com.midao.count.dto.FindNoteCountsByIdRespDTO;
import com.midao.count.dto.FindNoteCountsByIdsReqDTO;
import com.midao.framework.common.response.Response;

import java.util.List;

public interface NoteCountService {

    /**
     * 批量查询笔记计数
     * @param findNoteCountsByIdsReqDTO
     * @return
     */
    Response<List<FindNoteCountsByIdRespDTO>> findNotesCountData(FindNoteCountsByIdsReqDTO findNoteCountsByIdsReqDTO);
}
