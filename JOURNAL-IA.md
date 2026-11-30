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

**Decision:**

**Why:**

**Check:** the assistant searched the code. Nothing was run and no code was modified.

### Exchange 6 — 10:07

**Request:**

~~~~text
so there are three places in which the grade is calculated?
~~~~

**Proposal:** three files but four places: `SubmissionController` computes the grade twice (reading a submission and grading it), `GradeReport` once, `CsvExport` once.

**Decision:**

**Why:**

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

## Change: SMS notification (C2)

### Exchange 11 — 10:21

**Request:**

~~~~text
now up to the second change, same drill : 

Aujourd'hui, quand un enseignant publie une note, l'étudiant reçoit un email. Le client veut qu'il reçoive aussi un SMS au numéro enregistré sur son profil.

Le fournisseur SMS n'est pas encore choisi : vous le simulez. Un message dans les logs suffit, par exemple :

text
Copier
[SMS] +261 34 00 000 00 : Votre note pour « Tri à bulles » est disponible : 14,4/20.
Critères d'acceptation
L'étudiant reçoit l'email, comme avant, et le SMS simulé.
Si l'envoi du SMS échoue, la note reste publiée.
Changer de fournisseur SMS plus tard ne doit pas obliger à modifier le code de la notation.
Pour tester le deuxième critère, simulez une panne : faites échouer l'envoi du SMS, par exemple en levant une exception, et vérifiez ce que devient la note.
~~~~

**Proposal:** targeted code: the end of `grade()` in `SubmissionController`, after the email. The grade is already saved at that point (no transaction), but an uncaught SMS error would answer 500. No new file, so:

- A: write the simulated SMS directly in `SubmissionController`, inside a `try/catch`. One file, but changing provider means modifying the grading code: the third criterion is not met.
- B: declare an interface `SmsSender` and a class `LogSmsSender` in the existing `KilasyApplication.java`; the controller only knows the interface. Recommended.
- C: declare in `KilasyApplication.java` a bean of the standard type `BiConsumer<String, String>`; no new type, but the code says less about what it does.

Open points: skip students without a phone number, keep the API response unchanged when the SMS fails, add the rule to the README.

**Decision:** B (given in Exchange 16), after first choosing A (Exchange 15).

**Why:** see Exchanges 15 and 16.

**Check:** the assistant read the code. Nothing was run and no code was modified.

### Exchange 12 — 10:24

**Request:**

~~~~text
before me choosing, can u explain this grade() has no transaction, so grade is saved before email and SMS. Uncaught SMS error would not undo grade, but teacher gets 500 and thinks grading failed. So try/catch is required., in a way that i thoought that the consignes asked tthat the grade was still published even when the sms got an error, why should we do then ? what does the consignes franking asks?
~~~~

**Proposal:** the requirement asks that the grade stays published when the SMS fails. In this code the grade is saved before the notifications, so it stays saved even without `try/catch`. Without it, the teacher still gets a 500 answer for a grade that is published. `try/catch` makes the grading request succeed. The earlier wording "`try/catch` is required" was too strong for the literal criterion.

**Decision:**

**Why:**

**Check:** explanation from reading the code. Nothing was run and no code was modified.

### Exchange 13 — 10:26

**Request:**

~~~~text
so its bad that it is saved even tho the sms failed?
~~~~

**Proposal:** no, saving the grade despite the SMS failure is what the requirement asks. The only problem is answering 500 to the teacher for a grade that is saved.

**Decision:**

**Why:**

**Check:** explanation only. No code was modified.

### Exchange 14 — 10:26

**Request:**

~~~~text
but why did u talk about a try catch then ?
~~~~

**Proposal:** `try/catch` does not protect the saved grade, which is already in the database. It protects the rest of the request: without it the SMS error interrupts `grade()`, the reply is never sent and Spring answers 500.

**Decision:**

**Why:**

**Check:** explanation only. No code was modified.

### Exchange 15 — 10:27

**Request:**

~~~~text
alright i choose option A, why: its already how the function grade is written
~~~~

**Proposal:** before applying, warn that A does not meet the third acceptance criterion: changing the SMS provider later would mean modifying `SubmissionController`, which is the grading code. Alternatives: A2, a private method `sendSms` in the same class (`grade()` stays untouched when the provider changes, but the same class is modified); or B.

**Decision:** A, then replaced by B after the warning (Exchange 16).

**Why:** "its already how the function grade is written"

**Check:** no code modified.

### Exchange 16 — 10:28

**Request:**

~~~~text
okay u are right, proceed with B
~~~~

**Proposal:** apply B. `SmsSender` and `LogSmsSender` are added to the existing `KilasyApplication.java`; `grade()` calls the interface inside a `try/catch`, after the email. I had not answered three open points, so the assistant chose: a student without a phone number gets no SMS and no log line; the API reply does not change when the SMS fails, the error goes to the logs; the README is not changed yet.

**Decision:** B, and the three open points kept as proposed (README added in Exchange 18). The assistant wrote the code.

**Why:** I agreed with the assistant's warning: option A did not meet the third criterion, because changing provider would mean modifying the grading code.

