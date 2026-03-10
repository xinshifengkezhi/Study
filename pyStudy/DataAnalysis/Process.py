"""
1.设计一个类，实现数据的封装
2.设计一个抽象类，定义文件读取的相关功能并实现
3.读取文件，生成数据对象
4.进行数据需求的逻辑计算
5.通过pyecharts绘制
"""
from pyecharts.charts import Bar
from pyecharts.options import *
from pyecharts.globals import ThemeType
from DataAnalysis.FileDefine import *

tr = TextReader("D:/gongcheng/pyStudy/DataAnalysis/2011年1月销售数据.txt")
jr = JsonReader("D:/gongcheng/pyStudy/DataAnalysis/2011年2月销售数据JSON.txt")

janData:list[Record]=tr.readData()
febData:list[Record]=jr.readData()

#数据合并
data:list[Record]=janData+febData

#数据计算
dataDict = {}
for record in data:
    if record.data in dataDict.keys():
        #表明当前日期有记录
        dataDict[record.data]+=record.money
    else:
        dataDict[record.data]=record.money

#图表可视化
bar = Bar(init_opts=InitOpts(theme=ThemeType.LIGHT))
bar.add_xaxis(list(dataDict.keys()))
bar.add_yaxis(" 销售额",list(dataDict.values()),label_opts=LabelOpts(is_show=False,position="right"))
bar.set_global_opts(
        title_opts=TitleOpts(title="每天的销售额")
    )
bar.render("销售额.html")

