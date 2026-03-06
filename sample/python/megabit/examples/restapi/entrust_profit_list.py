import logging

from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def get_entrust_profit_list(url, params=None):
    """
    获取止盈止损委托列表
    GET /fut/v1/entrust/profit-list
    """
    api_url = url + "/fut/v1/entrust/profit-list"
    return private_send_request("GET", api_url, params)


if __name__ == "__main__":
    base_api_url = base_url
    params = {
        "symbol": "btc_usdt"
    }
    resp_json = get_entrust_profit_list(base_api_url, params)
