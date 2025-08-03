package com.bs;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.transform.Transformers;

public class QBCProjectionBeanfive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Session ss=Utility.getSessionFactory().openSession();

Criteria c=ss.createCriteria(Employee.class);

Projection p1=Projections.property("name");
Projection p2=Projections.property("sal");
Projection p3=Projections.property("desg");

ProjectionList plist=Projections.projectionList();

plist.add(p1,"name");
plist.add(p2,"sal");
plist.add(p3,"desg");

c.setProjection(plist);

c.setResultTransformer(Transformers.aliasToBean(EmpInfo.class));

List<EmpInfo> list=c.list();

for(EmpInfo bean:list)
{
	System.out.println(bean);
}

ss.close();

}

}
