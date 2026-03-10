from pymysql import  Connection

#数据库连接
conn = Connection(
    host='localhost',#主机名
    port=3306,
    user='root',
    password='makai,.042807',
    autocommit=True#数据发生更改时可自动提交
)
print(conn.get_server_info())

#数据库操作
cur = conn.cursor()
conn.select_db("chaxun")
cur.execute("insert into basic values(17,'17','陈天乐','男',82,'886456789012345678','西安','2002-11-08')")
cur.execute("select * from basic")
results :tuple = cur.fetchall()#将查询的结果存入一个元组
for r in results:
    print(r)

conn.close()