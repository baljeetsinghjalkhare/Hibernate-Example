package com.bs.mapping;

import java.util.List;
import java.util.Map;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.transform.Transformers;

import com.bs.Utility;

public class ProjectionExample {
public static void main(String ar[])
{
	Session ss=Utility.getSessionFactory().openSession();
	
	Criteria c=ss.createCriteria(Emp.class);
	c.createAlias("laptop","lapy");
    Projection pj1 = Projections.property("eno");
	Projection pj2=Projections.property("name");
	Projection pj3=Projections.property("lapy.brand");
	
	ProjectionList plist=Projections.projectionList();
	plist.add(pj1,"eno");
	plist.add(pj2,"name");
	plist.add(pj3,"brand");
	c.setProjection(plist);
	c.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);	
	
	List<Map> map=c.list();
	for(Map m:map)
	{
		System.out.println(m);
		
	}
	
	
}
}
