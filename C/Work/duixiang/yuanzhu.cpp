#include <iostream>
#include <math.h>
using namespace std;
double PI=3.14;

class yuanzhu{
    private:
    double radus,high;
    double volume;
    public:
    yuanzhu(double radus,double high){
        this->radus=radus;
        this->high=high;
    }

    void count (){
        volume=pow(radus,2)*PI*high;
    }
    void get(){
        cout<<"该圆柱的体积："<<volume;
    }
};
void main(){
    double r,h;
    while (1)
    {
        cout<<"输入圆柱体的底面半径：";
        cin>>r;
        cout<<"输入圆柱体的高：";
        cin>>h;
        yuanzhu y(r,h);
        y.count();
        y.get();
    }
    
}