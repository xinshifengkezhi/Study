from pyecharts.charts import Line
import json

usa = open("D:\gongcheng\PythonCode\Study\美国.txt","r",encoding="UTF-8")
usaData = usa.read()
# 去掉数据中不合规的开头结尾
usaData = usaData.replace("jsonp_1629344292311_69436(","")
usaData = usaData[:-2]#去掉末尾的两个字符

usaDict = json.loads(usaData)
#获取数据
usaTrend = usaDict['data'][0]['trend']
usaTime = usaTrend['updateDate'][:314]

usaNum = usaTrend['list'][0]['data'][:314]

line = Line()

line.add_xaxis(usaTime)

line.add_yaxis("确诊人数",usaNum)

line.render()

usa.close()