**Check (run by the assistant):** `mvn package` succeeded (the project has no tests). On temporary PostgreSQL and Mailpit containers: two gradings each produced one email and one `[SMS]` line; a student without phone got the email only; with an exception added temporarily in `LogSmsSender`, grading answered 200, the grade was read back (10.0) and the error was logged. The temporary exception was then removed and the project rebuilt.

### Exchange 17 — 10:29

**Request:**

~~~~text
for the things in which there are no codes but like question , like this : "so its bad that it is saved even tho the sms failed?
", in the journal just leave decision, and why empty since its explanation only
~~~~

**Proposal:** leave Decision and Why empty for the exchanges that are only questions and explanations: 5, 6, 12, 13 and 14, and do the same from now on.

**Decision:** kept.

**Why:** those exchanges are explanation only.

**Check:** the assistant edited the journal. No code was modified.

### Exchange 18 — 10:31

**Request:**

~~~~text
yes add readme, u know the why and deicisoni already fill them, u have to remember that the reason i choose soemthing and not sepecify the why , is because the why is the fact im agreeing to what ur arguments were, and yeah its okay to commti and push now
~~~~

**Proposal:** add the SMS rule to the README, keep the two other choices, commit `C2` and push. When I choose without giving a reason, the reason is that I agree with the assistant's arguments.

**Decision:** kept: no SMS and no log line without a phone number, same API reply when the SMS fails, SMS rule in the README, commit and push.

**Why:** I agreed with the assistant's arguments: a student without a number is a normal case with nothing to send; keeping the same reply meets the requirement without changing the API, and the failure stays visible in the logs; the README should state the rule like the other business rules.

**Check (run by the assistant):** `mvn package` succeeded. Only `README.md` and this journal changed since the checks of Exchange 16.

### Exchange 19 — 10:31

**Request:**

~~~~text
why here tho : SMS shows 15,0/20, not 15/20.
~~~~

**Proposal:** the grade is a Java `double`, and a `double` is always written with at least one decimal: 15 becomes `15.0`, then the dot is replaced by a comma. The CSV export also writes `15,0`. Removing the `,0` is possible with one more line.

**Decision:**

**Why:**

**Check:** explanation only. No code was modified.

### Exchange 20 — 10:32

**Request:**

~~~~text
okay give me the french answers to these questions now: 

FC
Fiorenampitia Colombe RAKOTONJANAHARY
Étudiant
Cours
PROG5
TD Kilasy : Notification par SMS (C2)
TD Kilasy : Notification par SMS (C2)
Deuxième demande du client sur Kilasy. Les règles restent les mêmes : travail individuel, IA autorisée, pas de réécriture.

Avant de commencer, vérifiez que votre commit C1 est bien poussé.

La demande du client
Aujourd'hui, quand un enseignant publie une note, l'étudiant reçoit un email. Le client veut qu'il reçoive aussi un SMS au numéro enregistré sur son profil.

Le fournisseur SMS n'est pas encore choisi : vous le simulez. Un message dans les logs suffit, par exemple :

text
Copier
[SMS] +261 34 00 000 00 : Votre note pour « Tri à bulles » est disponible : 14,4/20.
Critères d'acceptation
L'étudiant reçoit l'email, comme avant, et le SMS simulé.
Si l'envoi du SMS échoue, la note reste publiée.
Changer de fournisseur SMS plus tard ne doit pas obliger à modifier le code de la notation.
Pour tester le deuxième critère, simulez une panne : faites échouer l'envoi du SMS, par exemple en levant une exception, et vérifiez ce que devient la note.

Une fois le changement terminé : commit C2, push, puis répondez aux questions ci-dessous.

* Question obligatoire
Combien de temps avez-vous réellement passé sur ce changement, et l'avez-vous terminé ? *
Votre réponse

Quels fichiers avez-vous modifiés ? Pour chacun, indiquez pourquoi. *
Votre réponse

Que devient la note quand l'envoi du SMS échoue ? Expliquez pourquoi. *
Votre réponse

Si demain le SMS passe par WhatsApp, quels fichiers faudrait-il modifier ? Qu'en concluez-vous ? *
Votre réponse

Qu'a proposé l'assistant IA ? Qu'avez-vous gardé, corrigé ou refusé, et pourquoi ? *
~~~~

**Proposal:** short answers in French to the five questions on C2, based on what was done and checked.

**Decision:**

**Why:**

**Check:** no code modified.

## Change: timed exercises (C3)

### Exchange 21 — 10:37

**Request:**

~~~~text
its okay, now the last and third, C3: 

Certains exercices deviennent minutés : l'enseignant fixe une durée en minutes. Le décompte démarre quand l'étudiant ouvre l'exercice, et il doit soumettre avant la fin de cette durée.

Un nouveau point d'entrée permet à l'étudiant d'ouvrir l'exercice :

text
Copier
POST /exercises/{id}/start    démarre le décompte de l'étudiant pour cet exercice
Si vous modifiez schema.sql, lancez docker compose down puis docker compose up -d : les scripts SQL ne modifient pas une table qui existe déjà.

