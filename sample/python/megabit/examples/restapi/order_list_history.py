import logging

from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def get_order_history_list(url, params=None):
    """
    获取历史订单列表
    GET /fut/v1/order/list-history
    """
    api_url = url + "/fut/v1/order/list-history"
    return private_send_request("GET", api_url, params)


if __name__ == "__main__":
    base_api_url = base_url
    params = {
        "symbol": "btc_usdt"
    }
    resp_json = get_order_history_list(base_api_url, params)
