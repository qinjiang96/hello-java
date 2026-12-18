import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.InputMissmatchException;
class scoreexception extends Exception{        //自定义异常类，Exception类为自带类
    public scoreexception(String message){
        super (message);                      //调用父类中的带参数构造方法，参数即为message
    }
}
public class scoredemo{
    //自定义异常块
public static void checkscore(double score)
throws scoreexception{                       //throws声明异常所包含的内容
    if(score<0){
        throw new scoreexception("成绩不能为负数");//throw 抛出特定的异常，new 新建异常对象，则可通过throw抛出
    }
    if(score>100){
        throw new scoreexception("成绩不能超过一百"); //message 即特定异常提示，传递给自定义异常类，再通过super传递给自带的父类，则可调用父类方法得值
    }
    System.out.println("成绩录入成功,分数"+score);
}
//主块
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        ArrayList <Double> scorelist = new ArrayList<>();   //此处的 Double 是double的包装类，不是数据类型
          System.out.println("请依次输入分数，（输入-1结束）");
        while (true){
            try {                                          //try 与相对应的 catch 要同一层级，try的嵌套要注意逻辑是否正确
            double num = sc.nextDouble();
            if (num == -1)break;
            try {
                checkscore(num);
                scorelist.add(num);
            }catch(scoreexception e){
                System.out.println("录入失败"+e.getMessage());//录入失败，执行catch语句，调用自定义异常类方法返回特定提示词
        }                                                      //getMessage 为自带的父类方法
        }catch(InputMismatchException e){
                System.out.println("输入异常，有非法字符");
                sc.next();
            }
        }
            System.out.println("输出全部成绩"+scorelist);
        }
}