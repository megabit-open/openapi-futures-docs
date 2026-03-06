import hashlib
import hmac
import logging
import requests

logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')


def sort_params(params):
    """
    将请求参数按键名字母顺序排序。

    :param params: 请求参数字典
    :return: 排序后的参数字符串
    """
    sorted_params = sorted(params.items())
    param_str = '&'.join([f"{key}={value}" for key, value in sorted_params])
    return param_str


def hmac_sha256(api_secret, message):
    """
    计算 HMAC-SHA256 哈希值。

    :param api_secret: 密钥（bytes）
    :param message: 待哈希的消息（bytes）
    :return: HMAC-SHA256 哈希的十六进制字符串
    """
    h = hmac.new(api_secret, message, hashlib.sha256)
    return h.hexdigest()


def gen_Signature(api_secret, payload, milliseconds):
    """
    生成请求签名。

    :param api_secret: 密钥字符串
    :param payload: 请求参数字典
    :param milliseconds: 当前毫秒级时间戳
    :return: 签名字符串
    """
    sorted_param_str = sort_params(payload)
    logging.info("排序后的参数: %s", sorted_param_str)

    params_with_timestamp = sorted_param_str + "&timestamp=" + milliseconds
    logging.info("带时间戳的参数: %s", params_with_timestamp)

    signature = hmac_sha256(api_secret.encode('utf-8'), params_with_timestamp.encode('utf-8'))
    logging.info("生成的签名: %s", signature)
    return signature


def getWssAutoTokenByApi(url, headers):
    """
    通过 REST API 获取 WebSocket 认证 Token。

    :param url: API 接口地址
    :param headers: 带认证信息的请求头
    :return: Token 字符串，失败返回 None
    """
    resp = requests.get(url, headers=headers)
    if resp.status_code == 200:
        data = resp.json()
        logging.info("Token 响应: %s", data)
        if data['data'] is not None:
            return data['data']
        else:
            logging.error("获取 Token 失败, code: %s, message: %s", data['data'], data['message'])
            return None
    else:
        logging.error("请求失败, 状态码: %s", resp.status_code)
        return None
