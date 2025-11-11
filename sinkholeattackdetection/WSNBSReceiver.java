/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sinkholeattackdetection;

import java.awt.Component;
import java.math.BigInteger;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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
public class WSNBSReceiver extends Thread{
    WSNBSFrame sf;
    int sid,port;
    ArrayList norep=new ArrayList();
    ArrayList norep1=new ArrayList();
    DecimalFormat df=new DecimalFormat("#.##");
    public static int mustforreconstruct=3;
    public static BigInteger prime;
    public static ArrayList allShares=new ArrayList();
    
    WSNBSReceiver(WSNBSFrame f, int sinkid)
    {
        sf=f;
        sid=sinkid;
        port=sid+5000;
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
                if(req[0].equals("AllNodeDetails"))       
                {
                    String allNIds="";
                    for(int i=0;i<sf.jTable1.getRowCount();i++)
                    {
                        String nodeId=sf.jTable1.getValueAt(i,0).toString().trim();
                        allNIds=allNIds+nodeId.trim()+",";
                    }
                    String allNodeIds=allNIds.substring(0,allNIds.lastIndexOf(','));
                    
                    String msg="AllNodeDetails#"+allNodeIds;                        
                    int pt=Integer.parseInt(req[1].trim())+6000;                    
                    packetTransmission(msg,pt);
                }
                if(req[0].equals("DestiPacket"))       
                {
                    String src=req[1].trim();
                    String filename=req[2].trim();
                    String file=req[3].trim();
                    String path=req[9].trim();                                        
                    
                    DateFormat df = new SimpleDateFormat("dd/MM/yy hh:mm:ss aa");
                    Date dateobj = new Date();
                    String time=df.format(dateobj).trim();
                    
                    JOptionPane.showMessageDialog(sf,"Packet received and stored successfully!"); 
                    
                    DefaultTableModel dm=(DefaultTableModel)sf.jTable2.getModel();
                    Vector v=new Vector();
                    v.add(src.trim());
                    v.add(filename.trim());
                    v.add(file.trim());                    
                    //v.add(path.trim().replaceAll(Details.bsname.trim(),"WSN Base Station"));
                    String pa=path.substring(0,path.lastIndexOf('-'));
                    v.add(pa.trim()+"-WSN Base Station");
                    v.add(time.trim());
                    dm.addRow(v); 
                    
                    String traversalPath=path.trim().replaceAll(Details.bsname.trim(),"WSN Base Station");
                    
                    try
                    {
                        WSNDeviceFrame.Signature sg=new WSNDeviceFrame.Signature();
                        String newMessageDigestHash=sg.calculateRFC2104HMAC(file.trim(),"HmacMD5");

                        String msg="NewMessageDigestHash#"+src+"#"+filename.trim()+"#"+traversalPath.trim()+"#"+newMessageDigestHash.trim()+"#"+sid;
                        int pt=7000;
                        JOptionPane.showMessageDialog(sf,"New Message Digest Hash generated and transmitted to Trusted Third Party Successfully!"); 
                        packetTransmission(msg,pt);
                    }
                    catch(Exception e)
                    {
                        e.printStackTrace();
                    }
                }
                if(req[0].equals("SuspiciousDevices"))       
                {
                    String SuspiciousDevices=req[1].trim();
                    JOptionPane.showMessageDialog(sf,"Message Digest Hash based Suspicious Device Details received successfully!"); 
                    sf.jTextArea2.setText(SuspiciousDevices.trim().replaceAll(",", "\n"));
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
}
