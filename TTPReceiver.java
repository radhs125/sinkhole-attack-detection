/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package trustedthirdparty;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author SEABIRDS-PC
 */
public class TTPReceiver extends Thread {
    
    TTPFrame tf;
    public static int sinkid=-1;
    
    TTPReceiver(TTPFrame f)
    {
        tf=f;                
    }
    
    public void run()
    {
        try
        {
            DatagramSocket ds=new DatagramSocket(7000);
            while(true)
            {                
                byte data[]=new byte[200000];
                DatagramPacket dp=new DatagramPacket(data,0,data.length);
                ds.receive(dp);
                String str=new String(dp.getData()).trim(); 
                System.out.println("Received: "+str);
                String req[]=str.split("#");
                if(req[0].equals("MessageDigestHash"))       
                {
                    String src=req[1].trim();
                    String filename=req[2].trim();
                    String path=req[3].trim();
                    String mdh=req[4].trim();                                       
                    
                    DefaultTableModel dm=(DefaultTableModel)tf.jTable2.getModel();
                    Vector v=new Vector();
                    v.add(src.trim());
                    v.add(filename.trim());
                    v.add(path.trim());                    
                    v.add(mdh.trim());
                    dm.addRow(v); 
                }
                if(req[0].equals("NewMessageDigestHash"))       
                {
                    String src=req[1].trim();
                    String filename=req[2].trim();
                    String path=req[3].trim();
                    String nmdh=req[4].trim();                                       
                    String si=req[5].trim();
                    sinkid=Integer.parseInt(si.trim());
                    
                    DefaultTableModel dm=(DefaultTableModel)tf.jTable3.getModel();
                    Vector v=new Vector();
                    v.add(src.trim());
                    v.add(filename.trim());
                    v.add(path.trim());                    
                    v.add(nmdh.trim());
                    dm.addRow(v); 
                }
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
