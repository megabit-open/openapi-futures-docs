import logging

from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def get_order_detail(url, params=None):
    """
    获取订单详情
    GET /fut/v1/order/detail
    """
    api_url = url + "/fut/v1/order/detail"
    return private_send_request("GET", api_url, params)


if __name__ == "__main__":
    base_api_url = base_url
    params = {
        "orderId": "598614226755860480"  # 替换为实际的订单ID
    }
    resp_json = get_order_detail(base_api_url, params)
