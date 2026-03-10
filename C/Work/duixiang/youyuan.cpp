/*
    友元类:可以让其他类访问自己类中的私有成员
*/
#include <iostream>
#include <ssp/string.h>
using namespace std;
class Cltem{

    private:
    char name[128];
    void outPutName(){
            cout<<name;
    }
    public:
    friend class CList;//将CList定义为自己的友元类
    void SetltemName(char *pchData){
        if(pchData!=NULL){
            strcpy(name,pchData);
        }
    }
    Cltem(){
        memset(name,0,128);
    }
};

class CList{
    private:
    Cltem ltem;
    public:
    void outPutltem();
};

void CList::outPutltem(){
    ltem.SetltemName("dongfang");
    ltem.outPutName();
}