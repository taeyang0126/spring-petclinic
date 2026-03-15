# Repository Guidelines

## Project Structure & Module Organization
本仓库是单模块 Spring Boot 应用（Java 17+），按业务特性组织代码：
- `src/main/java/.../owner`、`vet`、`system`、`model`：领域模型与 Web 逻辑。
- `src/main/resources/templates`：Thymeleaf 页面模板。
- `src/main/resources/static`：CSS、字体与图片资源。
- `src/main/resources/db/{h2,mysql,postgres,hsqldb}`：建表与初始化脚本。
- `src/test/java`：单元测试、Controller 测试与集成测试。
- `src/test/jmeter`：性能测试计划文件。

## Build, Test, and Development Commands
- `./mvnw spring-boot:run`：使用默认 H2 配置本地启动。
- `./mvnw package`：打包可执行 JAR 到 `target/`。
- `./mvnw -B verify`：执行接近 CI 的完整校验（格式、静态检查、测试、报告）。
- `./mvnw test`：仅运行测试。
- `./mvnw -Dtest=OwnerControllerTests test`：运行单个测试类。
- `./mvnw package -P css`：从 SCSS 重新生成 CSS。
- `./gradlew build`：Gradle 构建方式（CI 也会执行）。

## Coding Style & Naming Conventions
严格遵循 `.editorconfig`：
- Java/XML：Tab 缩进，宽度 4。
- HTML/SQL/LESS 与 `pom.xml`：2 空格缩进。
- 文件编码 UTF-8，换行 LF，文件末尾保留空行。

命名建议保持 Spring 风格：
- 控制器以 `Controller` 结尾，仓储以 `Repository` 结尾，测试以 `*Tests` 结尾。
- 包名小写，按业务域分组（如 `owner`、`vet`）。

格式与静态检查由 Spring Java Format 与 NoHTTP Checkstyle 在 `validate` 阶段强制执行。

## Testing Guidelines
测试基于 JUnit Jupiter（`spring-boot-starter-test`），MySQL 相关集成场景使用
Testcontainers。
- 测试代码应放在对应业务包下，优先“小而专注”的单元/控制器测试。
- 测试类命名使用 `*Tests`，单个测试方法聚焦一个行为。
- 提交 PR 前运行 `./mvnw verify`，确保 JaCoCo 报告与质量门禁通过。

## Commit & Pull Request Guidelines
历史提交同时存在 conventional 前缀（如 `feat:`、`fix:`）和简短祈使句风格；
建议使用“简短祈使句 + 可选前缀”。

每个提交都必须包含 DCO 签名，例如：
`git commit -s -m "fix: validate pet birth date edge case"`。

PR 建议满足：
- 目标分支为 `dev`；
- 说明行为变更与受影响 profile；
- 关联对应 issue；
- 涉及页面/模板变更时附截图。
