import logging

from megabit.lib.request_utils import send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def get_quotation_depth(url, headers=None, params=None):
    """
    获取深度数据
    GET /fut/v1/public/q/depth
    """
    api_url = url + "/fut/v1/public/q/depth"
    return send_request("GET", api_url, headers, params)


if __name__ == "__main__":
    base_api_url = base_url
    params = {
        "symbol": "btc_usdt",
        "level": "5",               # 档位数: 1, 5, 10, 20...
    }
    resp_json = get_quotation_depth(base_api_url, None, params)
    logging.info("深度数据响应: %s", resp_json)
