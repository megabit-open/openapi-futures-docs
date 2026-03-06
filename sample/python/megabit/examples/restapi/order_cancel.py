import logging
import time
from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def order_cancel(url, params=None):
    """
    撤销订单
    POST /fut/v1/order/cancel
    """
    api_url = url + "/fut/v1/order/cancel"
    return private_send_request("POST", api_url, params)


if __name__ == "__main__":
    from megabit.examples.restapi.order_create import create_order

    base_api_url = base_url

    # 先下一个限价单
    req_data = create_order(base_url, {
        "symbol": "btc_usdt",       # 交易对
        "orderSide": "BUY",         # 买卖方向 BID-买入 ASK-卖出
        "orderType": "LIMIT",       # 订单类型 LIMIT-限价 MARKET-市价
        "positionSide": "LONG",     # 持仓方向 LONG-多仓 SHORT-空仓
        "price": "60000",           # 价格
        "origQty": "1"              # 数量
    })
    time.sleep(2)
    # 撤销订单
    params = {
        "orderId": req_data['data']
    }
    order_cancel(base_api_url, params)
