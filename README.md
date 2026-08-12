# midao

## 本地配置

仓库只提交不含真实凭据的示例配置。首次启动前，请复制示例文件并将 `YOUR_*` 替换为本地配置：

```powershell
Copy-Item midao-auth/src/main/resources/config/application.example.yml midao-auth/src/main/resources/config/application.yml
Copy-Item midao-auth/src/main/resources/config/application-dev.example.yml midao-auth/src/main/resources/config/application-dev.yml
Copy-Item midao-auth/src/main/resources/config/bootstrap.example.yml midao-auth/src/main/resources/config/bootstrap.yml
Copy-Item midao-gateway/src/main/resources/application.example.yml midao-gateway/src/main/resources/application.yml
Copy-Item midao-gateway/src/main/resources/bootstrap.example.yml midao-gateway/src/main/resources/bootstrap.yml
Copy-Item midao-oss/midao-oss-biz/src/main/resources/config/application.example.yml midao-oss/midao-oss-biz/src/main/resources/config/application.yml
Copy-Item midao-oss/midao-oss-biz/src/main/resources/config/application-dev.example.yml midao-oss/midao-oss-biz/src/main/resources/config/application-dev.yml
Copy-Item midao-oss/midao-oss-biz/src/main/resources/config/bootstrap.example.yml midao-oss/midao-oss-biz/src/main/resources/config/bootstrap.yml
Copy-Item midao-user/midao-user-biz/src/main/resources/config/application.example.yml midao-user/midao-user-biz/src/main/resources/config/application.yml
Copy-Item midao-user/midao-user-biz/src/main/resources/config/application-dev.example.yml midao-user/midao-user-biz/src/main/resources/config/application-dev.yml
Copy-Item midao-user/midao-user-biz/src/main/resources/config/bootstrap.example.yml midao-user/midao-user-biz/src/main/resources/config/bootstrap.yml
Copy-Item midao-kv/midao-kv-biz/src/main/resources/config/application.example.yml midao-kv/midao-kv-biz/src/main/resources/config/application.yml
Copy-Item midao-kv/midao-kv-biz/src/main/resources/config/application-dev.example.yml midao-kv/midao-kv-biz/src/main/resources/config/application-dev.yml
Copy-Item midao-kv/midao-kv-biz/src/main/resources/config/bootstrap.example.yml midao-kv/midao-kv-biz/src/main/resources/config/bootstrap.yml
Copy-Item midao-distributed-id-generator/midao-distributed-id-generator-biz/src/main/resources/config/application.example.yml midao-distributed-id-generator/midao-distributed-id-generator-biz/src/main/resources/config/application.yml
Copy-Item midao-distributed-id-generator/midao-distributed-id-generator-biz/src/main/resources/config/bootstrap.example.yml midao-distributed-id-generator/midao-distributed-id-generator-biz/src/main/resources/config/bootstrap.yml
Copy-Item midao-distributed-id-generator/midao-distributed-id-generator-biz/src/main/resources/leaf.example.properties midao-distributed-id-generator/midao-distributed-id-generator-biz/src/main/resources/leaf.properties
Copy-Item midao-note/midao-note-biz/src/main/resources/config/application.example.yml midao-note/midao-note-biz/src/main/resources/config/application.yml
Copy-Item midao-note/midao-note-biz/src/main/resources/config/application-dev.example.yml midao-note/midao-note-biz/src/main/resources/config/application-dev.yml
Copy-Item midao-note/midao-note-biz/src/main/resources/config/bootstrap.example.yml midao-note/midao-note-biz/src/main/resources/config/bootstrap.yml
Copy-Item midao-user-relation/midao-user-relation-biz/src/main/resources/config/application.example.yml midao-user-relation/midao-user-relation-biz/src/main/resources/config/application.yml
Copy-Item midao-user-relation/midao-user-relation-biz/src/main/resources/config/application-dev.example.yml midao-user-relation/midao-user-relation-biz/src/main/resources/config/application-dev.yml
Copy-Item midao-user-relation/midao-user-relation-biz/src/main/resources/config/bootstrap.example.yml midao-user-relation/midao-user-relation-biz/src/main/resources/config/bootstrap.yml
Copy-Item midao-count/midao-count-biz/src/main/resources/config/application.example.yml midao-count/midao-count-biz/src/main/resources/config/application.yml
Copy-Item midao-count/midao-count-biz/src/main/resources/config/application-dev.example.yml midao-count/midao-count-biz/src/main/resources/config/application-dev.yml
Copy-Item midao-count/midao-count-biz/src/main/resources/config/bootstrap.example.yml midao-count/midao-count-biz/src/main/resources/config/bootstrap.yml
```

真实的 `application*.yml`、`bootstrap.yml`、`leaf.properties` 和 `generatorConfig.xml` 已被 Git 忽略，请勿在示例文件中填写真实密码、AccessKey 或 Token。
