from pymysql import  Connection
from DataAnalysis.FileDefine import *

tr = TextReader("D:/gongcheng/pyStudy/DataAnalysis/2011年1月销售数据.txt")
jr = JsonReader("D:/gongcheng/pyStudy/DataAnalysis/2011年2月销售数据JSON.txt")

janData:list[Record]=tr.readData()
febData:list[Record]=jr.readData()

#数据合并
data:list[Record]=janData+febData

#数据库连接
conn = Connection(
    host='localhost',#主机名
    port=3306,
    user='root',
    password='makai,.042807',
    autocommit=True#数据发生更改时可自动提交
)

cur = conn.cursor()
conn.select_db("chaxun")
for re in data:
    sql = f"insert into pysql(order_date,order_id,money,province) " \
        f"values('{re.data}','{re.orderId}',{re.money},'{re.province}')"
    cur.execute(sql)

cur.execute("select * from pysql")
results :tuple = cur.fetchall()#将查询的结果存入一个元组
for r in results:
    print(r)

conn.close()