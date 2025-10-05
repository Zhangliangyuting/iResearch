# 用 maven 镜像作为构建阶段
FROM maven:3.9.6-eclipse-temurin-17 AS builder

WORKDIR /app
# 把当前目录（包含 pom.xml 和 src）复制到容器 /app
COPY . .

# 编译并打包，跳过测试
RUN mvn clean package -DskipTests


# 用更小的 JDK 镜像作为运行阶段
FROM eclipse-temurin:17-jdk

WORKDIR /app
# 只把编译好的 jar 包拷贝到运行镜像
COPY --from=builder /app/target/*.jar app.jar

# 启动命令
ENTRYPOINT ["java", "-jar", "app.jar"]
