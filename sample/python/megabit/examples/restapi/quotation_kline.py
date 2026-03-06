import logging

from megabit.lib.request_utils import send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def get_quotation_kline(url, headers=None, params=None):
    """
    获取K线数据
    GET /fut/v1/public/q/kline
    """
    api_url = url + "/fut/v1/public/q/kline"
    return send_request("GET", api_url, headers, params)


if __name__ == "__main__":
    base_api_url = base_url
    params = {
        "symbol": "btc_usdt",
        "interval": "1m",          # K线周期: 1m, 5m, 15m, 30m, 1h, 4h, 1d, 1w, 1M
    }
    resp_json = get_quotation_kline(base_api_url, None, params)
    logging.info("K线数据响应: %s", resp_json)
