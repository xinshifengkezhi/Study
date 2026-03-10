import numpy as np
import collections as col

data = np.array([
    [154,1],
    [126,2],
    [70,2],
    [196,2],
    [161,2],
    [371,4]
])
#输入值
feature = (data[:,0])
#结果
label = (data[:,1])
#预测点
predictPoint = 200
#计算距离
distance = list(map(lambda x:abs(predictPoint-x),feature))
print(distance)
#对位置排序，返回索引
sortindex = np.argsort(distance)
sortlabel = label[sortindex]
#knn算法，取最近的k个邻居
k=3
print(col.Counter(sortlabel[0:k]).most_common(1)[0][0])