/**
 *
 * Projec name:
 *	unlpbot																				
 * Module name:
 *	odpdp
 * Package name:
 *	net.sf.unlpbot.odp
 * File name:
 *	uODPStructureParser.java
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

package net.sf.unlpbot.odp;

import java.util.*;
import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import net.sf.unlpbot.odp.sql.*;

/**
 * uNLPBot: Unintelligent Natural Language Processing chatter BOT<p>												
 * Copyright (C) 2004. All rights reserved.<p>
 * Use is subject to license terms.<p>																							
 * Initial developer(s):	gni.<p>		
 * @author gni at users.sourceforge.net<p>
 */
public class uODPStructureParser implements uODPParserInterface {
	protected boolean debug=false;
	protected boolean processed = false;
	
    public Connection con;
	
	public String path=null;
	protected boolean processingCategory = false;
	protected uODPCategoryRow categoryRow = null;
	protected boolean processingCategoryDescription = false;
	protected String categoryDescription = null;
	protected uODPCategoryRow fatherCategoryRow = null;
	
	protected uODPLetterbarRow letterbarRow = null;
	protected uODPEditorRow editorRow = null;
	protected uODPRelatedRow relatedRow = null;
	protected uODPAltlangRow altlangRow = null;
	protected uODPNewsGroupRow newsGroupRow = null;

	protected boolean processingAlias = false;
	protected uODPAliasRow aliasRow = null;

