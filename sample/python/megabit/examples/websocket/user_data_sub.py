import logging
from megabit.lib.wss_connect import send_wss_message
from megabit.lib.env_conf import base_url, wssuser_url


def user_data_subscription(params):
    """
    通过 WebSocket 订阅用户数据。

    :param params: 订阅消息（必须包含 listenKey）
    """
    return send_wss_message(wssuser_url, params)


if __name__ == '__main__':
    from megabit.examples.restapi.user_listen_key import get_user_listen_key

    # 获取 listenKey 用于身份验证
    res_json = get_user_listen_key(base_url, {})
    listenKey = res_json["data"]

    # 订阅用户数据流
    message_to_send = {
        "req": "sub_user",
        "listenKey": listenKey
    }

    user_data_subscription(message_to_send)
