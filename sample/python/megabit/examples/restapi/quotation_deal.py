import logging

from megabit.lib.request_utils import send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def get_quotation_deal(url, headers=None, params=None):
    """
    获取最新成交
    GET /fut/v1/public/q/deal
    """
    api_url = url + "/fut/v1/public/q/deal"
    return send_request("GET", api_url, headers, params)


if __name__ == "__main__":
    base_api_url = base_url
    params = {
        "symbol": "btc_usdt",
    }
    resp_json = get_quotation_deal(base_api_url, None, params)
    logging.info("最新成交响应: %s", resp_json)
