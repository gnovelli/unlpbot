/**
 *
 * Projec name:
 *	unlpbot																				
 * Module name:
 *	unlpbot
 * Package name:
 *	net.sf.unlpbot.irc.base
 * File name:
 *	uNLPBotChatThread.java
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

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InterruptedIOException;

import org.jibble.pircbot.*;

/**
 * uNLPBot: Unintelligent Natural Language Processing chatter BOT<p>												
 * Copyright (C) 2004. All rights reserved.<p>
 * Use is subject to license terms.<p>																							
 * Initial developer(s):	gni.<p>		
 * @author gni at users.sourceforge.net<p>
 */

public class uNLPBotChatThread extends Thread {
	private uNLPBot bot=null;
	private DccChat chat=null;
    private BufferedReader reader = null;
    private BufferedWriter writer = null;
    private boolean isConnected = true;
    private boolean disposed = false;
    private long chatid=0;
    
    public static final int MAX_LINE_LENGTH = 512;
    uNLPBotChatThread(uNLPBot bot, DccChat chat, long chatid) {
        this.bot = bot;
        this.chat = chat;
        this.chatid = chatid;
        this.reader = chat.getBufferedReader();
        this.writer = chat.getBufferedWriter();
        this.setName(this.getClass() + "-Thread");
    }
    boolean isConnected() {
        return this.isConnected;
    }
    
    public void run() {
        try {
            boolean running = true;
            while (running) {
                try {
                    String line = null;
                    while ((line = this.reader.readLine()) != null) {
                        try {
                            this.bot.onChatMessage(this.chat.getNick(),
                            					   this.chat.getLogin(),
												   this.chat.getHostname(),
												   line,
												   this.chatid);
                        }
                        catch (Throwable t) {
                            this.bot.log("*** Uncatched error in chat reading cycle.");        
                        }
                    }
                    if (line == null) {
                        // The server must have disconnected us.
                        running = false;
                    }
                }
                catch (InterruptedIOException iioe) {
                }
            }
        }
        catch (Exception e) {
            // Do nothing.
        }
        
        // If we reach this point, then we must have disconnected.
        try {
            this.chat.close();
            this.bot.log.LogChatClosed(chat.getNick(),chat.getLogin(),chat.getHostname(),this.chatid);
        }
        catch (Exception e) {
            // Just assume the chat was already closed.
        }

        if (!this.disposed) {
            this.bot.log("*** Chat disconnected.");        
            this.isConnected = false;
        }
    }
    
    
    /**
     * Closes the chat.
     */
    public void dispose () {
        try {
            this.disposed = true;
            this.chat.close();
            this.bot.log.LogChatClosed(chat.getNick(),chat.getLogin(),chat.getHostname(),this.chatid);
        }
        catch (Exception e) {
            // Do nothing.
        }
    }
}

