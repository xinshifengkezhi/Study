from pyspark import SparkConf,SparkContext
import os
os.environ['PYSPARK_PYTHON']="F:/Python/Python3810/python.exe"#给pyspark配置python解释器

conf = SparkConf().setMaster("local[*]").setAppName("testspark")

sc = SparkContext(conf = conf)

print(sc.version)

rdd1=sc.parallelize([1,2,3,4,5])

def func(data):
    return data*10

rdd2=rdd1.map(func)

print(rdd1.collect())
print(rdd2.collect())

sc.stop()