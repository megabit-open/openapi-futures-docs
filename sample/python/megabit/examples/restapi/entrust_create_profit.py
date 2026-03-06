import logging
import time
from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def entrust_create_profit(url, params=None):
    """
    创建止盈止损委托
    POST /fut/v1/entrust/create-profit
    """
    api_url = url + "/fut/v1/entrust/create-profit"
    return private_send_request("POST", api_url, params)


if __name__ == "__main__":
    from megabit.examples.restapi.order_create import create_order
    from megabit.examples.restapi.position_close_all import position_close_all
    from megabit.examples.restapi.position_list import get_position_list

    base_api_url = base_url

    # 下市价做多单
    create_order(base_url, {
        "symbol": "btc_usdt",       # 交易对
        "orderSide": "BUY",         # 买卖方向 BID-买入 ASK-卖出
        "orderType": "MARKET",      # 订单类型 LIMIT-限价 MARKET-市价
        "positionSide": "LONG",     # 持仓方向 LONG-多仓 SHORT-空仓
        "origQty": "1",             # 数量
    })
    # 查询持仓获取 positionId
    req_data = get_position_list(base_url, {"symbol": "btc_usdt"})

    # 创建止盈委托
    params = {
        "symbol": "btc_usdt",
        "positionId": req_data['data'][0]['positionId'],
        "triggerProfitPrice": "150000",       # 止盈触发价格
        "triggerPriceType": "LATEST_PRICE",   # 触发价格类型: LATEST_PRICE / MARK_PRICE
        "origQty": "1"                        # 委托数量
    }
    entrust_create_profit(base_api_url, params)
    time.sleep(5)
    # 一键平仓
    position_close_all(base_url, {})
