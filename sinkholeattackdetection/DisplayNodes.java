/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package sinkholeattackdetection;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import static sinkholeattackdetection.Details.NodeNamesOnly;
import static sinkholeattackdetection.Details.NodeNamesWithPosition;
import static sinkholeattackdetection.Details.clsHead;
/**
 *
 * @author admin
 */
public class DisplayNodes extends JPanel 
{
    int no_nodes;
    int x,y;
    ArrayList Node_Names=null;
    JSplitPane splitpane=null;
    int xcord[];
    int ycord[];
    int distance[][];
    int distance_duplicate[][];
    static ArrayList route=null;
    static boolean status=false;
    static boolean clsStatus=false;
    static boolean sleep=false;
    static ArrayList center1=null;
    static ArrayList range=null;
    static ArrayList clusterHead=null;
    Details dts=new Details();
	
    DisplayNodes(int no_nodes,ArrayList names,int distance[][],int distance_duplicate[][],JSplitPane splitpane)
    {
	super();
	this.no_nodes=no_nodes;
	this.x=x;
	this.y=y;
	this.Node_Names=names;		
	this.splitpane=splitpane;
	
	xcord=new int[no_nodes];
	ycord=new int[no_nodes];
	this.distance=distance;
	this.distance_duplicate=distance_duplicate;
    }

