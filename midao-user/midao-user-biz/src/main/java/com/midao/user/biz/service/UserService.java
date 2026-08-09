package com.midao.user.biz.service;

import com.midao.framework.common.response.Response;
import com.midao.user.biz.model.vo.UpdateUserInfoReqVO;
import com.midao.user.dto.req.FindUserByIdReqDTO;
import com.midao.user.dto.req.FindUserByPhoneReqDTO;
import com.midao.user.dto.req.RegisterUserReqDTO;
import com.midao.user.dto.req.UpdateUserPasswordReqDTO;
import com.midao.user.dto.resp.FindUserByIdRespDTO;
import com.midao.user.dto.resp.FindUserByPhoneRespDTO;

public interface UserService {

    /**
     * 更新用户信息
     *
     * @param updateUserInfoReqVO
     * @return
     */
    Response<?> updateUserInfo(UpdateUserInfoReqVO updateUserInfoReqVO);

    /**
     * 用户注册
     *
     * @param registerUserReqDTO
     * @return
     */
    Response<Long> register(RegisterUserReqDTO registerUserReqDTO);

    /**
     * 根据手机号查询用户信息
     *
     * @param findUserByPhoneReqDTO
     * @return
     */
    Response<FindUserByPhoneRespDTO> findByPhone(FindUserByPhoneReqDTO findUserByPhoneReqDTO);

    /**
     * 更新密码
     *
     * @param updateUserPasswordReqDTO
     * @return
     */
    Response<?> updatePassword(UpdateUserPasswordReqDTO updateUserPasswordReqDTO);

    /**
     * 根据用户 ID 查询用户信息
     *
     * @param findUserByIdReqDTO
     * @return
     */
    Response<FindUserByIdRespDTO> findById(FindUserByIdReqDTO findUserByIdReqDTO);
}
