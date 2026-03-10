from pyecharts.charts import Bar,Timeline
from pyecharts.options import *

epidemic = open("D:/gongcheng/pyStudy/bar/1960-2019全球GDP数据.csv","r",encoding="GB2312")
lines = epidemic.readlines()
epidemic.close()

#删除第一行
lines.pop(0)

#时间线对象
time = Timeline()

# 构建字典
dataDict = {}
for line in lines:
    #split()字符串分割函数，参数为分割符
    year = int(line.split(",")[0])
    country = line.split(",")[1]
    gdp = float(line.split(",")[2])
    try:
        dataDict[year].append((country,gdp))#如果是第一次加入，这里会传出异常
    except:
        dataDict[year] = []#捕获异常后，先创建一个列表，再添加元素
        dataDict[year].append((country,gdp))

#按年份排序
yearList = sorted(dataDict.keys())

#绘制图标
for year in yearList:
    #列表按gdp排序
    dataDict[year].sort(key = lambda element: element[1],reverse=True)
    show = dataDict[year][0:8]#数据切片取前八位
    xData=[]
    yData=[]
    for ctry in show:
        xData.append(ctry[0])
        yData.append(ctry[1]/100000000)

    #构建柱状图
    bar = Bar()
    #将数据显示顺序反转
    xData.reverse()
    yData.reverse()
    bar.add_xaxis(xData)
    bar.add_yaxis("GDP（亿）",yData,label_opts=LabelOpts(position="right"))
    bar.reversal_axis()#翻转xy轴
    bar.set_global_opts(
        title_opts=TitleOpts(title=f"{year}年全球前八GDP")
    )
    time.add(bar,str(year))

#自动播放设置
time.add_schema(
    play_interval=1000,
    is_timeline_show=True,
    is_auto_play=True,
    is_loop_play=False
)

time.render("基础动态柱状图.html")

