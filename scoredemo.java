import java.util.Scanner;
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
        throw new scoreexception("成绩不能超过一百"); 
    }
    System.out.println("成绩录入成功,分数"+score);
}
//主块
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入分数1");
        double s1 = sc.nextInt();
        try{
            checkscore(s1);
        }catch(scoreexception e){
            System.out.println("录入失败"+e.getMessage());//录入失败，执行catch语句，调用自定义异常类方法返回特定提示词
        }
        System.out.println("请输入分数2");
        double s2 = sc.nextInt();
        try{
            checkscore(s2);
        }catch(scoreexception e){
            System.out.println("录入失败"+e.getMessage());
        }
        System.out.println("请输入分数3");
        double s3 = sc.nextInt();
        try{
            checkscore(s3);
        }catch(scoreexception e){
            System.out.println("录入失败"+e.getMessage());
        }
    }
}