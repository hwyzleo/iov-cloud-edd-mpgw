# SPEC-Driven Development 约束文档
- 参考 Notion Page ID: 37d0ec7a4b9280bd8c84c922f57f6d3e

# 全局研发环境与行为准则
- 参考 Notion Page ID: 37d0ec7a4b928005aee8d863af5b2518

# 开源车联网研发与行为准则
- 参考 Notion Page ID: 37d0ec7a4b92802d8915c7c310e24486

# 当前项目需求文档
- 参考 Notion Page ID: 2720ec7a4b9283758e06813ba00ace78
- 变更记录 Notion Page ID: a520ec7a4b9282fcbc238199702853ed

# 当前项目设计文档
- 参考 Notion Page ID: 5780ec7a4b9282d0ba0f81675c3aec81
- 变更记录 Notion Page ID: 5830ec7a4b928305b569012dbf681371

# 当前项目系统架构文档
- 参考 Notion Page ID: 5ff0ec7a4b928323a0fc818ae0e4b606

# 当前项目功能架构文档
- 参考 Notion Page ID: fd50ec7a4b9282368325815a2231e9ef

# 当前项目数据库文档
- 参考 Notion Page ID: 4e30ec7a4b928380add481b84fda3e60

# 当前项目错误码文档
- 参考 Notion Page ID: 6350ec7a4b9283caa2aa01812cdaf12b

# 工程约束
- 本服务为管理后台网关（EDD-MPGW，Spring Cloud Gateway），只承担路由、鉴权、限流与请求体安全过滤等横切能力；业务语义、内容安全渲染与数据持久化由下游服务负责。
- 源码根目录：`iov-cloud-edd-mpgw`（单模块）；发布流水线：Jenkins `iov-cloud-edd-mpgw`；推送 `main` 后 GitHub `Sync to Gitee` 工作流同步镜像。
- 变更流程遵循 SPEC 驱动：需求/设计变更先在本项目变更记录建 CR，评审通过后合入 SPEC 正文，再实现、测试与发布。

# graphify

This project has a graphify knowledge graph at graphify-out/.

Rules:
- Before answering architecture or codebase questions, read graphify-out/GRAPH_REPORT.md for god nodes and community structure
- If graphify-out/wiki/index.md exists, navigate it instead of reading raw files
- For cross-module "how does X relate to Y" questions, prefer `graphify query "<question>"`, `graphify path "<A>" "<B>"`, or `graphify explain "<concept>"` over grep — these traverse the graph's EXTRACTED + INFERRED edges instead of scanning files
- After modifying code files in this session, run `graphify update .` to keep the graph current (AST-only, no API cost)
