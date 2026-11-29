# 多阶段构建：先用 Maven 打包 WAR，再放入 Tomcat 运行
# 阶段一：构建
# 基于Tomcat9运行环境
FROM maven:3.9-eclipse-temurin-11 AS build
WORKDIR /build
# 先拷贝 pom 以利用依赖缓存
COPY pom.xml .
RUN mvn -B -q dependency:go-offline || true
# 拷贝源码并打包（跳过测试以加快构建）
COPY src ./src
RUN mvn -B -q clean package -DskipTests

# 阶段二：运行
FROM tomcat:9-jdk11-temurin
# 移除默认应用，部署我们的 WAR 为 ROOT（访问根路径即可）
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /build/target/*.war /usr/local/tomcat/webapps/ROOT.war

# 数据库连接通过环境变量注入（见 docker-compose.yml），不写入镜像
# JDBC_URL / JDBC_USERNAME / JDBC_PASSWORD

EXPOSE 8080
CMD ["catalina.sh", "run"]
