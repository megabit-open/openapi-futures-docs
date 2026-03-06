# openapi-futures-docs

## 简介

MGBX 合约交易 API 官方文档及示例代码仓库。本项目帮助开发者快速了解和接入 MGBX 合约交易 API，实现程序化合约交易、持仓管理、行情查询和账户管理等功能。

> **注意**：合约交易需要联系客服开通。请通过官网在线客服或发送邮件申请开通合约交易权限。

## 项目结构

```
openapi-futures-docs/
├── docs/                                   # API 文档
│   ├── OPENAPI-FUTURE-REST.md              # REST API 文档（中文）
│   ├── OPENAPI-FUTURE-REST-EN.md           # REST API 文档（英文）
│   ├── OPENAPI-FUTURE-WEBSOCKET.md         # WebSocket API 文档（中文）
│   └── OPENAPI-FUTURE-WEBSOCKET-EN.md      # WebSocket API 文档（英文）
├── sample/                                 # 示例代码
│   ├── java/                               # Java 示例
│   │   ├── src/main/java/com/example/openapi/
│   │   │   ├── client/                     # API 客户端（ApiClient、配置、异常）
│   │   │   ├── utils/                      # 工具类（签名、认证）
│   │   │   └── test/futures/
│   │   │       ├── order/                  # 下单与持仓示例
│   │   │       ├── query/                  # 行情查询示例
│   │   │       └── websocket/              # WebSocket 示例
│   │   └── pom.xml                         # Maven 配置
│   └── python/                             # Python 示例
│       └── megabit/                        # Python 包
│           ├── lib/                        # 公共库（认证、请求、WebSocket）
│           └── examples/
│               ├── restapi/                # REST API 示例
│               └── websocket/              # WebSocket 示例
├── .gitignore
├── requirements.txt                        # Python 依赖
└── README.md
```

## 功能特性

- **行情数据**：交易对详情、深度、K线、行情、最新成交
- **订单管理**：创建、撤销、查询订单及成交记录
- **持仓管理**：查询持仓、调整杠杆、切换保证金模式、一键平仓
- **止盈止损**：创建和查询止盈止损委托
- **账户管理**：查询余额和资金流水
- **WebSocket 实时数据**：行情推送、用户数据推送（订单、持仓、余额）

## 快速开始

### Java

```bash
cd sample/java
mvn compile
# 运行公共接口测试（无需 API Key）
mvn exec:java -Dexec.mainClass="com.example.openapi.test.futures.query.SystemTimeQueryTest"
```

### Python

```bash
cd sample/python
pip install -r ../../requirements.txt
# 运行公共接口测试（无需 API Key）
python -m megabit.examples.restapi.server_time
```

## 环境配置

| 配置项 | 地址 |
|--------|------|
| REST API 基础地址 | `https://open.mgbx.com` |
| WebSocket 行情地址 | `wss://open.mgbx.com/fut/v1/ws/market` |
| WebSocket 用户地址 | `wss://open.mgbx.com/fut/v1/ws/user` |

修改 API 地址请更新：
- **Python**：`sample/python/megabit/lib/env_conf.py`
- **Java**：各测试类中的 `BASE_URL` 常量

## API 文档

- [合约 REST API 文档（中文）](docs/OPENAPI-FUTURE-REST.md)
- [合约 REST API 文档（英文）](docs/OPENAPI-FUTURE-REST-EN.md)
- [合约 WebSocket API 文档（中文）](docs/OPENAPI-FUTURE-WEBSOCKET.md)
- [合约 WebSocket API 文档（英文）](docs/OPENAPI-FUTURE-WEBSOCKET-EN.md)

## 注意事项

1. 请妥善保管 API Key 和 Secret Key，切勿泄露到公开仓库。
2. 建议先使用公共接口验证连通性，配置 API 凭证后再测试私有接口。
3. 合约交易涉及杠杆，请注意风险管理。
4. API 调用有频率限制，请合理控制请求频率。
