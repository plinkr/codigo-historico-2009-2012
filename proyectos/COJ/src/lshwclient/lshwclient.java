/*
 * lshwclient.java
 * 
 * Copyright (C) 2012 Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 * 
 * This file is part of "Proyecto Biblioteca para BD".
 * 
 * "Proyecto Biblioteca para BD" is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * 
 * "Proyecto Biblioteca para BD" is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with "Proyecto Biblioteca para BD".  If not, see <http ://www.gnu.org/licenses/>.
 */

package lshwclient;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.IntBuffer;
import java.util.Date;

/**
 *
 * @author Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 */
public class lshwclient {
	public static void main(String args[])	throws Exception {
		try	{
/////////////////////////////////LSHW////////////////////////////////////
			Runtime rt	= Runtime.getRuntime();
			Process proc	= rt.exec("lshw");
			InputStream myis=proc.getInputStream();
			InputStreamReader myisr = new InputStreamReader(myis);
			BufferedReader br = new BufferedReader(myisr);
			String line=null;
			String lshwstring="";
			while ( (line = br.readLine()) != null)  {
				lshwstring += line.trim().replace("'","")+"\n";
			}

///////////////////////////////GET IP ADDRESS///////////////////////////
			proc        = rt.exec("ifconfig -a");
			myis=proc.getInputStream();
			myisr = new InputStreamReader(myis);
			br = new BufferedReader(myisr);
			line=null;Integer i=0;String macip="";String[] mac; String[] ip;
			while ( (line = br.readLine()) != null) 	{
				if (line.contains("Link encap") && line.contains("HWaddr"))	{
					mac=line.trim().split("HWaddr");
					line=br.readLine().trim();
					if (line.contains("inet addr"))	{
						ip=line.replace("inet addr:","").split("Bcast");
					} // no se llena el ip, lo voy a sacar del if
					else {
						ip = new String[1]; ip[0] = "192.168.1.1";// lleno el ip con una cadena default
					}
						macip+="&mac["+i+"]="+mac[1].trim()+"&ip["+i+"]="+ip[0].trim();
					//} //bracket del if interno original
				}
			}
//////////////////////////////GET USERNAME//////////////////////////
			proc        = rt.exec("whoami");
			myis=proc.getInputStream();
			myisr = new InputStreamReader(myis);
			br = new BufferedReader(myisr);
			String user=br.readLine();

/////////////OS Name/////////////////////////////////////////////////
			proc	= rt.exec("uname -rsv");
			myis=proc.getInputStream();
			myisr = new InputStreamReader(myis);
			br = new BufferedReader(myisr);
			line=null;
			String os=br.readLine().trim().replace("'","").replace(" ","%20");


			File mydir = new File("/etc");
			File[] myfiles = mydir.listFiles();
			Integer j=-1;
			long k=0;

			FileReader myfilereader;
			for (i=0;i<myfiles.length;i++)	{
				line=myfiles[i].getName();
				if (!myfiles[i].isDirectory() && (j==-1 || myfiles[i].lastModified()>k) && (line.endsWith("release")||line.endsWith("version")) )	{
					k=myfiles[i].lastModified();
					j=i;
				}
			}
			myfilereader = new FileReader(myfiles[j]);
			br = new BufferedReader(myfilereader);
			line = br.readLine().replace(" ","%20");
			if (line.length()>6) os=line;

//////////////////////////////////////OS INSTALLATION DATE//////////////////////////////////

			Date osdate = new java.sql.Date(k);
			String os_date=osdate.toString().replace("-","");

///////////////////////////////////MONITOR SERIAL NUMBER/////////////////////////////////
			String pnpmon="&pnpmon=0";
//proc = rt.exec("cat toshiba.raw");
			proc        = rt.exec("get-edid");
			myis=proc.getInputStream();
			String monitor_url="";

			IntBuffer t= IntBuffer.allocate(128);
			int[] myval= t.array();
			i=0;
			while ( (j=myis.read())!=-1)	{
				myval[i]=j;
				i++;
			}

			if (i==128)	{
				i=256*myval[8]+myval[9];
				String monitor="";
				if (myval[11]<16)	monitor="0";
				monitor+=Integer.toHexString(myval[11]);
				if (myval[10]<16)	monitor+="0";
				monitor+=Integer.toHexString(myval[10]);
				monitor= (char) (((i>>10) & 0x1f) + 64) + ""+ (char) (((i>>5) & 0x1f) + 64) + "" +(char) ((i & 0x1f) + 64)+monitor.toUpperCase();
				long m,n,o,p;
				m= (long) myval[12];n= (long) myval[13];o= (long) myval[14];p= (long) myval[15];
				Long monitor_sn= m+ 256*n+ 65536*o+16777216*p;

				String temp="";String mondesc="";String monsn="";
				if (myval[54]==0 && myval[55]==0 && myval[56]==0 && (myval[57]==0xFC || myval[57]==0xFF) && myval[58]==0)	{
					j=59;temp="";
					while(j<72 && myval[j]!=0xA){
						temp+=(char) myval[j];
						j++;
					}
					if (myval[57]==0xFC)	mondesc+=temp;
					else monsn+=temp;
				}

				if (myval[72]==0 && myval[73]==0 && myval[74]==0 && (myval[75]==0xFC || myval[75]==0xFF) && myval[76]==0)	{
					j=77;temp="";
					while(j<90 && myval[j]!=0xA){
						temp+=(char) myval[j];
						j++;
					}
					if (myval[75]==0xFC)	mondesc+=temp;
					else monsn+=temp;
				}
				if (myval[90]==0 && myval[91]==0 && myval[92]==0 && (myval[93]==0xFC || myval[93]==0xFF) && myval[94]==0)	{
					j=95;temp="";
					while(j<108 && myval[j]!=0xA){
						temp+=(char) myval[j];
						j++;
					}
					if (myval[93]==0xFC)	mondesc+=temp;
					else monsn+=temp;
				}
				if (myval[108]==0 && myval[109]==0 && myval[110]==0 && (myval[111]==0xFC || myval[111]==0xFF) && myval[112]==0)	{
					j=113;temp="";
					while(j<126 && myval[j]!=0xA){
						temp+=(char) myval[j];
						j++;
					}
					if (myval[111]==0xFC)	mondesc+=temp;
					else monsn+=temp;
				}
				mondesc=mondesc.trim();
				monsn=monsn.trim();

				pnpmon="&pnpmon=1";
				if (!monsn.equals("") || monitor_sn!=0)	{
					if (mondesc.length()<3)	mondesc=monitor;
					else mondesc=mondesc.replace(" ","%20");
					if (monsn.equals(""))	monsn=Long.toString(monitor_sn).trim();
					else monsn=monsn.replace(" ","%20");
					monitor_url="&monitor[0]="+mondesc+"&monitor_pnp[0]="+monitor+"&monitor_sn[0]="+monsn;
				}
			}

/*                              define camino a unisshi
si el camino al servidor web UNISSHI es http://<unisshi server address>/unisshi, entonces: */
String unisshipath="/unisshi";
///////////////////////////////////////////////////////////////////////////////////////////////////
			String path = unisshipath+"/engine/readlshw.php?user="+user+"&os="+os+"&os_date="+os_date+pnpmon+monitor_url+macip;
			String command = "--mango\r\n" + "Content-Disposition: name=\"MAX_FILE_SIZE\" \r\n" + "\r\n" + "\r\n--mango\r\n" + "Content-Disposition: attachment; name=\"datafile\"; filename=\"lshw.txt\"\r\n" + "Content-Type: text/plain\r\n" + "Content-Transfer-Encoding: binary\r\n" + "\r\n";
			String trail = "\r\n--mango--\r\n";
			String header = "POST "+path+" HTTP/1.0\r\n" + "Content-Type: multipart/form-data, boundary=mango\r\n" + "Content-Length: " + ((int) (lshwstring.length()+command.length()+trail.length())) + "\r\n" + "\r\n";
//			command=header+command; //commented out by me--

System.out.println(lshwstring); //for testing purposes... delete!
System.out.println(lshwstring.length());//for testing purposes... delete!
System.out.println(command);//for testing purposes... delete!
//lshwstring += lshwstring;//for testing purposes... delete!
System.out.println(lshwstring.length());//for testing purposes... delete!
System.out.println(path);

///////////////////////////////////define unisshiserver and unisshiserverport//////////////////////////////////////////////
/// if your zCI server address is http://localhost/zci, then:
String unisshiserver="localhost";
Integer unisshiserverport=80;
/////////////////////////////////////SEND HTTP DATA TO ZCI SERVER/////////////////////////////////////////////
			Socket socket = new Socket(InetAddress.getByName(unisshiserver),unisshiserverport);
			DataOutputStream raw = new DataOutputStream(socket.getOutputStream());
			Writer wr = new OutputStreamWriter(raw);

			wr.write(header); //added by me
	//		wr.flush(); //added by me

			wr.write(command);

			wr.flush();
			raw.write(lshwstring.getBytes());
			raw.flush();
			wr.write(trail);
			wr.flush();

			BufferedReader rd = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			line="";
			while ((line = rd.readLine()) != null) {
				System.out.println(line);
			}
			wr.close();
			raw.close();


			socket.close();
			System.exit(0);

		}
		catch (Exception myexception)	{
			System.out.println(myexception);
		}
	}
}
