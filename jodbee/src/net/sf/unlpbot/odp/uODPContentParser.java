/**
 *
 * Projec name:
 *	unlpbot																				
 * Module name:
 *	odpdp
 * Package name:
 *	net.sf.unlpbot.odp
 * File name:
 *	uODPContentParser.java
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

import net.sf.unlpbot.odp.sql.uODPCategoryRow;
import net.sf.unlpbot.odp.sql.uODPExternalPageRow;

/**
 * uNLPBot: Unintelligent Natural Language Processing chatter BOT<p>												
 * Copyright (C) 2004. All rights reserved.<p>
 * Use is subject to license terms.<p>																							
 * Initial developer(s):	gni.<p>		
 * @author gni at users.sourceforge.net<p>
 */
public class uODPContentParser extends uODPStructureParser {

	protected boolean processingExternalPage = false;
	protected uODPExternalPageRow externalPageRow = null;
	protected boolean processingExternalPageDescription = false;
	protected String externalPageDescription = null;
	
	public uODPContentParser(String path) {
		super(path);
		this.categoryRow = new uODPCategoryRow();

		this.processingExternalPage = false;
		this.externalPageRow = null;
		this.processingExternalPageDescription = false;
		this.externalPageDescription = null;
	}
	public void parse() {
		super.parse();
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
				this.categoryRow.Topic = Topic;
			}
		} else {
			processed=false;
		}
	}
	protected void processCategory(String line) {
		processed=true;
		String[] tokens = null;
		if (line.startsWith("  <catid>")) {
			int catid=0;
			tokens = line.split("  <catid>");
			if (tokens.length==2) {
				tokens = tokens[1].split("</catid>");
				if (tokens.length==1) {
					catid=Integer.parseInt(tokens[0]);
					this.categoryRow.catid = catid;
				}
			}
		} else if (line.startsWith("</Topic>")) {
			processingCategory=false;
		} else if (line.startsWith("  <link r:resource=\"")) {
			// FIXME ?
		} else if (line.startsWith("  <link1 r:resource=\"")) {
			// FIXME ?
		} else if (line.startsWith("  <rss r:resource=\"")) {
			// FIXME ?
		} else if (line.startsWith("  <atom r:resource=\"")) {
			// FIXME ?
		} else if (line.startsWith("  <rss1 r:resource=\"")) {
			// FIXME ?
		} else if (line.startsWith("  <pdf r:resource=\"")) {
			// FIXME ?
		} else if (line.startsWith("  <pdf1 r:resource=\"")) {
			// FIXME ?
		} else {
			processed=false;
		}
	}
	
	protected void processExternalPage(String line) {
		processed=true;
		String[] tokens = null;
		if (line.startsWith("  <d:Title>")) {
			String Title=null;
			tokens = line.split("  <d:Title>");
			if (tokens.length==2) {
				tokens = tokens[1].split("</d:Title>");
				if (tokens.length==1) {
					Title=tokens[0];
					this.externalPageRow.Title = Title;
				}
			}
		} else if (line.startsWith("</ExternalPage>")) {
			processingExternalPage=false;
			if (!debug) {
				this.externalPageRow.store(con);
			}
		} else if (line.startsWith("  <d:Description>")) {
			tokens = line.split("  <d:Description>");
			if (tokens.length==2) {
				if (tokens[1].endsWith("</d:Description>")) {
						tokens = tokens[1].split("</d:Description>");
						if (tokens.length==1) {
							this.externalPageDescription=tokens[0];
						} else {
							this.externalPageDescription="";
						}
						this.externalPageRow.Description = this.externalPageDescription;
				} else {
					processingExternalPageDescription=true;
					this.externalPageDescription=tokens[1];
				}
			}
		} else if (line.endsWith("  </d:Description>")) {
			tokens = line.split("  </d:Description>");
			if (tokens.length==2) {
				this.externalPageDescription= this.externalPageDescription + tokens[0];
			}
			processingExternalPageDescription=false;
			this.externalPageRow.Description = this.externalPageDescription;
		} else if (this.processingExternalPageDescription) {
			this.externalPageDescription = this.externalPageDescription + line;
		} else if (line.startsWith("  <topic>")) {
			// TODO
		} else if (line.startsWith("  <priority>")) {
			int priority=0;
			tokens = line.split("  <priority>");
			if (tokens.length==2) {
				tokens = tokens[1].split("</priority>");
				if (tokens.length==1) {
					priority=Integer.parseInt(tokens[0]);
					this.externalPageRow.priority = priority;
				}
			}
		}else if (line.startsWith("  <mediadate>")) {
			String mediadate=null;
			tokens = line.split("  <mediadate>");
			if (tokens.length==2) {
				tokens = tokens[1].split("</mediadate>");
				if (tokens.length==1) {
					mediadate=tokens[0];
					this.externalPageRow.mediadate = mediadate;
				}
			}
		}else if (line.startsWith("  <type>")) {
			String type=null;
			tokens = line.split("  <type>");
			if (tokens.length==2) {
				tokens = tokens[1].split("</type>");
				if (tokens.length==1) {
					type=tokens[0];
					this.externalPageRow.type = type;
				}
			}
		} else {
			processed=false;
		}
	}
	protected void processExternalPageStart(String line) {
		processed=true;
		String about=null;
		String[] tokens = null;
		tokens = line.split("<ExternalPage about=\"");
		if (tokens.length==2) {
			tokens = tokens[1].split("\">");
			if (tokens.length==1) {
				about=tokens[0];
				this.externalPageRow = new uODPExternalPageRow();
				this.externalPageRow.catid = this.categoryRow.catid;
				this.externalPageRow.link = about;
				this.processingExternalPage = true;
			} else {
				this.externalPageRow = new uODPExternalPageRow();
				this.externalPageRow.link = "";
				this.processingExternalPage = true;
			}
		} else {
			processed=false;
		}
	}
	protected void process(String line) {
		processed = false;
		if (processingCategory || processingExternalPage) {
			if (processingCategory) {
				this.processCategory(line);
			} else if (processingExternalPage) {
				this.processExternalPage(line);
			}
			if (debug && !processed && line.length()>0) {
				System.out.println("Missed sub line: " + line);
			}
		} else {
			if (!processingExternalPage) {
				if (line.startsWith("<ExternalPage about=\"")) {
					this.processExternalPageStart(line);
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
