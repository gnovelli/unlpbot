/**
 *
 * Projec name:
 *	unlpbot																				
 * Module name:
 *	unlpbot
 * Package name:
 *	net.sf.unlpbot.irc.base
 * File name:
 *	uNLPBotConf.java
 * Created on:
 *	3-dic-2004
 * By:
 *	gni																			
 * Email address:
 *	gni at users.sourceforge.net
 *
 * --------------------------------------------------------------------------
 *
 * This file is part of uNLPBot project hosted on Sourceforge.net
 * at URL: http://sourceforge.net/projects/unlpbot/												
 * You can visit project homepage										
 * at URL: http://unlpbot.sourceforge.net/
 *
 * --------------------------------------------------------------------------
 *
 * Such project is owned, as date 3-dic-2004, by:
 * 	Sourceforge.net User:
 *		gni													
 * 	Sourceforge.net User ID:
 *		1154253												
 * 	Sourceforge.net User Email address:
 *		gni@users.sourceforge.net									
 * 	Sourceforge.net Member since:		
 *		2004-11-07 09:35 UTC											
 *
 * --------------------------------------------------------------------------
 *
 * Details about project as date 3-dic-2004:
 * 	Sourceforge.net Project UNIX name:	unlpbot
 * 	Sourceforge.net Project ID:		125225														
 * 	Sourceforge.net Registered: 	2004-11-27 15:55 UTC
 *
 * 	Sourceforge.net Original project description:													
 * 		uNLPBot is a chatter bot based on NLP (Natural
 *		Language Processing) theory, able to parse small but
 *		representative subsets of english natural language and
 *		to produce english sentences compliant to english grammar
 *		and related to conversation threads.							
 *
 * --------------------------------------------------------------------------
 *
 * This program is free software; you can redistribute it and/or modify it
 * under the terms of the GNU General Public License as published by the
 * Free Software Foundation; either version 2 of the License, or (at your	
 * option) any later version.									
 *																					
 * This program is distributed in the hope that it will be useful, but
 * WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 * or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General Public License
 * for more details.	
 *																							
 * You should have received a copy of the GNU General Public License along
 * with this program; if not, write to:
 * 		Free Software Foundation, Inc.																		
 * 		59 Temple Place, Suite 330																		
 * 		Boston, MA  02111-1307																			
 * 		USA				                                                                
 *
 * --------------------------------------------------------------------------
 * uNLPBot: Unintelligent Natural Language Processing chatter BOT
 * Copyright (C) 2004. All rights reserved.
 * Use is subject to license terms.														
 * Initial developer(s):	gni.														
 *
 */

package net.sf.unlpbot.irc.base;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

/**
 * uNLPBot: Unintelligent Natural Language Processing chatter BOT<p>												
 * Copyright (C) 2004. All rights reserved.<p>
 * Use is subject to license terms.<p>																							
 * Initial developer(s):	gni.<p>		
 * @author gni at users.sourceforge.net<p>
 */

public class uNLPBotConf {
  public int id=0;
  public String language;
  public String nickname;
  public String ident;
  public String realname;
  public String version = "uNLPBot Version " + uNLPBotGlobal.version;
  public String finger = "ouch";
  public String server = "127.0.0.1";
  public int port = 6667;
  
  public Set channels = new HashSet();
  
  public uNLPBotConf(String nickname,String ident, String realname) {
  	this.nickname=nickname;
  	this.ident=ident;
  	this.realname=realname;
  }
  public uNLPBotConf(String nickname,String ident, String realname, String version, String finger) {
  	this(nickname,ident,realname);
  	this.version = version;
  	this.finger = finger;
  }
  public uNLPBotConf(String confname) {
    try {
      Class.forName("com.mysql.jdbc.Driver");
    } 
    catch (ClassNotFoundException e) {
      System.out.println("Exception: Cannot Load JDBC Driver");
      return;
    }
  
    try {
      Connection con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
   
      Statement stmt = con.createStatement();
      ResultSet rs = stmt.executeQuery("SELECT * FROM botconf WHERE confname='"+confname+"'");

      if(rs.next()) {
        this.id=rs.getInt("id");
        this.language=rs.getString("language");
        this.nickname=rs.getString("nickname");
        this.ident=rs.getString("ident");
        this.realname=rs.getString("realname");
        this.version=rs.getString("version");
        this.finger=rs.getString("finger");
        this.server=rs.getString("server");
        this.port=rs.getInt("port");
      }
      rs.close();
      rs = stmt.executeQuery("SELECT * FROM botchans WHERE botid='"+this.id+"'");

      while(rs.next()) {
        this.channels.add(rs.getString("chan"));
      }
      rs.close();

      stmt.close();
      con.close(); 
    }
    catch (SQLException e) {
      System.out.println("SQL Exception: " + e.getMessage());
      e.printStackTrace(System.out);
    } 
  } 
}
 
