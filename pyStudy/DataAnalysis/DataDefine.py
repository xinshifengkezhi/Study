"""
数据定义
"""

class Record:

    def __init__(self,data,orderId,money,province):
        self.data=data
        self.orderId=orderId
        self.money=money
        self.province=province

    def __str__(self):
        return f"{self.data},{self.orderId},{self.money},{self.province}"