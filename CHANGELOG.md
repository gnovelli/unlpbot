# Changelog

Formato ispirato a [Keep a Changelog](https://keepachangelog.com/it/1.1.0/).
Le voci del 2004-2005 sono ricostruite dai messaggi di commit CVS.

## 2026-12-27 — Importazione da SourceForge

### Aggiunto

- Storia CVS convertita in Git, con branch e tag (dettagli nel `README.md`).
- Branch `originali` con gli archivi scaricati da SourceForge, intatti.
- `README.md` e questo changelog.

Il codice del 2004-2005 non è stato modificato.

### Stato del progetto al momento dell'importazione

Valutazione fatta leggendo le parti principali del codice. Il bot non è stato
compilato né eseguito; è stato provato solo il parser dei comparativi.

**Che cosa c'è**

- **Bot IRC** su PircBot, che registra messaggi ed eventi su MySQL.
- **Comandi.** In `main`: `!whatis` (Google) e `!eval` (Scheme, con Kawa).
  In `bugged` anche `!wp` (Wikipedia), `!dict` (protocollo DICT) e
  `!nlpurl`/`!nlpon`/`!nlpoff` (tagger di Stanford), con SISC al posto di Kawa.
- **Grafo delle parole.** Dai messaggi del canale il bot conta parole, radici
  (Snowball) e coppie di parole consecutive: di fatto un modello a bigrammi.
- **Import di DMOZ** (Open Directory Project) in MySQL. In `odp` il parser dei
  contenuti è vuoto; è sviluppato in `jodbee_0_3`.

**Che cosa manca rispetto all'obiettivo**

- L'obiettivo era analizzare un sottoinsieme dell'inglese e rispondere con frasi
  corrette e pertinenti. Non risulta codice che componga frasi: il bot risponde
  ai comandi con testi presi altrove o con risultati calcolati.
- Il grafo viene costruito, ma nessuna risposta lo usa.
- La grammatica dei comparativi è un abbozzo: il parser rifiuta anche una singola
  lettera, perché il token `WORD` precede `LETTER` e vince sempre. La regola Java
  corrispondente restituisce l'aggettivo invariato.

**Difetti noti, non corretti**

- `!eval` esegue codice Scheme di chiunque sia nel canale, senza limiti evidenti.
- I messaggi IRC entrano nelle query SQL di `uNLPBotLog` senza escape: rischio di
  SQL injection, e un semplice apostrofo può far perdere il messaggio.
- In `uNLPBotHeap.MakeEdges` l'ultima parola di ogni messaggio (di almeno due
  parole) finisce collegata a sé stessa: l'indice `i+1` esce dall'array e
  l'eccezione è ignorata.
- Molte eccezioni sono ignorate in silenzio.
- MySQL è configurato nel codice come `root` locale senza password.

Per questi motivi il bot non va messo in rete così com'è.

### Riflessioni sullo stato dell'arte

- **Nel 2004** i chatbot più noti, da ELIZA ad ALICE/AIML, rispondevano per schemi
  scritti a mano. uNLPBot puntava ad altro: grammatica, statistiche apprese dalle
  chat e conoscenza esterna (Google, Wikipedia, dizionari, DMOZ). I pezzi ci sono,
  ma non sono mai stati collegati fra loro.
- **L'intuizione più attuale** è cercare la risposta in fonti esterne invece di
  scriverla nel bot. Oggi si fa qualcosa di simile affiancando la ricerca a un LLM.
- **Dal testo alla conoscenza.** `knowledge/sky.raw.txt`, in `bugged`, contiene
  frasi da trasformare in fatti, con il commento «Text to knowledge comes from NLP
  and logic». È rimasto un esempio, ma indica la direzione del progetto.
- **Oggi** un piccolo LLM locale conversa molto meglio di quanto potrebbe fare
  questa architettura. Resta interessante la parte simbolica, le cui regole si
  possono leggere e verificare, come controllo accanto a un LLM.

### Possibili sviluppi

1. Partire da `bugged`, il branch con più funzioni, e farlo compilare con un Java
   attuale.
2. Correggere SQL e `!eval` prima di qualunque uso in rete.
3. Generare frasi dal grafo: è il passo più breve verso l'idea originale.

## 2004-2005 — Sviluppo originale su CVS

- **2005-03-07** — Modulo `sharking`, con JADE e i suoi esempi.
- **2004-12-31** — `sky.raw.txt`: dal testo alla conoscenza (`bugged`).
- **2004-12-26** — SISC al posto di Kawa; tagger di Stanford (`bugged`).
- **2004-12-18** — Modulo `nlp`: grammatica di prova e comparativi.
- **2004-12-12** — `jodbee`, evoluzione autonoma dell'import di DMOZ; comando
  per i dizionari.
- **2004-12-07/08** — Parser dei dump di DMOZ e rilascio di `odpdp-0.2`.
- **2004-12-06** — Comandi in una classe propria; primo codice del grafo (`bugged`).
- **2004-12-04/05** — Scheme su IRC, schema MySQL, `!whatis` via Google.
- **2004-12-03** — Bot IRC di base su PircBot, con log; stemmer Snowball.
- **2004-12-01** — Primi commit.
