/**
 *
 * Projec name:
 *	unlpbot																				
 * Module name:
 *	unlpbot
 * Package name:
 *	net.sf.unlpbot.irc.base
 * File name:
 *	uNLPBot.java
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

import org.jibble.pircbot.*;

import java.util.*;

import net.sf.unlpbot.scheme.*;
import net.sf.unlpbot.searchengines.google.uGoogleWhatIs;
import gnu.mapping.*;

/**
 * uNLPBot: Unintelligent Natural Language Processing chatter BOT<p>												
 * Copyright (C) 2004. All rights reserved.<p>
 * Use is subject to license terms.<p>																							
 * Initial developer(s):	gni.<p>		
 * @author gni at users.sourceforge.net<p>
 */

public class uNLPBot extends PircBot {
    public int id;
    public String language;
    public Set channels;
    public Set chatThreads;
    public uNLPBotLog log;
    /**
     *  Variable used by test function eval (scheme interpreter sitting on an IRC channel).
     */
    public uNLPBotScheme scheme; 
    
    public uNLPBot(uNLPBotConf conf) {
		this.id=conf.id;
		this.language=conf.language;
        this.setNick(conf.nickname);
        this.setLogin(conf.ident);
        this.setName(conf.realname);
        this.setVersion(conf.version);
        this.setFinger(conf.finger);
        this.setServer(conf.server);
        this.setPort(conf.port);
        this.channels = conf.channels;
        this.chatThreads = new HashSet();
        this.log = new uNLPBotLog(this.id,this);
        this.scheme = new uNLPBotScheme("" + conf.id);
    }
	
	protected void onDisconnect() {
		try {
		this.reconnect();
		} catch (Exception e) {}
	}
    public void connect() {
    	try {
    	super.connect();
    	} catch (Exception e) {}
    	while (!this.isConnected()) {
    		try {
    			Thread.sleep(1000);
    		} catch (Exception e) {}
    	}
//  	Iterating over the elements in the set
        Iterator it = this.channels.iterator();
        while (it.hasNext()) {
            // Get element
            String channel = (String) it.next();
            this.joinChannel(channel);
        }    	
    }
    private String whatis(String message) {
    	String result=null;
    	if (message.toLowerCase().startsWith("!whatis")) {
      	  	String expression = null;
      	  	String what = message.substring(8);
      	  	boolean found=false;
      	  	int num=10;
			uGoogleWhatIs whatis = new uGoogleWhatIs(what,num);
			whatis.doSearch();
			for (int i=0;i<num && !found;i++) {
				Vector v = whatis.getDefinitions(i);
				if (v!=null) {
				  int n=v.size();
					  for (int j=0;j<n;j++) {
					  	result=v.elementAt(j).toString();
					  	found=true;
						break;
					  }
				}
				if (found) {
					break;
				}
			}
    	}
    	return result;
    }
    
    /**
     * This function gives a simple but fully working scheme interpreter on channel.
     * Environment is shared by all users and for a whole bot session.
     * @param channel 
     * @param message
     */
    private void eval(String channel, String message) {
    	if (message.toLowerCase().startsWith("!eval")) {
      	  String expression = null;
      	  expression = message.substring(6);
      	  Object temp = this.scheme.ueval(expression);
      	  if (temp!=null) {
      	  	String result = temp.toString();
      	  	if (result!=null && result.length()==0) {
  		  		this.sendMessage(channel,"#!void");
  	  		} else {
  		  		this.sendMessage(channel,result);
  	  		}
      	  }
      	} else if (message.toLowerCase().startsWith("!show")) {
      	  String variable = null;
      	  Symbol s = null;
      	  variable = message.substring(6);
      	  SymbolEnumeration se = this.scheme.env.enumerateSymbols();
      	  boolean lookfor = false;
      	  while (se.hasMoreElements()) {
      	  	s = se.nextSymbol();
      	  	String ln = s.getLocalName();
      	  	boolean bln = ln.compareToIgnoreCase(variable)==0;
      	  	if (bln) {
      	  		this.sendMessage(channel,s.getValue().toString());
      	  	}
      	  	lookfor = bln || lookfor;
      	  }
  		  if (!lookfor) {
  		  	this.sendMessage(channel,variable + " is not bound.");
  		  }
      	}
    }
    
