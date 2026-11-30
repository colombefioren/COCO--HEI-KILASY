# AI Journal — Kilasy

Tool used: Claude Code (Claude Sonnet 5.5), in the terminal

## Getting started: working rules

### Exchange 1 — 09:51

**Request:**

~~~~text
we will be refactory this project called hei-kilasy, by refactory i mean you will not modify the architecure of the code and u will not create new files either, and for each exchange we have between us you will have a journal-a.md, in which u document our interaction, in this format : 

# Journal IA — Bibliothèque

Outil utilisé : [nom de l'assistant IA], dans IntelliJ IDEA

## Changement : prolongation d'un emprunt

### Échange 1 — 14:05
Demande : « Ajoute un endpoint pour prolonger un emprunt de 7 jours,
une seule fois par emprunt. »
Proposition : un endpoint POST /loans/{id}/extend dans LoanController,
qui ajoute 7 jours à la date de retour.
Décision : gardé, avec une correction.
Pourquoi : l'IA n'empêchait pas une deuxième prolongation.
J'ai ajouté le contrôle et une erreur 409.
Vérification : première prolongation acceptée, deuxième refusée (409). OK.

### Échange 2 — 14:20
Demande : « Les emprunts prolongés doivent apparaître dans la liste
des retards avec leur nouvelle date. »
Proposition : modifier la requête SQL de la liste des retards.
Décision : refusé.
Pourquoi : la requête utilisait déjà la date de retour mise à jour ;
la modification proposée était inutile.
Vérification : un emprunt prolongé n'apparaît plus en retard. OK.

## Bilan
- Fichiers modifiés

, thus, for propositoin, upon each changes i ask u to make i want u to explain me which code/files we are targeting, the impact it will do, and also at least 2 propostion for each change
~~~~

**Proposal:** keep this journal as the only new file. Before each change: explain the targeted files and code, the impact, and at least two propositions, then wait for my choice before editing code. Name the file `JOURNAL-IA.md`, as the course asks (I had written `journal-a.md`). Call C1, C2 and C3 "changes" and not "refactoring": refactoring does not change behaviour, but these add behaviour.

**Decision:** kept.

**Why:** "u proposed journal ia uupercase i keep becaue its from the course, the way u said that its not refactoring i agree as well, its changes sicne we are adding new behaviours"

**Check:** no code modified.

### Exchange 2 — 09:55

**Request:**

~~~~text
yes, u proposed journal ia uupercase i keep becaue its from the course, the way u said that its not refactoring i agree as well, its changes sicne we are adding new behaviours
~~~~

**Proposal:** record the decision and the reason of Exchange 1 in the journal, written in French.

**Decision:** corrected.

**Why:** the journal must be in English, with my messages copied verbatim (see Exchange 3).

**Check:** no code modified.

### Exchange 3 — 09:55

**Request:**

~~~~text
and i want u to fix journal ia, it should be verbatim what i paste to u, in english, and thus the journal ia is is english
~~~~

**Proposal:** rewrite the whole journal in English. Copy each of my messages exactly as I sent it, typos included.

**Decision:** kept.

**Why:** I agreed with the assistant's proposal: it follows my request to have the journal in English with my messages exactly as I sent them.

**Check:** the assistant copied the requests directly from the session log. No code modified.

## Change: late submission penalty (C1)

### Exchange 4 — 10:01

**Request:**

~~~~text
this is the firts change : 

Les soumissions rendues après l'échéance sont pénalisées : −10 % de la note par jour de retard entamé, avec un plafond de −50 %.

Exemples pour une note brute de 16/20 :

rendue à l'heure : 16
rendue 2 heures après l'échéance (1 jour entamé) : 14,4
rendue avec 3 jours de retard : 11,2
rendue avec 8 jours de retard : 8 (plafond de −50 %)
Critères d'acceptation
La note pénalisée est la même dans la correction, dans le relevé de notes et dans l'export CSV.
Une soumission rendue à l'heure n'est pas pénalisée.
Une note n'est jamais négative.

, but before i want u to give me context of the things and aooky all the rules i stated in the first prompt of our journal ia
~~~~

**Proposal:** first, context: the grade out of 20 is computed in four places (`SubmissionController` for reading and for grading, `GradeReport`, `CsvExport`), and `CsvExport` truncates where the others round. Raw points stay stored without penalty.

- A: write the penalty formula in each of the four places. No new method, but the rule exists four times.
- B: write one static method in the existing `GradeReport` class and call it from the four places. One copy of the rule, but a slightly bigger step for a module that forbids reorganising.
- C (not advised): store the penalised grade in a new database column. It changes the schema and the demo data has no value for it.

Open points: one rounding everywhere (the CSV changes for 27.5/40: 13.7 becomes 13.8), rounding typed points to two decimals as the database does, and adding the rule to the README.

**Decision:** A (given in Exchange 7).

**Why:** see Exchange 8.

**Check:** the assistant read the code and the demo data. Nothing was run and no code was modified.

### Exchange 5 — 10:06

**Request:**

~~~~text
why is gradereport and csv export targeted if they only build the transcript or csv from calculatino done in sumissioncontroller?
~~~~

**Proposal:** `GradeReport` and `CsvExport` do not use any result from `SubmissionController`. The grade out of 20 is not stored. Each of them reads `raw_points` with its own SQL query and computes the grade again, so both must change.

**Decision:** kept.

**Why:** I agreed with the assistant's explanation: the grade out of 20 is not stored, so `GradeReport` and `CsvExport` compute it again from `raw_points` and both must change.

**Check:** the assistant searched the code. Nothing was run and no code was modified.

### Exchange 6 — 10:07

**Request:**

~~~~text
so there are three places in which the grade is calculated?
~~~~

**Proposal:** three files but four places: `SubmissionController` computes the grade twice (reading a submission and grading it), `GradeReport` once, `CsvExport` once.

**Decision:** kept.

**Why:** I agreed with the assistant's explanation: there are three files but four places, because `SubmissionController` computes the grade twice.

**Check:** the assistant searched the code. No code was modified.

### Exchange 7 — 10:09

**Request:**

~~~~text
im choosing the A, apply the changes and commit, dont forget to give me the diffs to see
~~~~

**Proposal:** apply A: write the penalty in the four places. The assistant also applied two points I had not answered, because the acceptance criterion "same grade everywhere" depends on them: one rounding (one decimal, half up) in all four places, and typed points rounded to two decimals before computing. The README is not changed.

**Decision:** A. The assistant wrote the code.

**Why:** "its the only option in which we keep strictly the way the code is, the b is bad since it makes the other calculations depends on that grade report file, the c was just not advised by the AI"

**Check (run by the assistant):** `mvn package` succeeded (the project has no tests). Application run on temporary PostgreSQL and Mailpit containers. The grade of the 12 submissions is the same in submission detail, transcript and CSV, before and after grading. 16/20: on time 16.0, 1 day 14.4, 3 days 11.2, 8 days 8.0. Submission 7 graded 7.7/10, 1 day late: 13.9. 0 points on a late submission: 0.0. The email shows the penalised grade.

### Exchange 8 — 10:14

**Request:**

~~~~text
its the only option in which we keep strictly the way the code is, the b is bad since it makes the other calculations depends on that grade report file, the c was just not advised by the AI, yes we keep the rounding choices in order to have the saem grade everywhere, yeah add that rule to readme and its okay to push now
~~~~

**Proposal:** answer to the assistant's four questions: why A, keep the rounding choices, add the rule to the README, push. The assistant added the rule to the "Business rules" section of `README.md`.

**Decision:** kept: option A, one rounding everywhere, two-decimal points, rule in the README, push.

**Why:** "its the only option in which we keep strictly the way the code is, the b is bad since it makes the other calculations depends on that grade report file, the c was just not advised by the AI" "we keep the rounding choices in order to have the saem grade everywhere"

**Check (run by the assistant):** `mvn package` succeeded. Only `README.md` and this journal changed since the checks of Exchange 7.

### Exchange 9 — 10:15

**Request:**

~~~~text
comple the 3, 5, 6 yourself, u know the drill, u provided the reasons yourslef and thats what i agreed to
~~~~

**Proposal:** fill the Decision and Why of Exchanges 3, 5 and 6 with the explanations the assistant had given.

**Decision:** kept.

**Why:** I had agreed with these explanations.

**Check:** the assistant wrote these three reasons. No code was modified.

### Exchange 10 — 10:16

**Request:**

~~~~text
add into C1, and next i want u to answer to thse question in french ; 

Combien de temps avez-vous réellement passé sur ce changement, et l'avez-vous terminé ? *
Votre réponse

Quels fichiers avez-vous modifiés ? Pour chacun, indiquez pourquoi. *
Votre réponse

Pour une même soumission en retard, la correction, le relevé et l'export affichent-ils la même note ? Comment l'avez-vous vérifié ? *
Votre réponse

Qu'a proposé l'assistant IA ? Qu'avez-vous gardé, corrigé ou refusé, et pourquoi ? *

, keep it brief
~~~~

**Proposal:** add the completed journal to the `C1` commit and push it again. Write short answers in French to the four questions, saying that the assistant wrote the code and ran the checks.

**Decision:** kept: the journal goes into `C1`.

**Why:** I agreed with the assistant's recommendation: `C1` stays one complete commit.

**Check:** the assistant amended and pushed the commit. No code was modified.

## Summary

- Files modified: `SubmissionController.java`, `GradeReport.java`, `CsvExport.java`, `README.md`.
- Files created: `JOURNAL-IA.md` only.
