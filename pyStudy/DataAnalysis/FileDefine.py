"""
文件相关类
"""
from DataAnalysis.DataDefine import Record
import json


class FileReader:

    def readData(self) -> list[Record]:
        # 将各类文件数据均封装为record对象
        pass


class TextReader(FileReader):

    def __init__(self, path):
        self.path = path  # 定义成员变量记录文件的路径

    def readData(self) -> list[Record]:
        f = open(self.path, "r", encoding="UTF-8")

        recordList = []
        for line in f.readlines():
            # 消除回车符
            line = line.strip()
            dataList = line.split(",")
            record = Record(dataList[0], dataList[1], int(dataList[2]), dataList[3])
            recordList.append(record)

        f.close()
        return recordList


class JsonReader(FileReader):

    def __init__(self, path):
        self.path = path

    def readData(self) -> list[Record]:
        f = open(self.path, "r", encoding="UTF-8")

        recordList = []
        for line in f.readlines():
            dataDict = json.loads(line)
            record = Record(dataDict["date"], dataDict["order_id"], dataDict["money"], dataDict["province"])
            recordList.append(record)

        f.close()
        return recordList

"""
临时测试：
if __name__ == '__main__':
    tr = TextReader("D:/gongcheng/pyStudy/DataAnalysis/2011年1月销售数据.txt")
    jr = JsonReader("D:/gongcheng/pyStudy/DataAnalysis/2011年2月销售数据JSON.txt")
    list1 = tr.readData()
    list2 = jr.readData()

    for data in list1:
        print(data)

    for data in list2:
        print(data)
"""