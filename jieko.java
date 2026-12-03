interface USB{
    void start();                                          //接口抽象方法，可省略public static
    void stop();
}
class Mouse implements USB{
    public void start(){                                   //实现类重写接口方法，public不能省略
        System.out.println("鼠标插入，开始工作");
    }
    public void stop(){
        System.out.println("鼠标拔出，停止工作");
    }
}
class Keyboard implements USB{
    public void start(){
        System.out.println("键盘插入，开始工作");
    }
    public void stop(){
        System.out.println("键盘拔出，停止工作");
    }
}
class Computer{
    public void useUSB(USB usb){
    usb.start();
    usb.stop();
    }
}
public class jieko{
    public static void main(String args[]){
        Computer pc=new Computer();
        USB a = new Mouse();
        pc.useUSB(a);                                       //参数回调
        USB b = new Keyboard();
        pc.useUSB(b);

    }
}