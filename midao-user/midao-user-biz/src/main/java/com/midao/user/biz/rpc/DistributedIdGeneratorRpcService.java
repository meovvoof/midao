package com.midao.user.biz.rpc;

import com.midao.distributed.id.generator.api.DistributedIdGeneratorFeignApi;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

@Component
public class DistributedIdGeneratorRpcService {

    @Resource
    private DistributedIdGeneratorFeignApi distributedIdGeneratorFeignApi;

    /**
     * Leaf 号段模式：迷岛 ID 业务标识
     */
    private static final String BIZ_TAG_MIDAO_ID = "leaf-segment-midao-id";

    /**
     * Leaf 雪花算法模式：用户 ID 业务标识
     */
    private static final String BIZ_TAG_USER_ID = "leaf-segment-user-id";

    /**
     * 调用分布式 ID 生成服务生成迷岛 ID
     *
     * @return
     */
    public String getMidaoId() {
        return distributedIdGeneratorFeignApi.getSegmentId(BIZ_TAG_MIDAO_ID);
    }

    /**
     * 调用分布式 ID 生成服务生成用户 ID
     *
     * @return
     */
    public String getUserId() {
        return distributedIdGeneratorFeignApi.getSnowflakeId(BIZ_TAG_USER_ID);
    }
}