    public void onMessage(java.lang.String channel,
				            java.lang.String sender,
				            java.lang.String login,
				            java.lang.String hostname,
				            java.lang.String message) {
    	if ((message.toLowerCase().startsWith("!eval")) || (message.toLowerCase().startsWith("!eval"))) {
    		this.eval(channel,message);
    	} else if (message.startsWith("!whatis")) {
    		String answer = this.whatis(message);
    		if (answer!=null) {
    			this.sendMessage(channel,sender + ": " + answer);
    		}
    	} else {
    		this.log.LogChannelMessage(channel,sender,login,hostname,message);
    	}
    }
    public void onPrivateMessage(java.lang.String sender,
						            java.lang.String login,
						            java.lang.String hostname,
						            java.lang.String message)
    {
    	this.log.LogPrivateMessage(sender,login,hostname,message);
    }
    public void onAction(java.lang.String sender,
			            java.lang.String login,
			            java.lang.String hostname,
			            java.lang.String target,
			            java.lang.String action)
    {
    	if (target.compareToIgnoreCase(this.getNick())==0) {
        	this.log.LogPrivateAction(sender,login,hostname,action);
    	} else {
        	this.log.LogChannelAction(target,sender,login,hostname,action);
    	}
    }
    public void onNotice(java.lang.String sourceNick,
				            java.lang.String sourceLogin,
				            java.lang.String sourceHostname,
				            java.lang.String target,
				            java.lang.String notice) {
    	if (target.compareToIgnoreCase(this.getNick())==0) {
        	this.log.LogPrivateNotice(sourceNick,sourceLogin,sourceHostname,notice);
    	} else {
        	this.log.LogChannelNotice(target,sourceNick,sourceLogin,sourceHostname,notice);
    	}
    }
    public void onJoin(java.lang.String channel,
			            java.lang.String sender,
			            java.lang.String login,
			            java.lang.String hostname) {
    	this.log.LogChannelJoin(channel,sender,login,hostname);
    }
    public void onPart(java.lang.String channel,
			            java.lang.String sender,
			            java.lang.String login,
			            java.lang.String hostname) {
	this.log.LogChannelPart(channel,sender,login,hostname);
	}
    public void onNickChange(java.lang.String oldNick,
				            java.lang.String login,
				            java.lang.String hostname,
				            java.lang.String newNick) {
    this.log.LogNickChange(oldNick,login,hostname,newNick);
    }    
    public void onKick(java.lang.String channel,
			            java.lang.String kickerNick,
			            java.lang.String kickerLogin,
			            java.lang.String kickerHostname,
			            java.lang.String recipientNick,
			            java.lang.String reason) {
    	this.log.LogChannelKick(channel,kickerNick,kickerLogin,kickerHostname,recipientNick,reason);
    }
    public void onQuit(java.lang.String sourceNick,
			            java.lang.String sourceLogin,
			            java.lang.String sourceHostname,
			            java.lang.String reason) {
    	this.log.LogQuit(sourceNick,sourceLogin,sourceHostname,reason);
    }   
    public void onTopic(java.lang.String channel,
				            java.lang.String topic,
				            java.lang.String setBy,
				            long date,
				            boolean changed) {
    	this.log.LogChannelTopic(channel,setBy,topic, date, changed);
    }
    public void onOp(java.lang.String channel,
		            java.lang.String sender,
		            java.lang.String login,
		            java.lang.String hostname,
		            java.lang.String recipient) {
    	this.log.LogChannelOp(channel,sender,login,hostname,recipient);
    }
    public void onDeop(java.lang.String channel,
			            java.lang.String sender,
			            java.lang.String login,
			            java.lang.String hostname,
			            java.lang.String recipient) {
	this.log.LogChannelDeop(channel,sender,login,hostname,recipient);
	}
    public void onVoice(java.lang.String channel,
		            java.lang.String sender,
		            java.lang.String login,
		            java.lang.String hostname,
		            java.lang.String recipient) {
	this.log.LogChannelVoice(channel,sender,login,hostname,recipient);
	}
    public void onDeVoice(java.lang.String channel,
		            java.lang.String sender,
		            java.lang.String login,
		            java.lang.String hostname,
		            java.lang.String recipient) {
	this.log.LogChannelDeVoice(channel,sender,login,hostname,recipient);
	}
    public void onSetChannelKey(java.lang.String channel,
					            java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname,
					            java.lang.String key) {
	this.log.LogSetChannelKey(channel,sender,login,hostname,key);
	}
    public void onRemoveChannelKey(java.lang.String channel,
					            java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname,
					            java.lang.String key) {
	this.log.LogRemoveChannelKey(channel,sender,login,hostname,key);
	}
    public void onSetChannelLimit(java.lang.String channel,
					            java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname,
					            int limit) {
	this.log.LogSetChannelLimit(channel,sender,login,hostname,limit);
	}
    public void onRemoveChannelLimit(java.lang.String channel,
					            java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname) {
	this.log.LogRemoveChannelLimit(channel,sender,login,hostname);
    }
    public void onSetChannelBan(java.lang.String channel,
		            java.lang.String sender,
		            java.lang.String login,
		            java.lang.String hostname,
		            java.lang.String hostmask) {
	this.log.LogSetChannelBan(channel,sender,login,hostname,hostmask);
	}
    public void onRemoveChannelBan(java.lang.String channel,
					            java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname,
					            java.lang.String hostmask) {
	this.log.LogRemoveChannelBan(channel,sender,login,hostname,hostmask);
	}
    public void onSetTopicProtection(java.lang.String channel,
						            java.lang.String sender,
						            java.lang.String login,
						            java.lang.String hostname) {
	this.log.LogSetTopicProtection(channel,sender,login,hostname);
	}
    public void onRemoveTopicProtection(java.lang.String channel,
						            java.lang.String sender,
						            java.lang.String login,
						            java.lang.String hostname) {
	this.log.LogRemoveTopicProtection(channel,sender,login,hostname);
	}
    public void onSetNoExternalMessages(java.lang.String channel,
						            java.lang.String sender,
						            java.lang.String login,
						            java.lang.String hostname) {
	this.log.LogSetNoExternalMessages(channel,sender,login,hostname);
	}
	public void onRemoveNoExternalMessages(java.lang.String channel,
							            java.lang.String sender,
							            java.lang.String login,
							            java.lang.String hostname) {
	this.log.LogRemoveNoExternalMessages(channel,sender,login,hostname);
	}
    public void onSetInviteOnly(java.lang.String channel,
							            java.lang.String sender,
							            java.lang.String login,
							            java.lang.String hostname) {
	this.log.LogSetInviteOnly(channel,sender,login,hostname);
	}
    public void onRemoveInviteOnly(java.lang.String channel,
							            java.lang.String sender,
							            java.lang.String login,
							            java.lang.String hostname) {
	this.log.LogRemoveInviteOnly(channel,sender,login,hostname);
	}

