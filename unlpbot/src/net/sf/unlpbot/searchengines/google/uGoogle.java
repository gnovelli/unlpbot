/**
 *
 * Projec name:
 *	unlpbot																				
 * Module name:
 *	unlpbot
 * Package name:
 *	net.sf.unlpbot.searchengines.google
 * File name:
 *	uGoogle.java
 * Created on:
 *	5-dic-2004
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
 * Such project is owned, as date 5-dic-2004, by:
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
 * Details about project as date 5-dic-2004:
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

package net.sf.unlpbot.searchengines.google;

import net.sf.unlpbot.net.*;
import net.sf.unlpbot.searchengines.*;

import com.meterware.httpunit.*;

/**
 * uNLPBot: Unintelligent Natural Language Processing chatter BOT<p>												
 * Copyright (C) 2004. All rights reserved.<p>
 * Use is subject to license terms.<p>																							
 * Initial developer(s):	gni.<p>		
 * @author gni at users.sourceforge.net<p>
 */
public class uGoogle extends uSearchEngine {
	public uWebLinkVector wlv = null;
	public uGoogle() {
		this.query = "";
		this.maxresults = 10;
		this.language = "en";
		this.type = "Web";
		this.safe = 1;
		this.enginename = "Google";
		this.engineurl = "http://www.google.com/";
		this.useragent = "User-Agent: Mozilla/5.0 (Windows; U; Windows NT 5.1; rv:1.7.5) Gecko/20041110 Firefox/1.0";
	}
	public uGoogle(String query) {
		this.query = query;
		this.maxresults = 10;
		this.language = "en";
		this.type = "Web";
		this.safe = 1;
		this.enginename = "Google";
		this.engineurl = "http://www.google.com/";
		this.useragent = "User-Agent: Mozilla/5.0 (Windows; U; Windows NT 5.1; rv:1.7.5) Gecko/20041110 Firefox/1.0";
	}
	public uGoogle(String query, int num) {
		this(query);
		this.maxresults = num;
	}
	protected void setQuery(String query) {
		this.query = query;
	}
	protected void setMaxresults(int num) {
		this.maxresults = num;
	}
	public uWebLinkVector search() {
	    uWebLinkVector wlv = null;
	    WebConversation wc = new WebConversation();
	    ClientProperties cp = wc.getClientProperties();
	    cp.setUserAgent(this.useragent);
	    try {
	      String url = this.makeURL();
	      WebResponse wr = wc.getResponse(url);
	      WebLink[] weblinks = wr.getLinks();
	      int nwl = weblinks.length;
	      wlv = new uWebLinkVector();
	      for (int i=0;i<nwl;i++) {
	      	wlv.addElement(weblinks[i]);
	      }
	    } catch (Exception e) {}
		return wlv;
	}
	
	public void doSearch() {
		this.wlv = this.search();
	}
	protected String makeURL() {
		String url = "";
		url = url + this.engineurl;
		url = url + "search?hl=";
		url = url + this.language;
		url = url + "&lr=";
		if (this.safe!=0) {
			url = url + "&safe=";
			if (this.safe==1) {
				url = url + "active";
			} else {
				url = url + "off";
			}
		}
		if (this.type.compareToIgnoreCase("Web")==0) {
			url = url + "&output=search";
		}
		url = url + "&num=";
		url = url + this.maxresults;
		
		url = url + "&q=";
		url = url + this.query;
		return url;
	}
	
}
