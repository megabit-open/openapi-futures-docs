import logging

from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def create_order(url, params=None):
    """
    创建订单
    POST /fut/v1/order/create
    """
    api_url = url + "/fut/v1/order/create"
    return private_send_request("POST", api_url, params)


if __name__ == "__main__":
    base_api_url = base_url
    params = {
        "symbol": "btc_usdt",       # 交易对
        "orderSide": "BUY",         # 买卖方向 BID-买入 ASK-卖出
        "orderType": "MARKET",      # 订单类型 LIMIT-限价 MARKET-市价
        "positionSide": "LONG",     # 持仓方向 LONG-多仓 SHORT-空仓
        "origQty": "1",             # 数量
    }
    # 下市价单
    create_order(base_api_url, params)
