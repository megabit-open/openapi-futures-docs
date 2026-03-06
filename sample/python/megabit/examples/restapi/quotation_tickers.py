import logging

from megabit.lib.request_utils import send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def get_quotation_tickers(url, headers=None, params=None):
    """
    获取所有行情
    GET /fut/v1/public/q/tickers
    """
    api_url = url + "/fut/v1/public/q/tickers"
    return send_request("GET", api_url, headers, params)


if __name__ == "__main__":
    base_api_url = base_url
    resp_json = get_quotation_tickers(base_api_url)
    logging.info("所有行情响应: %s", resp_json)
