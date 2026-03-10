import numpy as np
import collections as col

def knn(k,predictPoint,feature,label):
    # 计算距离
    distance = list(map(lambda x: abs(predictPoint - x), feature))

    # 对位置排序，返回索引
    sortindex = np.argsort(distance)
    sortlabel = label[sortindex]
    # knn算法，取最近的k个邻居
    return (col.Counter(sortlabel[0:k]).most_common(1)[0][0])

def knn2(k,predictPoint,ballcolor,feature,label):

    distance = list(map(lambda item: ((item[0]-predictPoint)**2+(item[1]-ballcolor)**2)**0.5,feature))

    # 对位置排序，返回索引
    sortindex = np.argsort(distance)
    sortlabel = label[sortindex]
    # knn算法，取最近的k个邻居
    return (col.Counter(sortlabel[0:k]).most_common(1)[0][0])

if __name__ == '__main__':
    data = np.loadtxt("data1_train.csv",delimiter=",")

    # 输入值
    feature = (data[:, 0:2])
    # 结果
    label = (data[:, -1])
    # 预测点
    testdata = np.loadtxt("data1_test.csv",delimiter=",")


    for k in range(1,100):
        count = 0
        for item in testdata:
            predict = knn2(k,item[0],item[1],feature,label)
            real = item[-1]
            if predict == real:
                count+=1

        print("k={},准确率：{}%".format(k,count*100.0/len(testdata)))
