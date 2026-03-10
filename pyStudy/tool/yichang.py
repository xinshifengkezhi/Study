# try:
#     print(1/0)
# except ZeroDivisionError as e:
#     print("错误")

def fun1():
    print("f1的开始")
    print(1/0)
    print("f1的结束")

def fun2():
    print("f2的开始")
    fun1()
    print("f2的结束")

def main():
    fun2()

try:
    main()
except:
    print("出现异常")