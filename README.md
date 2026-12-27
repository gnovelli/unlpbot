# uNLPBot — Unintelligent NLP chatter Bot

Chatterbot per IRC in Java, scritto fra dicembre 2004 e marzo 2005 e pubblicato
su [SourceForge](https://sourceforge.net/projects/unlpbot/) sotto GPLv2.
Questo repository ne conserva la storia, convertita da CVS a Git.
È un archivio: il codice non è stato aggiornato né ricompilato.

## Moduli

| Cartella | Contenuto |
|---|---|
| `unlpbot/` | il bot: IRC (PircBot), log su MySQL, grafo di parole e radici (Snowball), interprete Scheme (Kawa), `!whatis` via Google |
| `nlp/` | prime grammatiche JavaCC per l'inglese |
| `odp/` | parser dei dump di Open Directory Project (DMOZ) verso MySQL |
| `sharking/` | libreria JADE (agenti) con i suoi esempi |
| `www/` | pagina web del progetto |

## Branch

- `main`: il trunk CVS, più questo README e il [CHANGELOG](CHANGELOG.md), con le
  riflessioni sullo stato del progetto.
- `bugged`: sviluppo parallelo di dicembre 2004, con parti assenti da `main`
  (tagger POS di Stanford, grafo di parole, Wikipedia).
- `jodbee_0_3`: evoluzione di `odp`.
- `originali`: lo zip del CVS e `odpdp-0.2.tar.bz2`, intatti, con SHA-256.
- Gli altri branch e i tag vengono dai tag CVS.

## Note sulla conversione

- Strumento: `cvs-fast-export`, sulla copia scaricata il 27 dicembre 2026.
- L'autore CVS `gni` è diventato Giovanni Novelli, fuso orario Europe/Rome.
- Verificato: tutte le 684 revisioni non cancellate dei file sono presenti;
  `main` coincide con un checkout CVS.
- `.cvsignore` è diventato `.gitignore`; `CVSROOT` è solo in `originali`.
- CVS registra i tag file per file, quindi due branch non coincidono col checkout
  CVS: a `odpdp_0_1` mancano `odp/doc` e `odp/javadoc.xml`; `odpdp_0_2` contiene
  in più altri moduli. Il contenuto corretto è nei tag originali dentro lo zip.
- Sette commit firmati `cvs-fast-export` sono stati creati dal convertitore.
