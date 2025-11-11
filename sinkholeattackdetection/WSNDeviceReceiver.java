/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sinkholeattackdetection;

import java.awt.Color;
import java.awt.Component;
import java.math.BigInteger;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

/**
 *
 * @author Elcot
 */
public class WSNDeviceReceiver extends Thread{
    
    WSNDeviceFrame nf;
    int nid,port;
    DecimalFormat df=new DecimalFormat("#.##");
    public static BigInteger prime;
    public static int mustforreconstruct=3;
    public static ArrayList allShares=new ArrayList();
    Details dt=new Details();
    public static ArrayList AttackerDetails=new ArrayList();
    String nodeStatus="Normal";
    
    WSNDeviceReceiver(WSNDeviceFrame f, int id)
    {
        nf=f;
        nid=id;
        port=nid+6000;
    }
    
    public void run()
    {
        try
        {
            DatagramSocket ds=new DatagramSocket(port);
            while(true)
            {                
                byte data[]=new byte[200000];
                DatagramPacket dp=new DatagramPacket(data,0,data.length);
                ds.receive(dp);
                String str=new String(dp.getData()).trim(); 
                System.out.println("Received: "+str);
                String req[]=str.split("#");
                if(req[0].equals("Compromise"))       
                { 
                    nf.jPanel1.setBackground(Color.red);
                    nf.jTextField4.setText(req[2].trim());
                    nodeStatus="Malicious";
                    nf.jTabbedPane1.setEnabledAt(1, false);
                    
                    String msg="AllNodeDetails#"+nid;                        
                    int pt=Integer.parseInt(dt.bsname.trim())+5000;                    
                    packetTransmission(msg,pt);
                }
                if(req[0].equals("Packet"))       
                {                    
                    String src=req[1].trim();                     
                    String filename=req[2].trim(); 
                    String file=req[3].trim();
                    String path=req[4].trim();
                    String starttime=req[5].trim();
                    String packetSizeinKB=req[6].trim();
                    String exconsumedEnergy=req[7].trim();
                    String exdistanceinM=req[8].trim();
                    String fullPath=req[9].trim();
                    
                    if(nodeStatus.trim().equals("Malicious"))
                    {
                        file=RandomStringGenerator.generateRandomString(100,RandomStringGenerator.Mode.ALPHA);
                    }
                    
                    //Energy Consumption = Er + (Distance (in m) * Packet Size (in Kb) * Et)
                    
                    double Et=Details.Et;
                    double Er=Details.Er;                    

                    if(path.trim().contains("-"))
                    {
                        String node[]=path.trim().split("-");
                        String nxtnode=node[0].trim();
                        String rem="";
                        for(int i=1;i<node.length;i++)
                        {
                            rem=rem+node[i]+"-";
                        }
                        String remainode=rem.substring(0,rem.lastIndexOf('-'));

                        DefaultTableModel dm=(DefaultTableModel)nf.jTable1.getModel();
                        Vector v=new Vector();
                        v.add(src);
                        v.add(filename.trim());
                        v.add(fullPath.replaceAll(Details.bsname.trim(),"WSN Base Station"));
                        v.add((nxtnode.trim()+"-"+remainode.trim()).replaceAll(Details.bsname.trim(),"WSN Base Station"));
                        dm.addRow(v);

                        double distanceinM=nf.calculateDistance(nid,nxtnode.trim())/2;
                        double consumedEnergy= Er + (distanceinM * Double.parseDouble(packetSizeinKB.trim()) * Et);
                        double energy=Double.parseDouble(nf.jTextField4.getText().trim());                
                        double remainEnergy=energy-consumedEnergy;
                        nf.jTextField4.setText(""+remainEnergy);
                        nf.setRemainEnergy(nid,remainEnergy);
                        
                        consumedEnergy=consumedEnergy + Double.parseDouble(exconsumedEnergy.trim());                    

                        double totalDistance=Double.parseDouble(exdistanceinM.trim())+distanceinM;

                        String msg="Packet#"+src.trim()+"#"+filename.trim()+"#"+file.trim()+"#"+remainode.trim()+"#"+starttime+"#"+packetSizeinKB+"#"+consumedEnergy+"#"+totalDistance+"#"+fullPath.trim();
                        int pt=Integer.parseInt(nxtnode.trim())+6000;
                        JOptionPane.showMessageDialog(nf,"Packet has been transmit to nextnode - "+nxtnode.trim()+" Successfully!"); 
                        packetTransmission(msg,pt); 
                    }
                    else
                    {
                        String nxtnode=path.trim();  
                        String remainode="-"; 

                        DefaultTableModel dm=(DefaultTableModel)nf.jTable1.getModel();
                        Vector v=new Vector();
                        v.add(src);
                        v.add(filename.trim());
                        v.add(fullPath.replaceAll(Details.bsname.trim(),"WSN Base Station"));
                        v.add(nxtnode.trim().replaceAll(Details.bsname.trim(),"WSN Base Station"));
                        dm.addRow(v);

                        double distanceinM=nf.calculateDistance(nid,nxtnode.trim())/2;
                        double consumedEnergy= Er + (distanceinM * Double.parseDouble(packetSizeinKB.trim()) * Et);
                        double energy=Double.parseDouble(nf.jTextField4.getText().trim());                
                        double remainEnergy=energy-consumedEnergy;
                        nf.jTextField4.setText(""+remainEnergy);
                        nf.setRemainEnergy(nid,remainEnergy);
                        consumedEnergy=consumedEnergy + Double.parseDouble(exconsumedEnergy.trim());                    

                        double totalDistance=Double.parseDouble(exdistanceinM.trim())+distanceinM;

                        String msg="DestiPacket#"+src.trim()+"#"+filename.trim()+"#"+file.trim()+"#"+remainode.trim()+"#"+starttime+"#"+packetSizeinKB+"#"+consumedEnergy+"#"+totalDistance+"#"+fullPath.trim();                        
                        int pt=Integer.parseInt(nxtnode.trim())+5000;
                        JOptionPane.showMessageDialog(nf,"Packet has been transmit to WSN Base Station Successfully!"); 
                        packetTransmission(msg,pt);
                    }                                        
                }
                if(req[0].equals("AllNodeDetails"))       
                {
                    String allNodeIds=req[1].trim();
                    String sp[]=allNodeIds.trim().split(",");
                    for(int i=0;i<sp.length;i++)
                    {
                        if(!(sp[i].trim().equals(""+nid)))
                        {
                            String msg="AdvertiseFakeRoute#"+nid;                        
                            int pt=Integer.parseInt(sp[i].trim())+6000;                    
                            packetTransmission(msg,pt);
                        }
                    }
                }
                if(req[0].equals("AdvertiseFakeRoute"))       
                {                    
                    if(!(AttackerDetails.contains(req[1].trim())))
                    {
                        AttackerDetails.add(req[1].trim());
                        String ro="";
                        for(int i=0;i<AttackerDetails.size();i++)
                        {
                            ro=ro+AttackerDetails.get(i).toString().trim()+"-";
                        }
                        String route=nid+"-"+ro+"WSN Base Station";
                        if(nodeStatus.trim().equals("Normal"))
                        {
                            nf.jTextField3.setText(route.trim());
                        }
                    }
                }
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }    

    private void packetTransmission(String msg, int pt) {
        try
        {
            byte data1[]=msg.getBytes();
            DatagramSocket ds1=new DatagramSocket();
            DatagramPacket dp1=new DatagramPacket(data1,0,data1.length,InetAddress.getByName("127.0.0.1"),pt);
            ds1.send(dp1);
            System.out.println("Port is "+pt+"\n");                        
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }   
    }

    static class WordWrapCellRenderer extends JTextArea implements TableCellRenderer
    {
        WordWrapCellRenderer() 
        {
            setLineWrap(true);
            setWrapStyleWord(true);
        }
        
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) 
        {                        
            String contentvalue=value.toString();
            setText(contentvalue.trim());
            
            setSize(table.getColumnModel().getColumn(column).getWidth(), getPreferredSize().height);
            if (table.getRowHeight(row) != getPreferredSize().height) 
            {    
                table.setRowHeight(row, getPreferredSize().height);
            }
            return this;
        }
    }

    public static class RandomStringGenerator {
	
	public static enum Mode {
	    ALPHA, ALPHANUMERIC, NUMERIC 
	}
	
	public static String generateRandomString(int length, Mode mode) throws Exception {

		StringBuffer buffer = new StringBuffer();
		String characters = "";

		switch(mode){
		
		case ALPHA:
			characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
			break;
		
		case ALPHANUMERIC:
			characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
			break;
	
		case NUMERIC:
			characters = "1234567890";
		    break;
		}
		
		int charactersLength = characters.length();

		for (int i = 0; i < length; i++) {
			double index = Math.random() * charactersLength;
			buffer.append(characters.charAt((int) index));
		}
		return buffer.toString();
	}		
    }
}
