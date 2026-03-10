import numpy as np

def color2num(str):
    dict = {"红":0.50,"黄":0.51,"蓝":0.52,"绿":0.53,"紫":0.54,"粉":0.55}
    return dict[str]

data = np.loadtxt("data1.csv",delimiter=",",converters={1:color2num},encoding="gbk")
#将数据打散
np.random.shuffle(data)
#拆分训练集和测试集
testdata = data[0:100]
traindata = data[100:-1]

np.savetxt("data1_test.csv",testdata,delimiter=",",fmt="%.2f")
np.savetxt("data1_train.csv",traindata,delimiter=",",fmt="%.2f")