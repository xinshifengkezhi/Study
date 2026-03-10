import json

data = [{"name":"张大山","age":11},{"name":"王大锤","age":13},{"name":"赵大宝","age":15}]
data = json.dumps(data,ensure_ascii=False)# ensure_ascii：使用ASCII码转换
print(data)