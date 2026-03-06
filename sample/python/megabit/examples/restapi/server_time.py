import logging
import time
from megabit.lib.request_utils import send_request
from megabit.lib.env_conf import base_url

logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


def get_server_time(url, headers=None, payload=None):
    """
    获取服务器时间
    GET /fut/v1/public/time
    """
    api_url = url + "/fut/v1/public/time"
    logging.info("本地时间: %s", str(int(time.time() * 1000)))
    return send_request("GET", api_url, headers, payload)


if __name__ == "__main__":
    base_api_url = base_url
    resp_json = get_server_time(base_api_url)
