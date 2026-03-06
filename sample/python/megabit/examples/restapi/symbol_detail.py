import logging

from megabit.lib.request_utils import send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def get_symbol_detail(url, headers=None, params=None):
    """
    获取交易对详情
    GET /fut/v1/public/symbol/detail
    """
    api_url = url + "/fut/v1/public/symbol/detail"
    return send_request("GET", api_url, headers, params)


if __name__ == "__main__":
    base_api_url = base_url
    params = {"symbol": "btc_usdt"}
    resp_json = get_symbol_detail(base_api_url, None, params)
    logging.info("交易对详情响应: %s", resp_json)
