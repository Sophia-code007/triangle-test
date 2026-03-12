plugins {
    // 启用Java插件，支持编译、测试、打包
    id("java")
    // 启用应用程序插件，可选，方便运行主类
    id("application")
}

// 项目基础信息
group = "org.example"
version = "1.0-SNAPSHOT"

// Java版本配置，和你的JDK1.8匹配
java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

// 仓库配置，优先用阿里云镜像，下载依赖速度快
repositories {
    mavenLocal()
    maven("https://maven.aliyun.com/repository/public")
    mavenCentral()
}

// 依赖配置，添加JUnit5测试需要的包
dependencies {
    // JUnit5核心依赖
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.8.2")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.8.2")
}

// 测试任务配置，让Gradle支持运行JUnit5的用例
tasks.test {
    useJUnitPlatform()
    // 运行测试时，在控制台显示详细的结果
    testLogging {
        events("PASSED", "FAILED", "SKIPPED")
    }
}
