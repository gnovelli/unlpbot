-- phpMyAdmin SQL Dump
-- version 2.6.0-pl1
-- http://www.phpmyadmin.net
-- 
-- Host: localhost
-- Generato il: 04 Dic, 2004 at 11:04 PM
-- Versione MySQL: 4.0.21
-- Versione PHP: 5.0.2
-- 
-- Database: `unlpbot`
-- 

-- --------------------------------------------------------

-- 
-- Struttura della tabella `botchans`
-- 

CREATE TABLE `botchans` (
  `botid` int(11) NOT NULL default '0',
  `chan` varchar(255) NOT NULL default '',
  `key` varchar(255) NOT NULL default '',
  PRIMARY KEY  (`botid`,`chan`)
) TYPE=MyISAM COMMENT='List of channels where a bot should stay.';

-- --------------------------------------------------------

-- 
-- Struttura della tabella `botchats`
-- 

CREATE TABLE `botchats` (
  `id` int(11) NOT NULL auto_increment,
  `botid` int(11) NOT NULL default '0',
  `nickname` varchar(32) NOT NULL default '',
  `ident` varchar(32) NOT NULL default '',
  `hostname` varchar(255) NOT NULL default '',
  `instant` timestamp(14) NOT NULL,
  PRIMARY KEY  (`id`)
) TYPE=MyISAM AUTO_INCREMENT=1 ;

-- --------------------------------------------------------

-- 
-- Struttura della tabella `botconf`
-- 

CREATE TABLE `botconf` (
  `id` int(11) NOT NULL default '0',
  `confname` varchar(255) NOT NULL default '',
  `language` varchar(32) NOT NULL default '',
  `nickname` varchar(32) NOT NULL default '',
  `ident` varchar(32) NOT NULL default '',
  `realname` varchar(64) NOT NULL default '',
  `version` varchar(128) NOT NULL default '',
  `finger` varchar(128) NOT NULL default '',
  `server` varchar(128) NOT NULL default '',
  `port` int(11) NOT NULL default '0',
  PRIMARY KEY  (`confname`)
) TYPE=MyISAM COMMENT='Bots Clients Configuration';

-- --------------------------------------------------------

-- 
-- Struttura della tabella `botlogs`
-- 

CREATE TABLE `botlogs` (
  `id` int(11) NOT NULL auto_increment,
  `botid` int(11) NOT NULL default '0',
  `chan` varchar(255) NOT NULL default '',
  `actor` varchar(32) NOT NULL default '',
  `actorident` varchar(32) NOT NULL default '',
  `actorhostname` varchar(255) NOT NULL default '',
  `instant` timestamp(14) NOT NULL,
  `action` varchar(32) NOT NULL default '',
  `content` text NOT NULL,
  `reason` varchar(255) NOT NULL default '',
  `topicdate` int(11) NOT NULL default '0',
  `topicchanged` tinyint(4) NOT NULL default '0',
  `chatid` int(11) NOT NULL default '0',
  PRIMARY KEY  (`id`)
) TYPE=MyISAM AUTO_INCREMENT=34 ;

-- --------------------------------------------------------

-- 
-- Struttura della tabella `bottransfers`
-- 

CREATE TABLE `bottransfers` (
  `id` int(11) NOT NULL auto_increment,
  `botid` int(11) NOT NULL default '0',
  `actor` varchar(32) NOT NULL default '',
  `actorident` varchar(32) NOT NULL default '',
  `actorhostname` varchar(32) NOT NULL default '',
  `instant` timestamp(14) NOT NULL,
  `filename` varchar(255) NOT NULL default '',
  `filesize` int(11) NOT NULL default '0',
  PRIMARY KEY  (`id`)
) TYPE=MyISAM AUTO_INCREMENT=1 ;

-- --------------------------------------------------------

-- 
-- Struttura della tabella `sedges`
-- 

CREATE TABLE `sedges` (
  `id` int(11) NOT NULL auto_increment,
  `botid` int(11) NOT NULL default '0',
  `fromid` int(11) NOT NULL default '0',
  `toid` int(11) NOT NULL default '0',
  `quantity` int(11) NOT NULL default '0',
  PRIMARY KEY  (`id`),
  UNIQUE KEY `fromid` (`fromid`,`toid`)
) TYPE=MyISAM COMMENT='Edges between words' AUTO_INCREMENT=9 ;

-- --------------------------------------------------------

-- 
-- Struttura della tabella `stems`
-- 

CREATE TABLE `stems` (
  `id` int(11) NOT NULL auto_increment,
  `botid` int(11) NOT NULL default '0',
  `stem` varchar(255) NOT NULL default '',
  `quantity` int(11) NOT NULL default '0',
  `start` int(11) NOT NULL default '0',
  `end` int(11) NOT NULL default '0',
  PRIMARY KEY  (`id`),
  UNIQUE KEY `stem` (`stem`,`botid`)
) TYPE=MyISAM AUTO_INCREMENT=9 ;

-- --------------------------------------------------------

-- 
-- Struttura della tabella `wedges`
-- 

CREATE TABLE `wedges` (
  `id` int(11) NOT NULL auto_increment,
  `botid` int(11) NOT NULL default '0',
  `fromid` int(11) NOT NULL default '0',
  `toid` int(11) NOT NULL default '0',
  `quantity` int(11) NOT NULL default '0',
  PRIMARY KEY  (`id`),
  UNIQUE KEY `fromid` (`fromid`,`toid`)
) TYPE=MyISAM COMMENT='Edges between words' AUTO_INCREMENT=9 ;

-- --------------------------------------------------------

-- 
-- Struttura della tabella `words`
-- 

CREATE TABLE `words` (
  `id` int(11) NOT NULL auto_increment,
  `botid` int(11) NOT NULL default '0',
  `word` varchar(255) NOT NULL default '',
  `quantity` int(11) NOT NULL default '0',
  `start` int(11) NOT NULL default '0',
  `end` int(11) NOT NULL default '0',
  PRIMARY KEY  (`id`),
  UNIQUE KEY `word` (`word`,`botid`)
) TYPE=MyISAM AUTO_INCREMENT=9 ;
