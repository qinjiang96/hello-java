import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
class Student{
    private int sid;
    private String name;
    private int age;
    private String sex;
    private String profession;
    public Student(){
    }
    public Student(int sid,String name,int age ,String sex,String profession){
        this.sid = sid;
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.profession = profession;
    }
    public int getSid() {
        return sid;
    }
    public void setSid(int sid) {
        this.sid = sid;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String isSex() {
        return sex;
    }
    public void setSex(String sex) {
        this.sex = sex;
    }
    public String getProfession() {
        return profession;
    }
    public void setProfession(String profession) {
        this.profession = profession;
    }
    public void showStudent(){
        System.err.println("学生学号:"+sid+" 姓名:"+name+" 年龄:"+age+" 性别:"+sex+" 专业:"+profession);
    }
}
interface Studentin{                                        
    Student findstudent(int sid);
    Student findstudent(String name);              
    boolean addstudent(Student stu);
    boolean updatestudent(Student s);                       
    boolean deletestudent(Student name);
    List<Student> getallstudent();//list 是接口，而<Student>叫泛型,表示集合里面只能存Student对象
                                  // 此处表示返回这个类型的集合
}
class Studentdoing implements Studentin{
    private List<Student> studentlist = new ArrayList<>();  //声明一个Student对象的集合，集合名为studentlist, ArrayList为其常用的实现类
    private void initStudent(){                             //初始化这个集合
        studentlist.add(new Student(1,"张三",18,"男","计算机专业与技术"));
        studentlist.add(new Student(2,"李四",29,"男","会计"));
        studentlist.add(new Student(3,"王五",20,"男","信息管理与信息系统"));
    }
    public Studentdoing(){
        initStudent();
    }
    public Student findstudent(int sid){
        for(Student d: studentlist){
            if(d.getSid() == sid){
                return d;
            }
        }
        return null;
    }
    public Student findstudent(String name){
        for(Student f : studentlist){
            if(f.getName() == name){
                return f;
            }
        }//若循环结束匹配不了if语句，则不会返回Student f,则还要补一个return null
        return null;
    }
    public boolean addstudent(Student stu){
        if(stu == null){                                     
            return false;
        }for(Student a :studentlist){                         
            if(a.getSid() == stu.getSid()){
                return false;
            }
        }
        studentlist.add(stu);
        return true;
    }
    public boolean updatestudent(Student s){
        if (s == null){
            return false;
        }for(Student b : studentlist){
            if(b.getSid()==s.getSid()){
                // 学号相等，新信息s,覆盖掉旧的b
                // 内部获得新信息，外部修改成员变量的信息
                b.setName(s.getName());
                b.setAge(s.getAge());
                b.setSex(s.isSex());
                b.setProfession(s.getProfession());
                return true;
            }
            }
            return false;

        }
    public boolean deletestudent(Student name){  //boolean类型的方法，内部所有分支都必须有return，即所有可能的路径都要有return
        if(name == null){
            return false;
        }for (Student c:studentlist){
            if(c.getSid()==name.getSid()){
                studentlist.remove(c);//删除集合
                return true;                
            }
        }
        return false;              
    }
    public List<Student> getallstudent(){
        return studentlist;
    }
}
    
    public class shiyanbaogao{
        public static void main(String args[]){
            java.util.Scanner sc =new Scanner(System.in);
            Studentin cx = new Studentdoing();
            Student s1=cx.findstudent(2);
            if(s1 != null ){
                s1.showStudent();
            }else{
                System.out.println("学号2查无此人");
            }
            Student s2 = cx.findstudent("王五");
            if(s2 != null){
                s2.showStudent();
            }else{
                System.out.println("姓名王五查无此人");
            }
            boolean zj = cx.addstudent(new Student(51,"凹凸曼",21,"女","英语"));
            if(zj){
                System.out.println("添加成功");
                List<Student> all = cx.getallstudent();
                for(Student stu : all){
                   stu.showStudent();
                }
            }
            boolean xg = cx.updatestudent(new Student(2,"李四",20,"男","会计"));//此处除了学号以外，其他的也要写，不然会覆盖默认值
            if(xg){
                System.out.println("修改成功");
            }
            boolean shanchu = cx.deletestudent(new Student(1,"张三",18,"男","计算机与技术"));
            if(shanchu){
                System.out.println("删除成功");
            }
            List<Student> xd = cx.getallstudent();
            for(Student zh :xd){
                zh.showStudent();
            }
            System.out.println("我的学号:202505230113 姓名：黄田亮 班级：信管一班");
        }
    }



