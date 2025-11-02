package model;

public class Career
{
	private int id;
	private String name;
	private String description;
	private String interestKeyword;
	
	public Career()
	{}
	
	public Career(String name,String description,String interestKeyword)
	{
		this.name = name;
		this.description = description;
		this.interestKeyword = interestKeyword;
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
	
	public String getDescription() 
	{
		return description;
	}
	public void setDescription(String description)
	{
		this.description = description;
	}
	
	public String getInterestKeyword()
	{
		return interestKeyword;
	}
	public void setInterestKeyword(String interestKeyword)
	{
		this.interestKeyword = interestKeyword;
	}
	
	@Override
	public String toString()
	{
		return "Career [id = " + id + " ,name = " + name + " ,description = " + description + " ,interestKeyword = " + interestKeyword + "]"; 
	}
}

