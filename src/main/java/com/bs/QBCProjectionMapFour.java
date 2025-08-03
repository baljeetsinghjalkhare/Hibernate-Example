package com.bs;

import java.util.List;
import java.util.Map;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.transform.Transformers;

public class QBCProjectionMapFour {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Session ss=Utility.getSessionFactory().openSession();

Criteria c=ss.createCriteria(Employee.class);

Projection p1=Projections.property("name");

Projection p2=Projections.property("sal");

ProjectionList plist=Projections.projectionList();

plist.add(p1,"Empname");// ALIAS(key)
plist.add(p2,"Empsalary");// ALIAS (value)

c.setProjection(plist);
c.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);

List<Map> list=c.list();

for(Map map:list)
{
	System.out.println(map);
}


ss.close();
	}

}