Critères d'acceptation
Un exercice peut avoir une durée en minutes, en plus ou à la place de son échéance.
Une soumission envoyée après la fin de la durée est refusée, avec un message explicite (HTTP 422).
Les exercices sans durée fonctionnent exactement comme avant.
Pour un exercice qui a aussi une échéance, la pénalité de retard du changement 1 continue de s'appliquer par rapport à cette échéance.
Le relevé de notes indique, pour chaque exercice minuté, le temps utilisé par l'étudiant.
~~~~

**Proposal:** "its okay" answers the question about my full name in Exchange 20: it stays. C3 touches `schema.sql`, `Exercise`, `ExerciseController`, `SubmissionController`, `GradeReport`, `CsvExport` and `README.md`, because the deadline is assumed to exist everywhere. Two propositions for each decision, the first one recommended:

1. Start time: (A) new table `exercise_start` in `schema.sql`; (B) a column in `submission`, with a row created at start.
2. Missing deadline: (A) a null check in each place; (B) a replacement date with `COALESCE` in the queries.
3. Second call to `start`: (A) keep the first start time and answer 200; (B) refuse with 409.
4. Submission without `start`: (A) refuse with 422; (B) accept without time used.
5. Statement before `start`: (A) hidden for timed exercises and returned by `start`; (B) stays visible.
6. Time used: (A) whole minutes; (B) seconds.

**Decision:** A for the six points (given in Exchange 22).

**Why:** see Exchange 22.

**Check:** the assistant read the code. Nothing was run and no code was modified.

### Exchange 22 — 10:40

**Request:**

~~~~text
all A
~~~~

**Proposal:** apply the six A options. Also applied as announced: an exercise needs a deadline, a duration or both; the duration is a positive whole number; a submission exactly at the limit is accepted; a timed exercise with a deadline keeps the late penalty. Added by the assistant while writing: `start` on an exercise without duration answers 400, the first `start` answers 201, and `durationMinutes` is left out of the JSON of exercises without duration.

**Decision:** A for the six points. The assistant wrote the code.

**Why:** I agreed with the assistant's arguments: (1) a separate table keeps a start before any submission, one per student and exercise; (2) a null check stays honest and keeps the structure; (3) keeping the first start time means the countdown cannot be reset; (4) refusing a submission without start stops the duration from being skipped; (5) hiding the statement stops a student from solving it before starting; (6) minutes are the same unit as the duration.

**Check (run by the assistant):** `mvn package` succeeded (the project has no tests). On temporary PostgreSQL and Mailpit containers: the answers for exercises without duration are identical before and after the change (lists, details, submissions, transcripts, CSV, grading, submitting). Timed exercise: statement hidden before `start`; submission without `start` refused (422); second `start` keeps the same time; submission in time accepted; after the duration refused (422); time used shown in the transcript; no penalty without deadline; with a deadline passed by 3 days (set directly in the test database), 16/20 gives 11.2. The exact limit second was not tested. The wording of one error message was changed after these checks.

### Exchange 23 — 10:43

**Request:**

~~~~text
yes its ok commit and push
~~~~

**Proposal:** commit `C3` and push. The assistant had reported one limit before this: there is no login, so a student can call `start` with another student's id, read the statement, and start their own countdown later. Fixing it needs authentication, which is outside this requirement.

**Decision:** kept: commit and push, with this limit not fixed.

**Why:** I agreed with the assistant's arguments: the acceptance criteria are checked, and the limit needs authentication, which the requirement does not ask for.

**Check (run by the assistant):** `mvn package` succeeded after the last code change.

### Exchange 24 — 10:44

**Request:**

~~~~text
in the bilan at the end, i think its better to specify in which changes we modified those files
~~~~

**Proposal:** split the final summary by change, using the files of each commit.

**Decision:** kept.

**Why:** the summary should show in which change each file was modified.

**Check:** the assistant took the file lists from `git show` for the three commits. No code was modified.

### Exchange 25 — 10:44

**Request:**

~~~~text
amend C3
~~~~

**Proposal:** add the split summary to the `C3` commit and push it again. The other option was a new commit.

**Decision:** amend `C3`.

**Why:** I agreed with the assistant's recommendation: `C3` stays one commit, as I did for `C1`.

**Check:** the assistant amended and pushed the commit. Only this journal changed.

## Summary

### C1, late submission penalty (commit `C1`)

- Files modified: `README.md`, `CsvExport.java`, `GradeReport.java`, `SubmissionController.java`.
- Files created: none.

### C2, SMS notification (commit `C2`)

- Files modified: `README.md`, `KilasyApplication.java`, `SubmissionController.java`.
- Files created: none.

### C3, timed exercises (commit `C3`)

- Files modified: `README.md`, `CsvExport.java`, `Exercise.java`, `ExerciseController.java`, `GradeReport.java`, `SubmissionController.java`, `schema.sql`.
- Files created: none.

### All changes

- The only file created is `JOURNAL-IA.md` (in `C1`), updated in every commit.
