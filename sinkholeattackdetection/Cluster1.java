/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sinkholeattackdetection;

import java.util.ArrayList;
import java.util.Random;
import org.apache.commons.math3.ml.distance.EuclideanDistance;
/**
 *
 * @author admin
 */
public class Cluster1
{
    
    Details dt=new Details();
                
    ArrayList clusters=new ArrayList();
    ArrayList center1=new ArrayList();
    ArrayList<Double> ranges=new ArrayList();
    
    double para_M;
    
    Cluster1()
    {
        
    }
    
    public void cluster()
    {
        try
        {          
            // para_M=20;//3*Math.sqrt(dt.nodePos.length); 
            para_M=4*Math.sqrt(dt.nodePos.length); //org
           // para_M=3.5*Math.sqrt(dt.nodePos.length); 
            
           //para_M=25;
            System.out.println("para_M "+para_M);
            String gs="";
            for(int i=0;i<dt.nodeList.size();i++)
                gs=gs+dt.nodeList.get(i).toString()+"@";
            
            gs=gs.substring(0, gs.lastIndexOf("@"));
            clusters.add(new String(gs));
            center1.add("0");
            ranges.add(0.0);
            
            int Status=0;
            
            while(Status==0)
            {
            
                int clsSize=clusters.size();
                NodeDivision();
                NodeFusion();
                int lar=largestCluster();
                System.out.println("Lar === "+lar +" : "+para_M);
                System.out.println("cl === "+clsSize+" : "+clusters.size());
                if(lar<=para_M || clsSize==clusters.size())
                    Status=1;
               
            }
            
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    public int largestCluster()
    {
        int count=0;
        try
        {
            for(int i=0;i<clusters.size();i++)
            {
                String g1[]=clusters.get(i).toString().split("@");
                count=Math.max(count, g1.length);
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return count;
    }
    public void NodeDivision()
    {
        try
        {
            System.out.println("NodeDivision-------------------");
            int count=0;
            String UP="";
            for(int i=0;i<clusters.size();i++)
            {
                String g1[]=clusters.get(i).toString().split("@");
                if(count<g1.length)
                {
                    count=g1.length;
                    UP=clusters.get(i).toString();
                }
            }
            System.out.println("count == "+count+ " : "+para_M);
            while(count>para_M)
            {
               System.out.println("count == "+count+ " : "+para_M);
               
               double R=clsRanges();
               if(R==0) // non-divisionable                   
                   continue;
               
               String a1[]=UP.split("@");
               String a2[]=a1[0].split("#");
               double Udata[][]=new double[a1.length][a2.length];
               ArrayList UList=new ArrayList();
               for(int i=0;i<a1.length;i++)
               {
                   String a3[]=a1[i].split("#");
                   UList.add(a1[i]);
                   for(int j=0;j<a3.length;j++)
                   {
                       Udata[i][j]=Double.parseDouble(a3[j]);
                   }
               }
               
               TempCluster tmpCls=new TempCluster();
               tmpCls.cluster(Udata, UList, R);
               ArrayList C1=tmpCls.C;
               ArrayList Cr1=tmpCls.Cr;
               ArrayList<Double> Cw1=tmpCls.Cw;
               
               while(C1.size()<=1)
               {
                   R=R-(R*0.1);
                   TempCluster tmpCls1=new TempCluster();
                   tmpCls1.cluster(Udata, UList, R);
                   C1=tmpCls1.C;
                   Cr1=tmpCls1.Cr;
                   Cw1=tmpCls1.Cw;
                           
               }               
               
               int ind1=clusters.indexOf(UP);
               clusters.remove(ind1);
               center1.remove(ind1);
               ranges.remove(ind1);
               
               for(int i=0;i<C1.size();i++)
               {
                   clusters.add(C1.get(i));
                   center1.add(Cr1.get(i));
                   ranges.add(Cw1.get(i));
               }
               
               System.out.println("cls size "+clusters.size());
               for(int i=0;i<clusters.size();i++)
               {
                   String f[]=clusters.get(i).toString().split("@");
                   System.out.print(f.length+" ");
               }
               System.out.println();
               count=0;
               for(int i=0;i<clusters.size();i++)
               {
                    String g1[]=clusters.get(i).toString().split("@");
                    if(count<g1.length)
                    {
                        count=g1.length;
                        UP=clusters.get(i).toString();
                    }
                }
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    public void NodeFusion()
    {
        try
        {
            System.out.println("Node Fusion ----------------------------");
            ArrayList merginglist=new ArrayList();
            for(int i=0;i<clusters.size();i++)
            {
                String U1=clusters.get(i).toString();
                String cen1=center1.get(i).toString();
                double wi=ranges.get(i);
                ArrayList sub1=new ArrayList();
                double min=Double.MAX_VALUE;
                int merge=-1;
                for(int j=i+1;j<clusters.size();j++)
                {
                    String U2=clusters.get(j).toString();
                    String cen2=center1.get(j).toString();    
                    double wj=ranges.get(j);
                    String h1[]=cen1.split("#");
                    double d1[]=new double[h1.length];
                    
                    String h2[]=cen2.split("#");
                    double d2[]=new double[h2.length];
                    
                    for(int j1=0;j1<h1.length;j1++)
                    {
                        d1[j1]=Double.parseDouble(h1[j1]);
                    }
                    
                    for(int j1=0;j1<h2.length;j1++)
                    {
                        d2[j1]=Double.parseDouble(h2[j1]);
                    }
                    EuclideanDistance ed=new EuclideanDistance();
                    double e1=ed.compute(d1,d2);                                        
                    if((e1+wi)<=wj) 
                    { 
                        sub1.add(j);
                        if(min>e1)
                        {
                     
                            min=e1;
                            merge=j;
                        }
                    }
                    
                }
                
                if(merge!=-1)
                {
                    System.out.println("Merge C"+i+" to C"+merge);
                    merginglist.add(i+"@"+merge);
                }
            }
            
            for(int i=0;i<merginglist.size();i++)
            {
                String h1[]=merginglist.get(i).toString().split("@");
                String ci=clusters.get(Integer.parseInt(h1[0])).toString();
                String cj=clusters.get(Integer.parseInt(h1[1])).toString();
                
                String cen=center1.get(Integer.parseInt(h1[0])).toString();
                double wd=ranges.get(Integer.parseInt(h1[0]));
                
                int ind1=clusters.indexOf(cj);
                clusters.set(ind1, ci+"@"+cj);
               // clusters.add(ci+"#"+cj);              
                
            }
             for(int i=0;i<merginglist.size();i++)
            {
                String h1[]=merginglist.get(i).toString().split("@");
                String ci=clusters.get(Integer.parseInt(h1[0])).toString();
                 int ind1=clusters.indexOf(ci);
                clusters.remove(ind1);
                center1.remove(ind1);
                ranges.remove(ind1);
            }
            
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    
    public double clsRanges()
    {
        double w=0;
        try
        {
            Random rn=new Random();
            int r=rn.nextInt(20);
            while(r<=3)
                r=rn.nextInt(20);
            
            ArrayList<Integer> Ht=new ArrayList();
            for(int i=0;i<r;i++)
            {
                int h=rn.nextInt(dt.nodeList.size());
                if(!Ht.contains(h))
                    Ht.add(h);
                else
                    i--;
            }
            
            System.out.println(Ht);
            
            
            for(int i=0;i<r;i++)
            {
                ArrayList lt1=Nearest(dt.nodeList.get(Ht.get(i)).toString());
                String g1[]=dt.nodeList.get(Ht.get(i)).toString().split("#");
                double d1[]=new double[g1.length];
                for(int j=0;j<g1.length;j++)
                {
                    d1[j]=Double.parseDouble(g1[j]);
                }
            
                double sm=0;
                for(int j=0;j<lt1.size();j++)
                {
                    String g2[]=lt1.get(j).toString().split("#");
                    double d2[]=new double[g2.length];
                    for(int j1=0;j1<g2.length;j1++)
                    {
                        d2[j1]=Double.parseDouble(g2[j1]);
                    }
                    EuclideanDistance ed=new EuclideanDistance();
                    double e1=ed.compute(d1,d2);
                    sm=sm+e1;
                }
                sm=sm/(double)lt1.size();
                w=w+sm;
            }
            w=w/(double)r;
            
            System.out.println("w------------ "+w);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return w;
    }
    
    public ArrayList Nearest(String g)
    {
        ArrayList nk=new ArrayList();
        try
        {
            int k=(int)(0.5*dt.nodeList.size());
            String g1[]=g.split("#");
            double d1[]=new double[g1.length];
            for(int i=0;i<g1.length;i++)
            {
                d1[i]=Double.parseDouble(g1[i]);
            }
            
            double dis[][]=new double[dt.nodeList.size()][2];
            for(int i=0;i<dt.nodePos.length;i++)
            {
                double d2[]=dt.nodePos[i];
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
            //System.out.println("-- "+dis[0][1]+" : "+dis[1][1]);
            for(int i1=1;i1<k+1;i1++)
            {
                int h=(int)dis[i1][0];
                nk.add(dt.nodeList.get(h));
            }
            
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return nk;
    }
    
}
