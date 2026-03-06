import logging

from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def position_adjust_leverage(url, params=None):
    """
    调整杠杆
    POST /fut/v1/position/adjust-leverage
    """
    api_url = url + "/fut/v1/position/adjust-leverage"
    return private_send_request("POST", api_url, params)


if __name__ == "__main__":
    base_api_url = base_url
    params = {
        "symbol": "btc_usdt",
        "leverage": "150",
    }
    resp_json = position_adjust_leverage(base_api_url, params)
