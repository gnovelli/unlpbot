/**
 *
 * Projec name:
 *	unlpbot																				
 * Module name:
 *	odpdp
 * Package name:
 *	net.sf.unlpbot.odp.sql
 * File name:
 *	uODPExternalPageRow.java
 * Created on:
 *	9-dic-2004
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
 * Such project is owned, as date 9-dic-2004, by:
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
 * Details about project as date 9-dic-2004:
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

package net.sf.unlpbot.odp.sql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import net.sf.unlpbot.odp.uODPGlobal;

/**
 * uNLPBot: Unintelligent Natural Language Processing chatter BOT<p>												
 * Copyright (C) 2004. All rights reserved.<p>
 * Use is subject to license terms.<p>																							
 * Initial developer(s):	gni.<p>		
 * @author gni at users.sourceforge.net<p>
 */
public class uODPExternalPageRow {
	// Mandatory fields
	public String link = null;
	public String Title = null;
	public String Description = null;
	public int catid = 0;
	// Optional fields
	public String type = null;
	public int priority = 0;
	public String mediadate = null;
	
	public 	uODPExternalPageRow() {
		this.link = null;
		this.Title = null;
		this.Description = null;
		this.catid = 0;
	}
	
	public 	uODPExternalPageRow(String link,
								String Title,
								String Description,
								int catid) {
		this.link = link;
		this.Title = Title;
		this.Description = Description;
		this.catid = catid;
	}

    public String getFields() {
		String temp="(";
		if (this.type!=null && this.type.length()>0) {
			temp = temp + " `type`,";
		}
		temp = temp + " `link`,";
		if (this.Title!=null && this.Title.length()>0) {
			temp = temp + " `Title`,";
		}
		if (this.Description!=null && this.Description.length()>0) {
			temp = temp + " `Description`,";
		}
		if (this.mediadate!=null && this.mediadate.length()>0) {
			temp = temp + " `mediadate`,";
			}
		if (this.priority!=0) {
			temp = temp + " `priority`,";
		}
		temp = temp + " `catid` ";
		temp = temp + ")";
		return temp;
	}
	public void setValues(PreparedStatement stmt) {
	    int numValues=0;
		try {
			if (this.type!=null && this.type.length()>0) {
				numValues=numValues+1;
				stmt.setString(numValues, this.type);
			}
		numValues=numValues+1;
		stmt.setString(numValues, this.link);
		if (this.Title!=null && this.Title.length()>0) {
			numValues=numValues+1;
			stmt.setString(numValues, this.Title);
		}
		if (this.Description!=null && this.Description.length()>0) {
			numValues=numValues+1;
			stmt.setString(numValues, this.Description);
		}
		if (this.mediadate!=null && this.mediadate.length()>0) {
			numValues=numValues+1;
			stmt.setString(numValues, this.mediadate);
			}
		if (this.priority!=0) {
			numValues=numValues+1;
			stmt.setInt(numValues, this.priority);
			}
		numValues=numValues+1;
		stmt.setInt(numValues, this.catid);
		} catch (Exception e) {}
	}
	
	public String getValues() {
		boolean onlyMandatories=true;
		String temp="";
		if (this.type!=null && this.type.length()>0) {
			temp = temp + "?,";
		}
		temp = temp + "?,";
		if (this.Title!=null && this.Title.length()>0) {
			temp = temp + "?,";
		}
		if (this.Description!=null && this.Description.length()>0) {
			temp = temp + "?,";
		}
		if (this.mediadate!=null && this.mediadate.length()>0) {
			temp = temp + "?,";
			}
		if (this.priority!=0) {
			temp = temp + "?,";
			}
		temp = temp + "?";
		return temp;
	}
	
	public int store(Connection con) {
		int result=0;
		String fields = null;
		String values = null;
		String sql = null;
		PreparedStatement stmt = null;
		try {
 	  	  if (con.isClosed()) {
		      con = DriverManager.getConnection("jdbc:mysql://"+uODPGlobal.sqlhost+"/" +uODPGlobal.sqldb+"?user="+uODPGlobal.sqluser+"&password="+uODPGlobal.sqlpass+"&useUnicode=true&characterEncoding=UTF-8");
 	  	  }
	      fields=this.getFields();
	      values=this.getValues();
	      sql =	  "INSERT INTO `odp_externalpages` " + fields + "\n" +
				          "VALUES ( " + values + " );";
 	  	  stmt = con.prepareStatement(sql);
	      this.setValues(stmt);
	      result = stmt.executeUpdate();
	      stmt.close();
 	  	  } catch (Exception e) {
 	  	  	result=0;
 	  	  }
		return result;
	}
}
