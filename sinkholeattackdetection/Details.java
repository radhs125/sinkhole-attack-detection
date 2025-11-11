/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package sinkholeattackdetection;

import java.util.ArrayList;

/**
 *
 * @author admin
 */
public class Details 
{        
    static String node_path="10.txt";
    static String bsname="10";
    
    //static String node_path="20.txt"; 
    //static String bsname="20";
    
    //static String node_path="30.txt"; 
    //static String bsname="30";
    
    //static String node_path="40.txt"; 
    //static String bsname="40";
    
    //static String node_path="50.txt"; 
    //static String bsname="50";
    
    //static String node_path="60.txt"; 
    //static String bsname="60";
    
    //static String node_path="90.txt"; 
    //static String bsname="90";
    
    //static String node_path="100.txt";
    //static String bsname="100";
    
    static int no_nodes=0;
    static ArrayList nodeList=new ArrayList();
    static ArrayList NodeNames=null;
    static int distance[][]=null;
    static int distance_duplicate[][]=null; 
    static ArrayList cenList=new ArrayList();
    static ArrayList clsHead=new ArrayList();
    
    static double nodePos[][];
    static ArrayList clsList[];
    
    static int action=4;
    
    static ArrayList GN=new ArrayList();
    static ArrayList CLId=new ArrayList();
    
    static ArrayList allRoutes=new ArrayList();
    static ArrayList allAvailableRoutes=new ArrayList();
    static ArrayList allRoutesCost=new ArrayList();
    
    static String SourceN="",DestinN="";
    
    static double Er=0.4;   // required energy to receive packet   // https://www.semanticscholar.org/paper/An-Energy-Consumption-Evaluation-of-Reactive-and-in-Er-rouidi-Moudni/4a4ea32c68b01b4c46ede9168dfc16ba7cf4822e
    static double Et=0.6;   // required energy to send packet
    static double cost=0.05;// 0.05 rupee for 1 jules energy consumption during packet transmission
    
    public static ArrayList wakeup=new ArrayList();
    
    static ArrayList NodeNamesOnly=new ArrayList();
    static ArrayList NodeNamesWithPosition=new ArrayList();
}
