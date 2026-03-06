import logging
import time


def log_current_milliseconds(prefix: str = "当前时间") -> str:
    """
    记录当前毫秒级时间戳并返回字符串。

    :param prefix: 日志前缀
    :return: 当前毫秒级时间戳字符串
    """
    current_milliseconds = str(int(time.time() * 1000))
    logging.info("%s: %s", prefix, current_milliseconds)
    return current_milliseconds


def log_request(headers: dict, params: dict,
                headers_prefix: str = "请求头",
                params_prefix: str = "请求参数") -> None:
    """
    记录请求头和请求参数。
    """
    logging.info("%s: %s", headers_prefix, headers)
    logging.info("%s: %s", params_prefix, params)
