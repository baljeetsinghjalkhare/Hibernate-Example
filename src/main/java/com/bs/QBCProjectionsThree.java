package com.bs;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;

public class QBCProjectionsThree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Session ss=Utility.getSessionFactory().openSession();
Criteria c=ss.createCriteria(Employee.class);
Projection p1=Projections.property("eno");
Projection p2=Projections.property("name");

c.setProjection(p2);
c.setProjection(p1);

ProjectionList plist=Projections.projectionList();
plist.add(p1);
plist.add(p2);

c.setProjection(plist);
List<Object[]> emp=c.list();
for(Object obj[]:emp)
{
	for(Object o:obj)
	{
	System.out.println(o);
	}
}
ss.close();
	}

}
