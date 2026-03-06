import logging

from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def get_balance_bills(url, params=None):
    """
    获取资金流水
    GET /fut/v1/balance/bills
    """
    api_url = url + "/fut/v1/balance/bills"
    return private_send_request("GET", api_url, params)


if __name__ == "__main__":
    base_api_url = base_url
    params = {
        # 可选筛选参数:
        # "coin": "USDT",
        # "startTime": 0,
        # "endTime": 0,
    }
    resp_json = get_balance_bills(base_api_url, params)
    logging.info("资金流水响应: %s", resp_json)
