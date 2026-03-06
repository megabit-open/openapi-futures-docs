import logging

from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def get_balance_list(url, params=None):
    """
    获取资产列表
    GET /fut/v1/balance/list
    """
    api_url = url + "/fut/v1/balance/list"
    return private_send_request("GET", api_url, params)


if __name__ == "__main__":
    base_api_url = base_url
    params = {
        "balanceType": "CONTRACT"    # 资产类型筛选
    }
    resp_json = get_balance_list(base_api_url, params)