    public void onSetModerated(java.lang.String channel,
					            java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname) {
	this.log.LogSetModerated(channel,sender,login,hostname);
	}
    public void onRemoveModerated(java.lang.String channel,
					            java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname) {
	this.log.LogRemoveModerated(channel,sender,login,hostname);
	}
    public void onSetPrivate(java.lang.String channel,
					            java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname) {
	this.log.LogSetPrivate(channel,sender,login,hostname);
	}
    public void onRemovePrivate(java.lang.String channel,
					            java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname) {
	this.log.LogRemovePrivate(channel,sender,login,hostname);
	}
    public void onSetSecret(java.lang.String channel,
					            java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname) {
	this.log.LogSetSecret(channel,sender,login,hostname);
	}
    public void onRemoveSecret(java.lang.String channel,
					            java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname) {
	this.log.LogRemoveSecret(channel,sender,login,hostname);
	}
    public void onVersion(java.lang.String sender,
            java.lang.String login,
            java.lang.String hostname,
            java.lang.String target) {
    	super.onVersion(sender,login,hostname,target);
    	if (target.compareToIgnoreCase(this.getNick())==0) {
        	this.log.LogPrivateVersion(sender,login,hostname);
    	} else {
        	this.log.LogChannelVersion(target,sender,login,hostname);
    	}
    }    
    public void onPing(java.lang.String sender,
			            java.lang.String login,
			            java.lang.String hostname,
			            java.lang.String target,
						java.lang.String value) {
    	super.onPing(sender,login,hostname,target,value);
    	if (target.compareToIgnoreCase(this.getNick())==0) {
        	this.log.LogPrivatePing(sender,login,hostname,value);
    	} else {
        	this.log.LogChannelPing(target,sender,login,hostname,value);
    	}
    }    
    public void onServerPing(java.lang.String response) {
    	super.onServerPing(response);
    	this.log.LogServerPing(response);
    }    
    public void onTime(java.lang.String sender,
				            java.lang.String login,
				            java.lang.String hostname,
				            java.lang.String target) {
    	super.onTime(sender,login,hostname,target);
    	if (target.compareToIgnoreCase(this.getNick())==0) {
        	this.log.LogPrivateTime(sender,login,hostname);
    	} else {
        	this.log.LogChannelTime(target,sender,login,hostname);
    	}
    }    
    public void onFinger(java.lang.String sender,
			            java.lang.String login,
			            java.lang.String hostname,
			            java.lang.String target) {
	super.onFinger(sender,login,hostname,target);
	if (target.compareToIgnoreCase(this.getNick())==0) {
	this.log.LogPrivateFinger(sender,login,hostname);
	} else {
	this.log.LogChannelFinger(target,sender,login,hostname);
	}
    }    
    public void onUnknown(java.lang.String line) {
    	super.onUnknown(line);
    	this.log.LogUnknown(line);
    } 
    
    public void onIncomingChatRequest(DccChat chat) {
        try {
            // Accept all chat, whoever it's from.
            chat.accept();
        	long chatid = this.log.LogChatAccepted(chat.getNick(),chat.getLogin(),chat.getHostname());
        	if (chatid!=0) {
            uNLPBotChatThread  ct = new uNLPBotChatThread(this,chat,chatid);
            this.chatThreads.add(ct);
            ct.start();
        	} else {
        		chat.close();
        	}
        }
        catch (Exception e) {}
    }
    public void onChatMessage(String sender,
    						  String login,
							  String hostname,
							  String message,
							  long chatid) {
    	this.log.LogChatMessage(sender,login,hostname,message,chatid);
    }
    public void onIncomingFileTransfer(DccFileTransfer transfer) {
    	this.log.LogIncomingFileTransfer(transfer);
    }
}

