# Ragent 练习工程（ragent-practice）

跟着 `../ragent-main/教学文档/` 从零手敲 Ragent 的训练场。

## 三者怎么配合

- **教学文档**（`../ragent-main/教学文档/`）= 讲义。告诉你这一步写哪个文件、写什么、为什么。
- **本工程** = 你自己敲代码的地方，从空白填到完整。
- **原项目源码**（`../ragent-main/`）= 标准答案。卡住了或敲完了再翻来对照。

> 不要对着源码抄！自己照文档敲，敲完和源码对差异，才能真吃透。

## 当前状态（空骨架）

```
ragent-practice/
├── pom.xml                父 pom（3 模块，依赖管理已配好）
├── framework/             地基层（空，待填 03-06 篇）
├── infra-ai/              AI 基础设施层（空，待填 15-18 篇）
└── bootstrap/             业务主模块
    └── RagentApplication  唯一的启动类（最小壳）
```

已配好：父 pom + 3 模块 pom + Maven Wrapper + 最小 application.yaml（禁用了中间件自动连接，能空跑）。

## 第一步：验证能启动

```bash
# 在 ragent-practice 目录下
./mvnw -pl bootstrap -am spring-boot:run
```

看到 `Started RagentApplication` 就成功了——环境通了，可以开始跟 `01` 篇学习。

## 学习路线（对照教学文档）

| 阶段 | 篇目 | 在哪个模块敲 |
|---|---|---|
| 一 地基 | 01-06 | framework + 配置 |
| 二 骨架 | 07-08 | bootstrap（user / knowledge） |
| 三 数据进得来 | 09-14 | bootstrap（core / ingestion / knowledge） |
| 四 模型用得上 | 15-18 | infra-ai |
| 五 问答转起来 ★ | 19-28 | bootstrap（rag） |
| 六 扛得住看得见 | 29-33 | framework + bootstrap |

## 建议的敲码节奏

每敲完一篇：
1. `./mvnw compile` 确认能编译
2. 和原项目对应源码对照，看差异
3. 默念该篇每个知识点的"面试怎么问"
4. `git add . && git commit -m "完成 0X 篇"` 留个存档
