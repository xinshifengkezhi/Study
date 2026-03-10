from pyecharts.charts import Map
import json
from pyecharts.options import *

epidemic = open("D:/gongcheng/pyStudy/map/疫情.txt","r",encoding="UTF-8")
data = epidemic.read()

epidemic.close()

#取数据
dataDict = json.loads(data)
provinceData = dataDict["areaTree"][0]["children"]

# 取出元组
dataList = []
for province in provinceData:
    provinceName = province["name"]
    if (provinceName == "上海" or provinceName == "北京" or provinceName == "重庆" or provinceName == "天津") :
        provinceName+="市"
    elif(provinceName == "香港" or provinceName == "澳门"):
        provinceName+="特别行政区"
    else:
        provinceName+="省"
    if provinceName == "内蒙古省":
        provinceName = "内蒙古自治区"
    if provinceName == "新疆省":
        provinceName = "新疆维吾尔自治区"
    if provinceName == "广西省":
        provinceName = "广西壮族自治区"
    if provinceName == "宁夏省":
        provinceName = "宁夏回族自治区"
    if provinceName == "西藏省":
        provinceName = "西藏自治区"
    provinceNum = province["total"]["confirm"]
    dataList.append((provinceName,provinceNum))

print(dataList)

#开始绘图
map = Map()

map.add("各省份确诊人数",dataList,"china")

map.set_global_opts(
    title_opts = TitleOpts(title="全国疫情地图"),
    visualmap_opts = VisualMapOpts(
        is_show=True,  #是否显示
        is_piecewise=True,  #是否分段
        pieces=[
            {"min":1,"max":99,"lable":"1~99","color":"#CCFFFF"},
            {"min":100,"max":999,"lable":"100~999","color":"#FFFF99"},
            {"min":1000,"max":4999,"lable":"1000~4999","color":"#FF9966"},
            {"min":5000,"max":9999,"lable":"5000~9999","color":"#FF6666"},
            {"min":10000,"max":99999,"lable":"10000~99999","color":"#CC3333"},
            {"min":100000,"lable":"100000+","color":"#990033"},

        ]
    )
)

map.render("全国疫情地图.html")