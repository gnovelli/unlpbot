/**
 *
 * Projec name:
 *	unlpbot																				
 * Module name:
 *	unlpbot
 * Package name:
 *	net.sf.unlpbot.sandbox.demos
 * File name:
 *	SchemeDemo.java
 * Created on:
 *	4-dic-2004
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
 * Such project is owned, as date 4-dic-2004, by:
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
 * Details about project as date 4-dic-2004:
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

package net.sf.unlpbot.sandbox.demos;

import net.sf.unlpbot.scheme.*;
import gnu.mapping.*;
/**
 * uNLPBot: Unintelligent Natural Language Processing chatter BOT<p>												
 * Copyright (C) 2004. All rights reserved.<p>
 * Use is subject to license terms.<p>																							
 * Initial developer(s):	gni.<p>		
 * @author gni at users.sourceforge.net<p>
 */
public class SchemeDemo {
	public static void testMultipleEnvs() {
		uNLPBotScheme uscheme1 = new uNLPBotScheme("s1");
		Environment env1 = uscheme1.env;
		uscheme1.ueval("(define a 2)");
		Symbol s1 = env1.getSymbol("a");
		System.out.println(s1.getLocalName() + " = " + s1.getValue());
		uNLPBotScheme uscheme2 = new uNLPBotScheme("s2");
		Environment env2 = uscheme2.env;
		uscheme2.ueval("(define a 1)");
		Symbol s2 = env2.getSymbol("a");
		System.out.println(s2.getLocalName() + " = " + s2.getValue());
		s1 = env1.getSymbol("a");
		System.out.println(s1.getLocalName() + " = " + s1.getValue());
	}
	public static void testMore() {
		uNLPBotScheme uscheme = new uNLPBotScheme();
		Environment env = uscheme.env;
		Symbol s = null;
		uscheme.ueval("(begin (define a 1) (define b 4) (define c (+ a b)) c)");
		s = env.getSymbol("c");
		System.out.println(s.getLocalName() + " = " + s.getValue());
		uscheme.ueval(" (define some-static" + "\n" + 
						   "(let ((counter 0))" + "\n" +
						     "(lambda (x)" + "\n" +
						        "(set! counter (+ counter x))" + "\n" + 
						        "counter)))" + "\n");
		for (int i=0;i<10;i++) {
		uscheme.ueval("(define c (some-static "+i+"))");
		s = env.getSymbol("c");
		System.out.println(s.getLocalName() + " = " + s.getValue());
		}
	}
	public static void main(String[] args) {
		SchemeDemo.testMultipleEnvs();
		SchemeDemo.testMore();
 	}
}
