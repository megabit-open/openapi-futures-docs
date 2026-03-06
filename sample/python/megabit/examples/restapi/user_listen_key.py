import logging

from megabit.lib.request_utils import private_send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def get_user_listen_key(url, params=None):
    """
    获取用户数据 WebSocket 订阅的 listenKey
    GET /fut/v1/user/listen-key
    """
    api_url = url + "/fut/v1/user/listen-key"
    return private_send_request("GET", api_url, params)


if __name__ == "__main__":
    base_api_url = base_url
    resp_json = get_user_listen_key(base_api_url, {})
    logging.info("listenKey 响应: %s", resp_json)
