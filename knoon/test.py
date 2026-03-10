import numpy as np

data = np.loadtxt("data0.csv",delimiter=",")
#将数据打散
np.random.shuffle(data)
#拆分训练集和测试集
testdata = data[0:100]
traindata = data[100:-1]

np.savetxt("data0_test.csv",testdata,delimiter=",",fmt="%d")
np.savetxt("data0_train.csv",traindata,delimiter=",",fmt="%d")