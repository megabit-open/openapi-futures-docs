import logging

from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def position_change_type(url, params=None):
    """
    切换持仓模式
    POST /fut/v1/position/change-type
    """
    api_url = url + "/fut/v1/position/change-type"
    return private_send_request("POST", api_url, params)


if __name__ == "__main__":
    base_api_url = base_url
    params = {
        "symbol": "btc_usdt",
        "positionType": "ISOLATED",          # 持仓模式 CROSSED-全仓 ISOLATED-逐仓
        "positionModel": "DISAGGREGATION"    # 仓位模式: DISAGGREGATION / MERGE
    }
    resp_json = position_change_type(base_api_url, params)
