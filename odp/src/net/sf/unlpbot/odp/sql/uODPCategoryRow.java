/**
 *
 * Projec name:
 *	unlpbot																				
 * Module name:
 *	odpdp
 * Package name:
 *	net.sf.unlpbot.odp.sql
 * File name:
 *	uODPCategoryRow.java
 * Created on:
 *	7-dic-2004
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
 * Such project is owned, as date 7-dic-2004, by:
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
 * Details about project as date 7-dic-2004:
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

import net.sf.unlpbot.odp.uODPGlobal;

import java.sql.*;


/**
 * uNLPBot: Unintelligent Natural Language Processing chatter BOT<p>												
 * Copyright (C) 2004. All rights reserved.<p>
 * Use is subject to license terms.<p>																							
 * Initial developer(s):	gni.<p>		
 * @author gni at users.sourceforge.net<p>
 */
public class uODPCategoryRow {
	public static int numerrors=0;
	public static int numoks=0;
	public static int numtotals=0;
	// Mandatory fields
	public String Topic = null;
	public int catid = 0;
	public String lastUpdate = null;
	public String Title = null;
	// Optional fields
	public String aolsearch = null;
	public String dispname = null;
	public String Description = null;
	// Optional fields with mandatory value
	public int fatherid=0;
	public 	uODPCategoryRow() {
		this.catid = 0;
		this.Topic = null;
		this.lastUpdate = null;
		this.Title = null;
		this.fatherid=0;
	}
	
	public 	uODPCategoryRow(int catid,
							String Topic,
							String lastUpdate,
							String Title) {
		this.catid = catid;
		this.Topic = Topic;
		this.lastUpdate = lastUpdate;
		this.Title = Title;
		this.fatherid=0;
	}
	public 	uODPCategoryRow(int catid,
							String Topic,
							String lastUpdate,
							String Title,
							int fatherid) {
		this.catid = catid;
		this.Topic = Topic;
		this.lastUpdate = lastUpdate;
		this.Title = Title;
		this.fatherid=fatherid;
	}
	public 	uODPCategoryRow(int catid,
							String Topic,
							String lastUpdate,
							String Title,
							int fatherid,
							int priority) {
		this.catid = catid;
		this.Topic = Topic;
		this.lastUpdate = lastUpdate;
		this.Title = Title;
		this.fatherid=fatherid;
	}

    public String getFields() {
		boolean onlyMandatories=true;
		String temp="(";
		temp = temp + " `Topic`,";
		temp = temp + " `catid`,";
		if (this.aolsearch!=null && this.aolsearch.length()>0) {
			temp = temp + " `aolsearch`,";
			}
		if (this.dispname!=null && this.dispname.length()>0) {
			temp = temp + " `dispname`,";
			}
		if (this.Description!=null && this.Description.length()>0) {
			temp = temp + " `Description`,";
		}
		if (this.lastUpdate!=null && this.lastUpdate.length()>0) {
			temp = temp + " `lastUpdate`,";
		}
		if (this.fatherid!=0) {
			temp = temp + " `fatherid`,";
			}
		temp = temp + " `Title` ";
		temp = temp + ")";
		return temp;
	}
    private int numValues=0;
	public void setValues(PreparedStatement stmt) {
		try {
		numValues=numValues+1;
		boolean onlyMandatories=true;
		stmt.setString(numValues, this.Topic);
		numValues=numValues+1;
		stmt.setInt(numValues, this.catid);
		numValues=numValues+1;
		if (this.aolsearch!=null && this.aolsearch.length()>0) {
			stmt.setString(numValues, this.aolsearch);
			numValues=numValues+1;
			}
		if (this.dispname!=null && this.dispname.length()>0) {
			stmt.setString(numValues, this.dispname);
			numValues=numValues+1;
			}
		if (this.Description!=null && this.Description.length()>0) {
			stmt.setString(numValues, this.Description);
			numValues=numValues+1;
		}
		if (this.lastUpdate!=null && this.lastUpdate.length()>0) {
			stmt.setString(numValues, this.lastUpdate);
			numValues=numValues+1;
		}
		if (this.fatherid!=0) {
			stmt.setInt(numValues, this.fatherid);
			numValues=numValues+1;
			}
		stmt.setString(numValues, this.Title);
		} catch (Exception e) {}
	}
	
	public String getValues() {
		boolean onlyMandatories=true;
		String temp="";
		temp = temp + "?,";
		temp = temp + "?,";
		if (this.aolsearch!=null && this.aolsearch.length()>0) {
			temp = temp + "?,";
			}
		if (this.dispname!=null && this.dispname.length()>0) {
			temp = temp + "?,";
			}
		if (this.Description!=null && this.Description.length()>0) {
			temp = temp + "?,";
		}
		if (this.lastUpdate!=null && this.lastUpdate.length()>0) {
			temp = temp + "?,";
		}
		if (this.fatherid!=0) {
			temp = temp + "?,";
			}
		temp = temp + "?";
		return temp;
	}
	
	public int store(Connection con) {
		numtotals=numtotals+1;
		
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
	      sql =	  "INSERT INTO `odp_categories` " + fields + "\n" +
				          "VALUES ( " + values + " );";
 	  	  stmt = con.prepareStatement(sql);
	      this.setValues(stmt);
	      result = stmt.executeUpdate();
	      stmt.close();
	      numoks=numoks+1;
 	  	  } catch (Exception e) {
 	  	  	numerrors=numerrors+1;
 	  	  	result=0;
 	  	  }
		return result;
	}
}
