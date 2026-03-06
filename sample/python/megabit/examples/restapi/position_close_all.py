import logging

from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def position_close_all(url, params=None):
    """
    一键平仓
    POST /fut/v1/position/close-all
    """
    api_url = url + "/fut/v1/position/close-all"
    return private_send_request("POST", api_url, params)


if __name__ == "__main__":
    from megabit.examples.restapi.order_create import create_order

    base_api_url = base_url

    # 下市价做多单
    params = {
        "symbol": "btc_usdt",       # 交易对
        "orderSide": "BUY",         # 买卖方向 BID-买入 ASK-卖出
        "orderType": "MARKET",      # 订单类型 LIMIT-限价 MARKET-市价
        "positionSide": "LONG",     # 持仓方向 LONG-多仓 SHORT-空仓
        "origQty": "1",             # 数量
    }
    create_order(base_api_url, params)

    # 一键平仓
    close_all_params = {
        # "symbol": "btc_usdt",          # 可选: 按交易对筛选
        # "contractType": "PERPETUAL"     # 可选: 按合约类型筛选
    }
    position_close_all(base_api_url, close_all_params)
