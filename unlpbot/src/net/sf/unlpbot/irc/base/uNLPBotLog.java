/**
 *
 * Projec name:
 *	unlpbot																				
 * Module name:
 *	unlpbot
 * Package name:
 *	net.sf.unlpbot.irc.base
 * File name:
 *	uNLPBotLog.java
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
import java.sql.SQLException;
import com.mysql.jdbc.Statement;

import org.jibble.pircbot.DccFileTransfer;

/**
 * uNLPBot: Unintelligent Natural Language Processing chatter BOT<p>												
 * Copyright (C) 2004. All rights reserved.<p>
 * Use is subject to license terms.<p>																							
 * Initial developer(s):	gni.<p>		
 * @author gni at users.sourceforge.net<p>
 */


public class uNLPBotLog {
      private Connection con;
      private int id;
      private uNLPBot bot;
	  public uNLPBotLog(int id, uNLPBot bot) {
	    try {
	      Class.forName("com.mysql.jdbc.Driver");
	    } 
	    catch (ClassNotFoundException e) {
	      System.out.println("Exception: Cannot Load JDBC Driver");
	      return;
	    }
	  
	    try {
	      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	      this.id = id;
	      this.bot = bot;
	    }
	    catch (SQLException e) {
	      System.out.println("SQL Exception: " + e.getMessage());
	      e.printStackTrace(System.out);
	    } 
	  } 
	  public int LogChannelMessage(java.lang.String channel,
						            java.lang.String sender,
						            java.lang.String login,
						            java.lang.String hostname,
						            java.lang.String message) {
 	  	  int result=0;
 	  	  try {
 	  	  if (this.con.isClosed()) {
 		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
 	  	  }
	      Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	      result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	              "VALUES (\n" +
	              "'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','pubmsg','"+message+"'\n" +
	              ");");
	      stmt.close();
 	  	  } catch (Exception e) {
 	  	  	result=0;
 	  	  }
 	  	  uNLPBotHeap lbh = new uNLPBotHeap(this.bot.language,this.id);
 	  	  lbh.MakeWordsAndStems(message.toLowerCase(),this.con);
 	  	  lbh.MakeEdges(message,this.con);
	  	  return result;
	  }
	  public int LogPrivateMessage( java.lang.String sender,
						            java.lang.String login,
						            java.lang.String hostname,
						            java.lang.String message) {
		int result=0;
		try {
	 	  	  if (this.con.isClosed()) {
	 		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	 	  	  }
		Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
		result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
		"VALUES (\n" +
		"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"','prvmsg','"+message+"'\n" +
		");");
		stmt.close();
		} catch (Exception e) {
		result=0;
		}
		return result;
		}
	  public int LogChannelAction(java.lang.String channel,
						            java.lang.String sender,
						            java.lang.String login,
						            java.lang.String hostname,
						            java.lang.String message) {
		int result=0;
		try {
	 	  	  if (this.con.isClosed()) {
	 		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	 	  	  }
		Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
		result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
		"VALUES (\n" +
		"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','pubact','"+message+"'\n" +
		");");
		stmt.close();
		} catch (Exception e) {
		result=0;
		}
		return result;
	  }
  public int LogPrivateAction( java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname,
					            java.lang.String message) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"','prvact','"+message+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
  public int LogChannelNotice(java.lang.String channel,
						        java.lang.String sender,
						        java.lang.String login,
						        java.lang.String hostname,
						        java.lang.String message) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','pubnot','"+message+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
  public int LogPrivateNotice( java.lang.String sender,
						        java.lang.String login,
						        java.lang.String hostname,
						        java.lang.String message) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"','prvnot','"+message+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
  public int LogChannelJoin(java.lang.String channel,
	        java.lang.String sender,
	        java.lang.String login,
	        java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','join'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
  public int LogChannelPart(java.lang.String channel,
					        java.lang.String sender,
					        java.lang.String login,
					        java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','part'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
  public int LogNickChange( java.lang.String sender,
						        java.lang.String login,
						        java.lang.String hostname,
						        java.lang.String newnick) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"','nikchg','"+newnick+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}

  public int LogChannelKick(java.lang.String channel,
						        java.lang.String sender,
						        java.lang.String login,
						        java.lang.String hostname,
						        java.lang.String victim,
								java.lang.String reason) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`, `reason` )\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','kick','"+victim+"','"+reason+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
  public int LogQuit( java.lang.String sender,
						        java.lang.String login,
						        java.lang.String hostname,
						        java.lang.String reason) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `actor` , `actorident` , `actorhostname`, `action` , `reason`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"','quit','"+reason+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}
  public int LogChannelTopic(java.lang.String channel,
					        java.lang.String sender,
							java.lang.String topic,
							long date,
							boolean changed) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `action` , `content`, `topicdate` , `topicchanged` )\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', 'topic','"+topic+"','"+date+"','"+changed+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

  public int LogChannelOp(java.lang.String channel,
						        java.lang.String sender,
						        java.lang.String login,
						        java.lang.String hostname,
						        java.lang.String recipient) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','op','"+recipient+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

  public int LogChannelDeop(java.lang.String channel,
				        java.lang.String sender,
				        java.lang.String login,
				        java.lang.String hostname,
				        java.lang.String recipient) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','deop','"+recipient+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
  
  public int LogChannelVoice(java.lang.String channel,
					        java.lang.String sender,
					        java.lang.String login,
					        java.lang.String hostname,
					        java.lang.String recipient) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','voice','"+recipient+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}

public int LogChannelDeVoice(java.lang.String channel,
							java.lang.String sender,
							java.lang.String login,
							java.lang.String hostname,
							java.lang.String recipient) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','devoice','"+recipient+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
	public int LogSetChannelKey(java.lang.String channel,
							java.lang.String sender,
							java.lang.String login,
							java.lang.String hostname,
							java.lang.String key) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','setkey','"+key+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

	public int LogRemoveChannelKey(java.lang.String channel,
								java.lang.String sender,
								java.lang.String login,
								java.lang.String hostname,
								java.lang.String key) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','delkey','"+key+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}
	public int LogSetChannelLimit(java.lang.String channel,
							java.lang.String sender,
							java.lang.String login,
							java.lang.String hostname,
							int limit) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','setlim','"+limit+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}
	
	public int LogRemoveChannelLimit(java.lang.String channel,
									java.lang.String sender,
									java.lang.String login,
									java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','dellim'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

	  public int LogSetChannelBan(java.lang.String channel,
					        java.lang.String sender,
					        java.lang.String login,
					        java.lang.String hostname,
					        java.lang.String hostmask) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','setban','"+hostmask+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

	  public int LogRemoveChannelBan(java.lang.String channel,
							        java.lang.String sender,
							        java.lang.String login,
							        java.lang.String hostname,
							        java.lang.String hostmask) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action` , `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','delban','"+hostmask+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

	  
	public int LogSetTopicProtection(java.lang.String channel,
									java.lang.String sender,
									java.lang.String login,
									java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','protop'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}

	public int LogRemoveTopicProtection(java.lang.String channel,
									java.lang.String sender,
									java.lang.String login,
									java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','unptop'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

	
	public int LogSetNoExternalMessages(java.lang.String channel,
									java.lang.String sender,
									java.lang.String login,
									java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','pronem'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}

	public int LogRemoveNoExternalMessages(java.lang.String channel,
										java.lang.String sender,
										java.lang.String login,
										java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','unpnem'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

	public int LogSetInviteOnly(java.lang.String channel,
										java.lang.String sender,
										java.lang.String login,
										java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','proinv'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

	public int LogRemoveInviteOnly(java.lang.String channel,
										java.lang.String sender,
										java.lang.String login,
										java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','unpinv'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}
	
	public int LogSetModerated(java.lang.String channel,
								java.lang.String sender,
								java.lang.String login,
								java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','promod'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}

	public int LogRemoveModerated(java.lang.String channel,
								java.lang.String sender,
								java.lang.String login,
								java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','unpmod'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}
	  
	public int LogSetPrivate(java.lang.String channel,
								java.lang.String sender,
								java.lang.String login,
								java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','propri'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}

	public int LogRemovePrivate(java.lang.String channel,
								java.lang.String sender,
								java.lang.String login,
								java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','unppri'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

	public int LogSetSecret(java.lang.String channel,
							java.lang.String sender,
							java.lang.String login,
							java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','prosec'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}

	public int LogRemoveSecret(java.lang.String channel,
								java.lang.String sender,
								java.lang.String login,
								java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','unpsec'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}
	public int LogChannelVersion(java.lang.String channel,
								java.lang.String sender,
								java.lang.String login,
								java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','pubver'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}
	public int LogPrivateVersion(java.lang.String sender,
								java.lang.String login,
								java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"','prvver'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

	public int LogChannelPing(java.lang.String channel,
								java.lang.String sender,
								java.lang.String login,
								java.lang.String hostname,
								java.lang.String value) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`, `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','pubpng','"+value+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
	public int LogPrivatePing(java.lang.String sender,
							java.lang.String login,
							java.lang.String hostname,
							java.lang.String value) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `actor` , `actorident` , `actorhostname`, `action`, `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"','prvpng','"+value+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}
	public int LogServerPing(java.lang.String response) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `action`, `content`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', 'srvpng','"+response+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

	public int LogChannelTime(java.lang.String channel,
								java.lang.String sender,
								java.lang.String login,
								java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','pubtim'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
	public int LogPrivateTime(java.lang.String sender,
								java.lang.String login,
								java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"','prvtim'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}
	
	public int LogChannelFinger(java.lang.String channel,
							java.lang.String sender,
							java.lang.String login,
							java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `chan` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+channel+"', '"+sender+"', '"+login+"', '"+hostname+"','pubfng'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
	public int LogPrivateFinger(java.lang.String sender,
								java.lang.String login,
								java.lang.String hostname) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `actor` , `actorident` , `actorhostname`, `action`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"','prvfng'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
}

	
	public int LogUnknown(java.lang.String line) {
		int result=0;
		try {
	 	  	  if (this.con.isClosed()) {
	 		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	 	  	  }
		Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
		result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `action`, `content`)\n" +
		"VALUES (\n" +
		"'"+this.id+"', 'unknown','"+line+"'\n" +
		");");
		stmt.close();
		} catch (Exception e) {
		result=0;
		}
		return result;
	}
	  public int LogChatMessage( java.lang.String sender,
						            java.lang.String login,
						            java.lang.String hostname,
						            java.lang.String message,
									long chatid) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `actor` , `actorident` , `actorhostname`, `action` , `content`, `chatid`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"','chtmsg','"+message+"','"+chatid+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
    public long LogChatAccepted( java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname) {
	long result=0;
	long lastid=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
		com.mysql.jdbc.Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
		result = stmt.executeUpdate("INSERT INTO `botchats` ( `botid` , `nickname` , `ident` , `hostname`)\n" +
		"VALUES (\n" +
		"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"'\n" +
		");");
		lastid = stmt.getLastInsertID();
		stmt.close();
		} catch (Exception e) {
		result=0;
		}
	try {
	com.mysql.jdbc.Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `actor` , `actorident` , `actorhostname`, `action`, `chatid`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"','chatopen', '"+lastid+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	if (result!=0) {
		result=lastid;
	}
	return result;
}

	  public int LogChatClosed( java.lang.String sender,
					            java.lang.String login,
					            java.lang.String hostname,
								long chatid) {
	int result=0;
	try {
	  	  if (this.con.isClosed()) {
		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	  	  }
	com.mysql.jdbc.Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	result = stmt.executeUpdate("INSERT INTO `botlogs` ( `botid` , `actor` , `actorident` , `actorhostname`, `action`, `chatid`)\n" +
	"VALUES (\n" +
	"'"+this.id+"', '"+sender+"', '"+login+"', '"+hostname+"','chatclose', '"+chatid+"'\n" +
	");");
	stmt.close();
	} catch (Exception e) {
	result=0;
	}
	return result;
	}
	  
	    public int LogIncomingFileTransfer(DccFileTransfer transfer) {
	    	int result=0;
	    	try {
	    	  	  if (this.con.isClosed()) {
	    		      this.con = DriverManager.getConnection("jdbc:mysql://"+uNLPBotGlobal.sqlhost+"/" +uNLPBotGlobal.sqldb+"?user="+uNLPBotGlobal.sqluser+"&password="+uNLPBotGlobal.sqlpass);
	    	  	  }
	    	Statement stmt = (com.mysql.jdbc.Statement) this.con.createStatement();
	    	result = stmt.executeUpdate("INSERT INTO `bottransfers` ( `botid` , `actor` , `actorident` , `actorhostname`, `filename`, `filesize`)\n" +
	    	"VALUES (\n" +
	    	"'"+this.id+"', '"+transfer.getNick()+"', '"+transfer.getLogin()+"', '"+transfer.getHostname()+"','"+transfer.getFile().getName()+"','"+transfer.getSize()+"'\n" +
	    	");");
	    	stmt.close();
	    	} catch (Exception e) {
	    	result=0;
	    	}
	    	return result;
	    	}

	    public void Close() {
	  	try {
	      this.con.close();
	  	} catch (Exception e) {}
	  }
}
