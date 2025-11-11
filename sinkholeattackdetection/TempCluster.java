/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sinkholeattackdetection;

import java.util.ArrayList;
import org.apache.commons.math3.ml.distance.EuclideanDistance;

/**
 *
 * @author admin
 */
public class TempCluster 
{
    ArrayList C=new ArrayList();    // cluster
    ArrayList Cr=new ArrayList();   // initial center
    ArrayList<Double> Cw=new ArrayList(); // range
   
    TempCluster()
    {
        
    }
    public void cluster(double node[][],ArrayList nodeList,double range)
    {
        try
        {
            int nodeCnt=node.length;          
           
            
            int n=0;
            
            for(int i=0;i<nodeCnt;i++)
            {
                double d1[]=node[i];
                if(n==0)
                {
                    n=n+1;                    
                    
                    C.add(nodeList.get(i));
                    Cr.add(nodeList.get(i));                    
                    Cw.add(0.0);
                }
                else
                {
                    String g=closestCluster(d1,Cr);
                    String gs[]=g.split("@");
                    int id=(int)Double.parseDouble(gs[0]);
                    double dis=Double.parseDouble(gs[1]);
                    
                    if(dis<range)
                    {
                        String a=C.get(id).toString();                        
                        a=a+"@"+nodeList.get(i);
                        C.set(id, a);
                        double w1=Double.parseDouble(Cw.get(id).toString());
                        if(w1<dis)
                        {
                            Cw.set(id, dis);
                        }
                    }
                    else
                    {
                        
                        C.add(nodeList.get(i));
                        n=n+1;                        
                        Cr.add(nodeList.get(i));
                        Cw.add(0.0);
                        
                    }
                }
            }      
           
           
          
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    public String closestCluster(double d1[],ArrayList at)
    {
        String res="";
        try
        {
            double dis[][]=new double[at.size()][2];
            for(int i=0;i<at.size();i++)
            {
                String g1[]=at.get(i).toString().split("#");
                double d2[]=new double[g1.length];
                
                for(int j=0;j<g1.length;j++)
                    d2[j]=Double.parseDouble(g1[j]);
                
                EuclideanDistance ed=new EuclideanDistance();
                double e1=ed.compute(d1,d2);
                dis[i][0]=i;
                dis[i][1]=e1;
            }
            
            for(int i1=0;i1<dis.length;i1++)
            {
                for(int j1=0;j1<dis.length;j1++)
                {
                    if(dis[i1][1]<dis[j1][1])
                    {
                        double t1=dis[i1][0];
                        dis[i1][0]=dis[j1][0];
                        dis[j1][0]=t1;
                        
                        double t2=dis[i1][1];
                        dis[i1][1]=dis[j1][1];
                        dis[j1][1]=t2;
                    }
                }
            }               
            res=dis[0][0]+"@"+dis[0][1];
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return res;
    }
}
