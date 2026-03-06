import logging

from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def position_margin(url, params=None):
    """
    调整保证金
    POST /fut/v1/position/margin
    """
    api_url = url + "/fut/v1/position/margin"
    return private_send_request("POST", api_url, params)


if __name__ == "__main__":
    from megabit.examples.restapi.position_change_type import position_change_type
    from megabit.examples.restapi.order_create import create_order
    from megabit.examples.restapi.position_close_all import position_close_all
    from megabit.examples.restapi.position_list import get_position_list

    base_api_url = base_url

    # 切换到逐仓模式
    position_change_type(base_url, {
        "symbol": "btc_usdt",
        "positionType": "ISOLATED",
        "positionModel": "DISAGGREGATION"
    })
    # 下市价做多单
    create_order(base_url, {
        "symbol": "btc_usdt",       # 交易对
        "orderSide": "BUY",         # 买卖方向 BID-买入 ASK-卖出
        "orderType": "MARKET",      # 订单类型 LIMIT-限价 MARKET-市价
        "positionSide": "LONG",     # 持仓方向 LONG-多仓 SHORT-空仓
        "origQty": "1",             # 数量
    })
    # 查询持仓
    req_data = get_position_list(base_url, {"symbol": "btc_usdt"})
    # 调整逐仓保证金
    position_margin(base_url, {
        "symbol": "btc_usdt",
        "positionSide": "LONG",
        "positionId": req_data['data'][0]['positionId'],
        "margin": "1",              # 保证金金额
        "type": "ADD",              # ADD-增加 SUB-减少
    })
    # 一键平仓
    position_close_all(base_url, {})
