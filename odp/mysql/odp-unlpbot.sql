-- phpMyAdmin SQL Dump
-- version 2.6.0-pl1
-- http://www.phpmyadmin.net
-- 
-- Host: localhost
-- Generato il: 07 Dic, 2004 at 07:29 PM
-- Versione MySQL: 4.0.21
-- Versione PHP: 5.0.2
-- 
-- Database: `unlpbot`
-- 

-- --------------------------------------------------------

-- 
-- Struttura della tabella `odp_aliases`
-- 

CREATE TABLE `odp_aliases` (
  `Alias` varchar(255) NOT NULL default '',
  `Title` varchar(255) NOT NULL default '',
  `Target` varchar(255) NOT NULL default '',
  `priority` int(11) NOT NULL default '0',
  PRIMARY KEY  (`Alias`)
) TYPE=MyISAM COMMENT='List of Aliases for ODP Categories';

-- 
-- Dump dei dati per la tabella `odp_aliases`
-- 


-- --------------------------------------------------------

-- 
-- Struttura della tabella `odp_categories`
-- 

CREATE TABLE `odp_categories` (
  `Topic` varchar(255) NOT NULL default '',
  `catid` int(11) NOT NULL default '0',
  `aolsearch` varchar(255) NOT NULL default '',
  `dispname` varchar(255) NOT NULL default '',
  `Title` varchar(255) NOT NULL default '',
  `Description` text NOT NULL,
  `lastUpdate` varchar(255) NOT NULL default '',
  `fatherid` int(11) NOT NULL default '0',
  `priority` int(11) NOT NULL default '0',
  PRIMARY KEY  (`catid`)
) TYPE=MyISAM COMMENT='List of ODP categories';

-- 
-- Dump dei dati per la tabella `odp_categories`
-- 


-- --------------------------------------------------------

-- 
-- Struttura della tabella `odp_editors`
-- 

CREATE TABLE `odp_editors` (
  `editor` varchar(255) NOT NULL default '',
  `catid` int(255) NOT NULL default '0',
  PRIMARY KEY  (`editor`,`catid`)
) TYPE=MyISAM COMMENT='Lisf of editors for ODP categories';

-- 
-- Dump dei dati per la tabella `odp_editors`
-- 


-- --------------------------------------------------------

-- 
-- Struttura della tabella `odp_externalpages`
-- 

CREATE TABLE `odp_externalpages` (
  `id` int(11) NOT NULL auto_increment,
  `link` varchar(255) NOT NULL default '',
  `Title` varchar(255) NOT NULL default '',
  `Description` text NOT NULL,
  `catid` int(11) NOT NULL default '0',
  `priority` int(11) NOT NULL default '0',
  `mediadate` varchar(255) NOT NULL default '',
  PRIMARY KEY  (`id`)
) TYPE=MyISAM COMMENT='List of external pages for ODP categories.' AUTO_INCREMENT=1 ;

-- 
-- Dump dei dati per la tabella `odp_externalpages`
-- 


-- --------------------------------------------------------

-- 
-- Struttura della tabella `odp_languages`
-- 

CREATE TABLE `odp_languages` (
  `id` int(11) NOT NULL auto_increment,
  `language` varchar(255) NOT NULL default '',
  `resource` varchar(255) NOT NULL default '',
  `catid` int(11) NOT NULL default '0',
  PRIMARY KEY  (`id`)
) TYPE=MyISAM COMMENT='List of categories in other languages for ODP categories' AUTO_INCREMENT=1 ;

-- 
-- Dump dei dati per la tabella `odp_languages`
-- 


-- --------------------------------------------------------

-- 
-- Struttura della tabella `odp_letterbars`
-- 

CREATE TABLE `odp_letterbars` (
  `letterbar` varchar(255) NOT NULL default '',
  `catid` int(11) NOT NULL default '0',
  PRIMARY KEY  (`letterbar`,`catid`)
) TYPE=MyISAM COMMENT='List of related letterbars for ODP categories';

-- 
-- Dump dei dati per la tabella `odp_letterbars`
-- 


-- --------------------------------------------------------

-- 
-- Struttura della tabella `odp_newsgroups`
-- 

CREATE TABLE `odp_newsgroups` (
  `newsgroup` varchar(255) NOT NULL default '',
  `catid` int(11) NOT NULL default '0',
  PRIMARY KEY  (`newsgroup`,`catid`)
) TYPE=MyISAM COMMENT='List of related newsgroups for ODP categories';

-- 
-- Dump dei dati per la tabella `odp_newsgroups`
-- 


-- --------------------------------------------------------

-- 
-- Struttura della tabella `odp_related`
-- 

CREATE TABLE `odp_related` (
  `id` int(11) NOT NULL auto_increment,
  `resource` varchar(255) NOT NULL default '',
  `catid` int(11) NOT NULL default '0',
  PRIMARY KEY  (`id`)
) TYPE=MyISAM COMMENT='List of related categories for ODP categories.' AUTO_INCREMENT=1 ;

-- 
-- Dump dei dati per la tabella `odp_related`
-- 

