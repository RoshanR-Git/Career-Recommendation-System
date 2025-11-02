package model;

public class User
{
	private int id;
	private String name;
	private int age;
	private String interest;
	
	public User()
	{}
	
	public User(String name,int age,String interest)
	{
		this.name = name;
		this.age = age;
		this.interest = interest;
	}
	
	public int getId()
	{
		return id;
	}
	public void setId(int id)
	{
		this.id = id;
	}
	
	public String getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name = name;
	}
	public int getAge()
	{
		return age;
	}
	public void setAge(int age)
	{
		this.age = age;
	}
	public String getInterest()
	{
		return interest;
	}
	public void setInterest(String interest)
	{
		this.interest = interest;
	}
	
	
	@Override
	public String toString()
	{
		return "User [id = " + id + " ,name = " + name + " ,age = " + age +" ,interest = " + interest + "]";
	}
}
