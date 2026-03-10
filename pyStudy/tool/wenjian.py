# f=open("D:/gongcheng/pyStudy/inten.txt","a",encoding="UTF-8")
#
# f.write("\n日常日常")
#
# f.close()

f1=open("D:/gongcheng/pyStudy/inten.txt","r",encoding="UTF-8")

f2=open("D:/gongcheng/pyStudy/intenBack.txt","w",encoding="UTF-8")

for line in f1:
    f2.write(line)