	public uODPStructureParser(String path) {
		this.path = path;
		
		this.processingCategory = false;
		this.categoryRow = null;
		this.processingCategoryDescription = false;
		this.letterbarRow = new uODPLetterbarRow();
		this.editorRow = new uODPEditorRow();
		this.relatedRow = new uODPRelatedRow();
		this.altlangRow = new uODPAltlangRow();
		this.newsGroupRow = new uODPNewsGroupRow();
		
		this.processingAlias = false;
		this.aliasRow = new uODPAliasRow();
	}
	public void connect() {
	    try {
		      Class.forName("com.mysql.jdbc.Driver");
		    } 
		    catch (ClassNotFoundException e) {
		      System.out.println("Exception: Cannot Load JDBC Driver");
		      return;
		    }
		  
		    try {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uODPGlobal.sqlhost+"/" +uODPGlobal.sqldb+"?user="+uODPGlobal.sqluser+"&password="+uODPGlobal.sqlpass+"&useUnicode=true&characterEncoding=UTF-8");
		      // FIXME ?
		      this.con.setAutoCommit(false);
		    }
		    catch (SQLException e) {
		      System.out.println("SQL Exception: " + e.getMessage());
		      e.printStackTrace(System.out);
		    } 
	}
	public void disconnect() {
		    try {
		      this.con.close();
		    }
		    catch (SQLException e) {
		      System.out.println("SQL Exception: " + e.getMessage());
		      e.printStackTrace(System.out);
		    } 
	}
	public void parse() {
		this.connect();
		try {
			if (!this.con.isClosed()) {
			    try {
			        BufferedReader in = new BufferedReader(new FileReader(this.path));
			        String line;
			        int numlines=0;
			        Date date = new Date();
			        long start_time = date.getTime();
			        long elapsed_time = 0;
			        long parsed_time = 0;
			        long committed_time = 0;
			        while ((line = in.readLine()) != null) {
			        	numlines=numlines+1;
			            process(line);
			            boolean print=(numlines % 100000)==0;
			            if (print) {
			            	date = new Date();
			            	parsed_time=date.getTime();
			            	elapsed_time=(parsed_time-start_time);
			            	System.out.println("Parsed " + numlines + " lines from " + this.path + " in " + elapsed_time / 1000 + " seconds.");
			            	this.con.commit();
			            	date = new Date();
			            	committed_time=date.getTime();
			            	elapsed_time=(committed_time-parsed_time);
			            	System.out.println("Committed " + numlines + " lines from " + this.path + " in " + elapsed_time / 1000 + " seconds.");
			            }
			        }
	            	date = new Date();
	            	parsed_time=date.getTime();
	            	elapsed_time=(parsed_time-start_time);
	            	System.out.println("Parsed " + numlines + " lines from " + this.path + " in " + elapsed_time / 1000 + " seconds.");
	            	this.con.commit();
	            	date = new Date();
	            	committed_time=date.getTime();
	            	elapsed_time=(committed_time-parsed_time);
	            	System.out.println("Committed " + numlines + " lines from " + this.path + " in " + elapsed_time / 1000 + " seconds.");
			        in.close();
			    } catch (IOException e) {
			    }
			}
		} catch (Exception e) {}
	}
    
	protected void processCategory(String line) {
		processed=true;
		String[] tokens=null;
		if (line.startsWith("  <catid>")) {
			int catid=0;
			tokens = null;
			tokens = line.split("  <catid>");
			if (tokens.length==2) {
				tokens = tokens[1].split("</catid>");
				if (tokens.length==1) {
					catid=Integer.parseInt(tokens[0]);
					this.categoryRow.catid = catid;
					this.letterbarRow.catid = catid; 
					this.editorRow.catid = catid; 
					this.relatedRow.catid = catid; 
					this.altlangRow.catid = catid; 
					this.newsGroupRow.catid = catid; 
					
					this.aliasRow.catid = catid;
				}
			}
		} else if (line.startsWith("  <d:Title>")) {
			String Title=null;
			tokens = null;
			tokens = line.split("  <d:Title>");
			if (tokens.length==2) {
				tokens = tokens[1].split("</d:Title>");
				if (tokens.length==1) {
					Title=tokens[0];
					this.categoryRow.Title = Title;
				}
			}
		} else if (line.startsWith("  <d:Description>")) {
			tokens = line.split("  <d:Description>");
			if (tokens.length==2) {
				if (tokens[1].endsWith("</d:Description>")) {
						tokens = tokens[1].split("</d:Description>");
						if (tokens.length==1) {
							this.categoryDescription=tokens[0];
						} else {
							this.categoryDescription="";
						}
						this.categoryRow.Description = this.categoryDescription;
				} else {
					processingCategoryDescription=true;
					this.categoryDescription=tokens[1];
				}
			}
		} else if (line.startsWith("  <lastUpdate>")) {
			String lastUpdate=null;
			tokens = null;
			tokens = line.split("  <lastUpdate>");
			if (tokens.length==2) {
				tokens = tokens[1].split("</lastUpdate>");
				if (tokens.length==1) {
					lastUpdate=tokens[0];
					this.categoryRow.lastUpdate = lastUpdate;
				}
			}
		} else if (line.startsWith("  <aolsearch>")) {
			String aolsearch=null;
			tokens = null;
			tokens = line.split("  <aolsearch>");
			if (tokens.length==2) {
				tokens = tokens[1].split("</aolsearch>");
				if (tokens.length==1) {
					aolsearch=tokens[0];
					this.categoryRow.aolsearch = aolsearch;
				}
			}
		} else if (line.startsWith("  <dispname>")) {
			String dispname=null;
			tokens = null;
			tokens = line.split("  <dispname>");
			if (tokens.length==2) {
				tokens = tokens[1].split("</dispname>");
				if (tokens.length==1) {
					dispname=tokens[0];
					this.categoryRow.dispname = dispname;
				}
			}
		} else if (line.startsWith("  <letterbar r:resource=\"")) { // letterbar
			String letterbar=null;
			tokens = null;
			tokens = line.split("  <letterbar r:resource=\"");
			if (tokens.length==2) {
				tokens = tokens[1].split("\"/>");
				if (tokens.length==1) {
					letterbar=tokens[0];
					this.letterbarRow.letterbar = letterbar;
					if (!debug) {
						this.letterbarRow.store(con);
					}
				}
			}
		} else if (line.startsWith("  <editor r:resource=\"")) { // editor
			String editor=null;
			tokens = null;
			tokens = line.split("  <editor r:resource=\"");
			if (tokens.length==2) {
				tokens = tokens[1].split("\"/>");
				if (tokens.length==1) {
					editor=tokens[0];
					this.editorRow.editor = editor;
					if (!debug) {
						this.editorRow.store(con);
					}
				}
			}
		} else if (line.startsWith("  <related r:resource=\"")) { // related
			String related=null;
			tokens = null;
			tokens = line.split("  <related r:resource=\"");
			if (tokens.length==2) {
				tokens = tokens[1].split("\"/>");
				if (tokens.length==1) {
					related=tokens[0];
					this.relatedRow.related = related;
					if (!debug) {
						this.relatedRow.store(con);
					}
				}
			}
		} else if (line.startsWith("  <altlang r:resource=\"")) { // altlang
			String language=null;
			String resource=null;
			tokens = null;
			tokens = line.split("  <altlang r:resource=\"");
			if (tokens.length==2) {
				tokens = tokens[1].split(":");
				if (tokens.length==2) {
					language=tokens[0];
					tokens = tokens[1].split("\"/>");
					if (tokens.length==1) {
						resource=tokens[0];
						this.altlangRow.language = language;
						this.altlangRow.resource = resource;
						if (!debug) {
							this.altlangRow.store(con);
						}	
					}
				}
			}
		} else if (line.startsWith("  <newsGroup r:resource=\"")) { // altlang
			String type=null;
			String newsGroup=null;
			tokens = null;
			tokens = line.split("  <newsGroup r:resource=\"");
			if (tokens.length==2) {
				tokens = tokens[1].split(":");
				if (tokens.length==2) {
					type=tokens[0];
					tokens = tokens[1].split("\"/>");
					if (tokens.length==1) {
						newsGroup=tokens[0];
						this.newsGroupRow.type = type;
						this.newsGroupRow.newsGroup = newsGroup;
						if (!debug) {
							this.newsGroupRow.store(con);
						}
					}
				}
			}
		} else if (line.startsWith("</Topic>")) {
			processingCategory=false;
			if (this.fatherCategoryRow!=null && this.categoryRow.Topic.startsWith(this.fatherCategoryRow.Topic)) {
				this.categoryRow.fatherid = this.fatherCategoryRow.catid;
			}
			this.fatherCategoryRow = this.categoryRow;
			if (!debug) {
				this.categoryRow.store(con);
			}
		} else if (line.endsWith("</d:Description>")) {
			tokens = null;
			tokens = line.split("</d:Description>");
			if (tokens.length==2) {
				this.categoryDescription= this.categoryDescription + tokens[0];
			}
			processingCategoryDescription=false;
			this.categoryRow.Description = this.categoryDescription;
		} else if (this.processingCategoryDescription) {
			this.categoryDescription = this.categoryDescription + line;
		} else if (line.startsWith("  <symbolic")) {
			String start = null;
			int priority = 0;
			if (line.startsWith("  <symbolic r:resource=\"")) {
				start="  <symbolic r:resource=\"";
				priority = 0;
			} else if (line.startsWith("  <symbolic1 r:resource=\"")) {
				start="  <symbolic1 r:resource=\"";
				priority = 1;
			} else if (line.startsWith("  <symbolic2 r:resource=\"")) {
				start="  <symbolic2 r:resource=\"";
				priority = 2;
			} else {
				System.out.println(line);
			}
			// TODO
		} else if (line.startsWith("  <narrow")) {
			String start = null;
			int priority = 0;
			if (line.startsWith("  <narrow r:resource=\"")) {
				start="  <narrow r:resource=\"";
				priority = 0;
			} else if (line.startsWith("  <narrow1 r:resource=\"")) {
				start="  <narrow1 r:resource=\"";
				priority = 1;
			} else if (line.startsWith("  <narrow2 r:resource=\"")) {
				start="  <narrow2 r:resource=\"";
				priority = 2;
			} else {
				System.out.println(line);
			}
			// TODO
		} else if (line.startsWith("  <d:charset")) {
			// TODO
		/*
		 * Not for structure dump but for content once.
		} else if (line.startsWith("  <link r:resource=\"")) {
		*/
		} else {
			processed=false;
		}
	}
	protected void processCategoryStart(String line) {
		processed=true;
		String Topic=null;
		String[] tokens = null;
		tokens = line.split("<Topic r:id=\"");
		if (tokens.length==2) {
			tokens = tokens[1].split("\">");
			if (tokens.length==1) {
				Topic=tokens[0];
				processingCategory=true;
				processingAlias=false;
				processingCategoryDescription=false;
				this.categoryDescription=null;
				this.categoryRow = new uODPCategoryRow();
				this.categoryRow.Topic = Topic;
			}
		} else {
			processed=false;
		}
	}
	protected void processAlias(String line) {
		processed=true;
		if (line.startsWith("  <d:Title>")) {
			String Title=null;
			String[] tokens = null;
			tokens = line.split("  <d:Title>");
			if (tokens.length==2) {
				tokens = tokens[1].split("</d:Title>");
				if (tokens.length==1) {
					Title=tokens[0];
					this.aliasRow.title = Title;
				}
			}
		} else if (line.startsWith("  <Target r:resource=\"")) {
			// Do nothing.
			// FIXME ?
		} else if (line.startsWith("</Alias>")) {
			processingAlias=false;
			if (!debug) {
				this.aliasRow.store(con);
			}
		} else {
			processed=false;
		}
	}
	protected void processAliasStart(String line) {
		processed=true;
		String Alias=null;
		String Target=null;
		String[] tokens = null;
		tokens = line.split("<Alias r:id=\"");
		if (tokens.length==2) {
			tokens = tokens[1].split(":");
			if (tokens.length==2) {
				Alias=tokens[0];
				processingAlias=true;
				processingCategory=false;
				this.aliasRow.alias = Alias;
				tokens = tokens[1].split("\">");
				if (tokens.length==1) {
					Target=tokens[0];
					this.aliasRow.target = Target;
				}
			}
		} else {
			processed=false;
		}
	}
	
	protected void process(String line) {
		processed = false;
		if (processingCategory || processingAlias) {
			if (processingCategory) {
				this.processCategory(line);
			} else if (processingAlias) {
				this.processAlias(line);
			}
			if (debug && !processed && line.length()>0) {
				System.out.println("Missed sub line: " + line);
			}
		} else {
			if (!processingAlias) {
				if (line.startsWith("<Alias r:id=\"")) {
					this.processAliasStart(line);
				}
			}
			if (!processingCategory) {
				if (line.startsWith("<Topic r:id=\"")) {
					this.processCategoryStart(line);
				}
			} 
			if (debug && !processed && line.length()>0) {
				System.out.println("Missed main line: " + line);
			}
		}
	}
}
