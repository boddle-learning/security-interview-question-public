INSERT INTO users (id, email, password_hash, role) VALUES
    (1, 'alice@maplewood.test', '$2y$10$BcH.t6yX6M7vqwCIlBBG2e6AP0kgUkyUOJBgJjcFZCBA.ed0rcScC', 'TEACHER'),
    (2, 'bob@maplewood.test',   '$2y$10$BcH.t6yX6M7vqwCIlBBG2e6AP0kgUkyUOJBgJjcFZCBA.ed0rcScC', 'TEACHER'),
    (3, 'carol@maplewood.test', '$2y$10$BcH.t6yX6M7vqwCIlBBG2e6AP0kgUkyUOJBgJjcFZCBA.ed0rcScC', 'TEACHER'),
    (4, 'dana@maplewood.test',  '$2y$10$237NLr0dOpnW7PWd8gNU8uarl.4/dAH16JexijmT1ET/po5AuuzHC', 'ADMIN');

INSERT INTO classrooms (id, name, owner_id) VALUES
    (1, 'Grade 3 - Room 12', 1),
    (2, 'Grade 4 - Room 7',  2);

INSERT INTO classroom_teachers (classroom_id, teacher_id) VALUES
    (1, 3);

INSERT INTO students (id, classroom_id, name, birth_date, guardian_email, reading_level, notes) VALUES
    (1, 1, 'Mateo Rivas',    '2017-03-14', 'p.rivas@example.test',    4, 'Reading support plan in place. Guardian prefers phone contact.'),
    (2, 1, 'Hannah Okafor',  '2017-09-02', 'okafor.family@example.test', 6, NULL),
    (3, 1, 'Leo Brandt',     '2017-06-21', 'brandt.home@example.test', 3, 'Custody arrangement on file. Release only to listed guardian.'),
    (4, 2, 'Priya Nair',     '2016-11-30', 'nair.s@example.test',     7, NULL),
    (5, 2, 'Samuel Ortiz',   '2016-05-08', 'ortiz.m@example.test',    5, 'Allergy: peanuts. Speech therapy on Tuesdays.'),
    (6, 2, 'Chloe Lindgren', '2016-08-17', 'lindgren@example.test',   6, NULL);

INSERT INTO reports (id, student_id, term, summary) VALUES
    (1, 1, '2026-fall', 'Improving steadily. Still below grade level in comprehension.'),
    (2, 2, '2026-fall', 'Above grade level. Recommend enrichment group.'),
    (3, 3, '2026-fall', 'Frequent absences this term. Follow-up scheduled with guardian.'),
    (4, 4, '2026-fall', 'Strong across all areas.'),
    (5, 5, '2026-fall', 'Making progress with speech goals. Reading on track.'),
    (6, 6, '2026-fall', 'On track.');
