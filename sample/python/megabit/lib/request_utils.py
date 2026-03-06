import logging
import requests
import uuid
from megabit.lib.authentication import gen_Signature
from megabit.lib.env_conf import accessKey, secretKey
from megabit.lib.log_utils import log_current_milliseconds, log_request

# 创建独立的日志记录器
logger = logging.getLogger('request_utils_logger')
logger.propagate = False
logger.setLevel(logging.INFO)

# 创建控制台处理器
console_handler = logging.StreamHandler()
console_handler.setLevel(logging.INFO)

# 设置日志格式
formatter = logging.Formatter('%(asctime)s - %(name)s - %(levelname)s - %(message)s')
console_handler.setFormatter(formatter)

logger.addHandler(console_handler)


def send_request(method, url, headers, params):
    """
    发送 HTTP 请求并记录日志。

    :param method: HTTP 方法，如 'GET'、'POST'
    :param url: 请求地址
    :param headers: 请求头
    :param params: 请求参数
    :return: 响应 JSON 数据，异常返回 None
    """
    logger.info("请求地址: %s", url)
    logger.info("请求头: %s", headers)
    logger.info("请求参数: %s", params)
    try:
        request_obj = requests.Request(method, url, headers=headers, params=params)
        prepared = request_obj.prepare()
        with requests.Session() as session:
            responses = session.send(prepared)
            if responses.text:
                logger.info(responses.text)
            else:
                logger.info("响应体为空")
        responses.raise_for_status()
        return responses.json()
    except requests.exceptions.HTTPError as http_err:
        logger.error("HTTP 错误: %s", http_err)
        logger.error("错误响应: %s", responses.text if 'responses' in locals() else '')
        return None
    except requests.exceptions.RequestException as req_err:
        logger.error("请求错误: %s", req_err)
        return None
    except Exception as e:
        logger.error("未知错误: %s", e)
        return None


def private_send_request(method, url, params):
    """
    发送带 HMAC-SHA256 签名认证的 HTTP 请求。

    :param method: HTTP 方法，如 'GET'、'POST'
    :param url: 请求地址
    :param params: 请求参数
    :return: 响应 JSON 数据，异常返回 None
    """
    current_milliseconds = log_current_milliseconds()
    signature = gen_Signature(secretKey, params, current_milliseconds)
    full_nonce = str(uuid.uuid4())
    nonce = full_nonce[:len(full_nonce) // 2]
    # 设置认证请求头
    headers = {
        "X-Access-Key": accessKey,
        "X-Signature": signature,
        "X-Request-Timestamp": current_milliseconds,
        "X-Request-Nonce": nonce
    }
    log_request(headers, params)

    return send_request(method, url, headers, params)