    public void paint(Graphics g)
    {
        
       /* JPanel rc=(JPanel)splitpane.getRightComponent();
        rc.setBackground(Color.white);
	int y=new Double(rc.getHeight()).intValue();
	int x=new Double(rc.getWidth()).intValue();
	//System.out.println("X-->"+x+"     Y-->"+y);
	
	int centerx=x/2;
	int centery=y/2;
	int radius;
	if(centerx<centery)
            radius=centerx-50;
	else
            radius=centery-50;
	
        double theeta=360/no_nodes;

	for(int i=0;i<no_nodes;i++)
	{
            xcord[i]=centerx+(new Double(radius*(Math.cos(Math.toRadians(i*theeta))))).intValue();
            ycord[i]=centery+(new Double( radius*(Math.sin(Math.toRadians(i*theeta))))).intValue();
	}
        */
        
        //ImageIcon ic=new ImageIcon("s1.JPG");
        //ImageIcon ic=new ImageIcon("iot-green.png");
        //ImageIcon ic=new ImageIcon("iot-image.png");
        ImageIcon ic=new ImageIcon("image.png");
        Image img=ic.getImage();
        g.setColor(Color.black);
        if(sleep==false)
        {
            for(int i=0;i<no_nodes;i++)
            {                     
                g.drawImage(img, (int)dts.nodePos[i][0], (int)dts.nodePos[i][1],18,18, null);            
                g.drawString((String)Node_Names.get(i), (int)dts.nodePos[i][0], (int)dts.nodePos[i][1]);
            }        
        }
        else
        {
            ic=new ImageIcon("iot-blue.jpg");
            img=ic.getImage();
            g.setColor(Color.black);
            for(int i=0;i<no_nodes;i++)
            {                     
                g.drawImage(img, (int)dts.nodePos[i][0], (int)dts.nodePos[i][1],10,10, null);            
                g.drawString((String)Node_Names.get(i), (int)dts.nodePos[i][0], (int)dts.nodePos[i][1]);
            }
        }
        
        if(Details.wakeup!=null)
        {
            ic=new ImageIcon("iot-green.png");
            img=ic.getImage();
            g.setColor(Color.black);
            for(int i=0;i<Details.wakeup.size();i++)
            {
                String s=Details.wakeup.get(i).toString().trim();                
                String index=""+Node_Names.indexOf(s.trim());                
                int ind1=(int)Double.parseDouble(index.trim());                
                g.drawImage(img, (int)dts.nodePos[ind1][0], (int)dts.nodePos[ind1][1],10,10, null);            
                g.drawString((String)Node_Names.get(ind1), (int)dts.nodePos[ind1][0], (int)dts.nodePos[ind1][1]);
            }
        }
        
        /*if(Details.sleep!=null)
        {
            ic=new ImageIcon("iot-blue.png");
            img=ic.getImage();
            g.setColor(Color.black);
            for(int i=0;i<Details.sleep.size();i++)
            {
                String s=Details.sleep.get(i).toString().trim();                
                String index=""+Node_Names.indexOf(s.trim());                
                int ind1=(int)Double.parseDouble(index.trim());                
                g.drawImage(img, (int)dts.nodePos[ind1][0], (int)dts.nodePos[ind1][1],10,10, null);            
                g.drawString((String)Node_Names.get(ind1), (int)dts.nodePos[ind1][0], (int)dts.nodePos[ind1][1]);
            }
        }*/
        
        Graphics2D gd=(Graphics2D)g;
        if(center1!=null && clsStatus==true)
        {
            for(int i=0;i<center1.size();i++)
            {
                String g1[]=center1.get(i).toString().split("#");
                int x1=Integer.parseInt(g1[0]);
                int y1=Integer.parseInt(g1[1]);
                double d1=Double.parseDouble(range.get(i).toString());
                //double d1=20;
                double ws=d1+d1;
                double hs=d1+d1;
                gd.setColor(Color.BLACK);
                gd.draw(new Ellipse2D.Double(x1 - ws/2, y1 - hs/2, ws, hs));                
                gd.setColor(Color.red);
                gd.drawString("C-"+(i+1), x1+10, y1+10);
                //gd.draw(new Ellipse2D.Double(x1 - x1/2, y1 - y1/2, x1, y1));
                int index=NodeNamesWithPosition.indexOf(x1+"#"+y1);
                String nodename=NodeNamesOnly.get(index).toString().trim();
                if(!(clsHead.contains(nodename.trim())))
                {
                    clsHead.add(nodename); 
                }
            }
        }
        if(clusterHead!=null)
        {
            for(int i=0;i<clusterHead.size();i++)
            {
                /*String nodename=clusterHead.get(i).toString().trim();
                String index=""+Node_Names.indexOf(nodename.trim());                
                int ind1=(int)Double.parseDouble(index.trim());*/
                
                int ind1=(int)Double.parseDouble(clusterHead.get(i).toString());
                double x1=dts.nodePos[ind1-1][0];
                double y1=dts.nodePos[ind1-1][1];
                double d1=20;
                double ws=d1+d1;
                double hs=d1+d1;
                if(!(clusterHead.get(i).toString().trim().equals(Details.bsname)))
                {
                    gd.setColor(Color.RED);
                    gd.draw(new Ellipse2D.Double(x1 - ws/2, y1 - hs/2, ws, hs));
                }
                //gd.setColor(Color.red);
            }
        }
        
        try
        {
            String nodename=Details.bsname.trim();
            String index=""+Node_Names.indexOf(nodename.trim());

            int ind1=(int)Double.parseDouble(index.trim());
            double x1=dts.nodePos[ind1][0];
            double y1=dts.nodePos[ind1][1];
            double d1=20;
            double ws=d1+d1;
            double hs=d1+d1;
            gd.setColor(Color.green);                                
            gd.draw(new Ellipse2D.Double(x1 - ws/2, y1 - hs/2, ws, hs));
            gd.setColor(Color.magenta);
            gd.fill(new Ellipse2D.Double(x1 - ws/2, y1 - hs/2, ws, hs));
            gd.setColor(Color.RED);
            gd.drawString("BS", (int)(x1+25), (int)(y1+6));
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        
        if(Details.GN!=null)
        {
            for(int i=0;i<Details.GN.size();i++)
            {
                String nodename=Details.GN.get(i).toString().trim();                
                String index=""+Node_Names.indexOf(nodename.trim());
                
                int ind1=(int)Double.parseDouble(index.trim());
                double x1=dts.nodePos[ind1][0];
                double y1=dts.nodePos[ind1][1];
                double d1=20;
                double ws=d1+d1;
                double hs=d1+d1;                                               
                //gd.draw(new Ellipse2D.Double(x1 - ws/4, y1 - hs/4, ws/2, hs/2)); 
                if(!(nodename.trim().equals(Details.bsname)))
                {
                    gd.setColor(Color.DARK_GRAY); 
                    gd.draw(new Rectangle2D.Double(x1 - ws/4, y1 - hs/4, ws/2, hs/2));
                }
            }
        }
        if((!(Details.SourceN.trim().equals(""))))
        {
            String nodename=Details.SourceN.trim();
            String index=""+Node_Names.indexOf(nodename.trim());

            int ind1=(int)Double.parseDouble(index.trim());
            double x1=dts.nodePos[ind1][0];
            double y1=dts.nodePos[ind1][1];
            double d1=20;
            double ws=d1+d1;
            double hs=d1+d1;
            gd.setColor(Color.ORANGE);             
            gd.draw(new Rectangle2D.Double(x1 - ws/4, y1 - hs/4, ws/2, hs/2));
            gd.setColor(new Color(51,0,0));
            gd.drawString("S", (int)x1-10, (int)y1-10);                        
        }
        
        if(Details.allRoutes!=null)
        {
            int ARR_SIZE = 4;
            
            for(int i=0;i<Details.allRoutes.size();i++)
            {
                /*Random rand = new Random(); 
                int redValue = rand.nextInt(255);
                int greenValue = rand.nextInt(255);
                int blueValue = rand.nextInt(250);*/
                
                gd.setColor(new Color(0,102,0));
                //g.setColor(new Color(redValue,greenValue,blueValue));
                
                String route=Details.allRoutes.get(i).toString().trim();
                String nd[]=route.trim().split("-");
                for(int j=0;j<nd.length-1;j++)
                {
                    String nodename=nd[j].trim();                    
                    String index=""+Node_Names.indexOf(nodename.trim());
                    
                    int ind1=(int)Double.parseDouble(index.trim());
                    int x1=(int)dts.nodePos[ind1][0];
                    int y1=(int)dts.nodePos[ind1][1];
                    
                    String nodename1=nd[j+1].trim();
                    String index1=""+Node_Names.indexOf(nodename1.trim());
                    
                    int ind2=(int)Double.parseDouble(index1.trim());
                    int x2=(int)dts.nodePos[ind2][0];
                    int y2=(int)dts.nodePos[ind2][1];
                                        
                    //gd.drawLine(x1,y1,x2,y2);
                    
                    int d=6,h=6;    // d - with of the arrow & h - height of the arrow
                    
                    int dx = x2 - x1, dy = y2 - y1;
                    double D = Math.sqrt(dx*dx + dy*dy);
                    double xm = D - d, xn = xm, ym = h, yn = -h, x;
                    double sin = dy / D, cos = dx / D;

                    x = xm*cos - ym*sin + x1;
                    ym = xm*sin + ym*cos + y1;
                    xm = x;

                    x = xn*cos - yn*sin + x1;
                    yn = xn*sin + yn*cos + y1;
                    xn = x;

                    int[] xpoints = {x2, (int) xm, (int) xn};
                    int[] ypoints = {y2, (int) ym, (int) yn};
                    
                    gd.drawLine(x1,y1,x2,y2);
                    gd.fillPolygon(xpoints, ypoints, 3);
                }
            }
        }
        
	/*if(distance!=null)
	{
            for(int i=0;i<no_nodes;i++)
                for(int j=0;j<no_nodes;j++)
		{
                    if(distance_duplicate==null)
                    {
                        if(distance[i][j]!=-1)
			{
                            int x1=centerx+(new Double(radius*(Math.cos(Math.toRadians(i*theeta))))).intValue();
                            int y1=centery+(new Double( radius*(Math.sin(Math.toRadians(i*theeta))))).intValue();
						
                            int x2=centerx+(new Double(radius*(Math.cos(Math.toRadians(j*theeta))))).intValue();
                            int y2=centery+(new Double( radius*(Math.sin(Math.toRadians(j*theeta))))).intValue();
                            g.drawLine(x1,y1,x2,y2);
                            //g.drawString("0",((x1+x2)/2)+20,(y1+y2)/2);
                            //System.out.println("Line Co-ordinates-->(x1,y1)  (x2,y2)   "+"x1-->"+x1+"  y1-->"+y1+"  x2-->"+x2+ "  y2-->"+y2);
                            g.drawString(String.valueOf(distance[i][j]),((x1+x2)/2)+20,(y1+y2)/2);
                        }
                    }
                    else
                    {
                        //System.out.println("if(distance_duplicate!=null)");
                        if(distance[i][j]!=-1 && distance_duplicate[i][j]!=-1)
			{
                            int x1=centerx+(new Double(radius*(Math.cos(Math.toRadians(i*theeta))))).intValue();
                            int y1=centery+(new Double( radius*(Math.sin(Math.toRadians(i*theeta))))).intValue();
					
                            int x2=centerx+(new Double(radius*(Math.cos(Math.toRadians(j*theeta))))).intValue();
                            int y2=centery+(new Double( radius*(Math.sin(Math.toRadians(j*theeta))))).intValue();
                            g.drawLine(x1,y1,x2,y2);
			
                            //g.drawString("0",((x1+x2)/2)+20,(y1+y2)/2);
                            g.drawString(String.valueOf(distance[i][j]),((x1+x2)/2)+20,(y1+y2)/2);
			}
			else if(distance[i][j]!=-1 && distance_duplicate[i][j]==-1)
			{
                            Color c=g.getColor();
                            g.setColor(Color.red);
                            int x1=centerx+(new Double(radius*(Math.cos(Math.toRadians(i*theeta))))).intValue();
                            int y1=centery+(new Double( radius*(Math.sin(Math.toRadians(i*theeta))))).intValue();
					
                            int x2=centerx+(new Double(radius*(Math.cos(Math.toRadians(j*theeta))))).intValue();
                            int y2=centery+(new Double( radius*(Math.sin(Math.toRadians(j*theeta))))).intValue();
                            g.drawLine(x1,y1,x2,y2);
			
                            //g.drawString("0",((x1+x2)/2)+20,(y1+y2)/2);
                            g.drawString(String.valueOf(distance[i][j]),((x1+x2)/2)+20,(y1+y2)/2);
                            g.setColor(c);
			}
                    }
                }
            }
        
            
	
            if(route!=null && status==true)
            {
		for(int i=0;i<route.size()-1;i++)
		{
                    Color c=g.getColor();
                    g.setColor(Color.green);

                    int x1=centerx+(new Double(radius*(Math.cos(Math.toRadians(Node_Names.indexOf((String)route.get(i))*theeta))))).intValue();
                    int y1=centery+(new Double( radius*(Math.sin(Math.toRadians(Node_Names.indexOf((String)route.get(i))*theeta))))).intValue();
						
                    int x2=centerx+(new Double(radius*(Math.cos(Math.toRadians(Node_Names.indexOf((String)route.get(i+1))*theeta))))).intValue();
                    int y2=centery+(new Double( radius*(Math.sin(Math.toRadians(Node_Names.indexOf((String)route.get(i+1))*theeta))))).intValue();

                    g.drawLine(x1,y1,x2,y2);
                    //g.drawString("0",((x1+x2)/2)+20,(y1+y2)/2);
                    //g.drawString(String.valueOf(distance[Node_Names.indexOf((String)route.get(i))][Node_Names.indexOf((String)route.get(i+1))]),((x1+x2)/2)+20,(y1+y2)/2);
                    g.setColor(c);
		}
            }
            
            ImageIcon ic=new ImageIcon("image/img1.jpg");
            Image img=ic.getImage();
            g.setColor(Color.black);
            for(int i=0;i<no_nodes;i++)
            {
		//g.fillOval(xcord[i]-10,ycord[i]-10 ,20,20);
                       
                g.drawImage(img, xcord[i]-10, ycord[i]-10, null);
		g.drawString((String)Node_Names.get(i),xcord[i]+30,ycord[i]);
            }
            */
	}   
}
