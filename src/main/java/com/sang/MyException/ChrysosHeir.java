package com.sang.MyException;

public class ChrysosHeir {
    private String name;
    private int age;
    private String paths;

    public ChrysosHeir() {
    }

    public ChrysosHeir(String name, int age, String paths) {
        this.name = name;
        this.age = age;
        this.paths = paths;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        if(name.length()>10 || name.length()<2){
            throw new NameFormatException();
        }

        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        if(age<18 || age>1500){
            throw  new AgeFormatException();
        }

        this.age = age;
    }

    /**
     * 获取
     * @return paths
     */
    public String getPaths() {
        return paths;
    }

    /**
     * 设置
     * @param paths
     */
    public void setPaths(String paths) {
        this.paths = paths;
    }

    public String toString() {
        return "ChrysosHeir{name = " + name + ", age = " + age + ", paths = " + paths + "}";
    }
}
