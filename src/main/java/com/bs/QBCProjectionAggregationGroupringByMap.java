package com.bs;

import java.util.List;
import java.util.Map;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.transform.Transformers;

public class QBCProjectionAggregationGroupringByMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Session ss=Utility.getSessionFactory().openSession();

		Criteria c=ss.createCriteria(Employee.class);

		Projection p1=Projections.groupProperty("desg");
		Projection p2=Projections.count("sal");
		Projection p3=Projections.avg("sal");
		Projection p4=Projections.max("sal");
		Projection p5=Projections.min("sal");
		Projection p6=Projections.sum("sal");
		
		ProjectionList plist=Projections.projectionList();

		plist.add(p1,"desg");
		plist.add(p2,"count");
		plist.add(p3,"avg");
		plist.add(p4,"max");
		plist.add(p5,"min");
		plist.add(p6,"sum");
		

		c.setProjection(plist);

		c.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);

		List<Map> list=c.list();

		
		for(Map bean:list)
		{
			System.out.println(bean);
		}

		ss.close();

	
	}

}
