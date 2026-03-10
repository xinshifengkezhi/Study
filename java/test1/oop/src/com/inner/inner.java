package com.inner;

public class inner {
    private int id=1001;
    public void show(){
        System.out.println("外部属性");
        System.out.println(id);
    }

    public class neiInner{
        int id=1200;
        public void show() {
            System.out.println("内部属性");
            System.out.println(id);
            System.out.println(inner.this.id);
            inner.this.show();
        }

    }
}
