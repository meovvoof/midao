package com.midao.count.fallback;

import com.google.common.collect.Lists;
import com.midao.count.api.CountFeignApi;
import com.midao.count.dto.FindNoteCountsByIdRespDTO;
import com.midao.count.dto.FindNoteCountsByIdsReqDTO;
import com.midao.count.dto.FindUserCountsByIdReqDTO;
import com.midao.count.dto.FindUserCountsByIdRespDTO;
import com.midao.framework.common.response.Response;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CountFeignApiFallback implements CountFeignApi {

    /**
     * 查询用户计数降级
     *
     * @param findUserCountsByIdReqDTO
     * @return
     */
    @Override
    public Response<FindUserCountsByIdRespDTO> findUserCount(FindUserCountsByIdReqDTO findUserCountsByIdReqDTO) {
        // 要查询的用户 ID
        Long userId = findUserCountsByIdReqDTO.getUserId();

        // 降级后，所有计数默认为 0
        return Response.success(FindUserCountsByIdRespDTO.builder()
                        .userId(userId)
                        .noteTotal(0L)
                        .likeTotal(0L)
                        .followingTotal(0L)
                        .fansTotal(0L)
                        .collectTotal(0L)
                        .build());
    }

    /**
     * 批量查询笔记计数降级
     *
     * @param findNoteCountsByIdsReqDTO
     * @return
     */
    @Override
    public Response<List<FindNoteCountsByIdRespDTO>> findNotesCount(FindNoteCountsByIdsReqDTO findNoteCountsByIdsReqDTO) {
        List<FindNoteCountsByIdRespDTO> findNoteCountsByIdRespDTOs = Lists.newArrayList();

        List<Long> noteIds = findNoteCountsByIdsReqDTO.getNoteIds();

        noteIds.forEach(noteId ->
            findNoteCountsByIdRespDTOs.add(FindNoteCountsByIdRespDTO.builder()
                            .noteId(noteId)
                            .collectTotal(0L)
                            .commentTotal(0L)
                            .likeTotal(0L)
                            .build())
        );

        return Response.success(findNoteCountsByIdRespDTOs);
    }

}
