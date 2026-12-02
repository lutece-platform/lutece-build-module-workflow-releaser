-- liquibase formatted sql
-- lutece runAfter:workflow
-- changeset workflow-releaser:init_db_workflow_releaser.sql
-- preconditions onFail:MARK_RAN onError:WARN
-- precondition-sql-check expectedResult:0 SELECT COUNT(*) FROM workflow_workflow WHERE id_workflow IN (1, 2, 3)
--
-- The three release workflows of the releaser, on a new database only (an existing one keeps its own) :
--   1 : release of a component (releaser.idWorkflowComponent)
--   2 : release of a site or a theme (releaser.idWorkflowLuteceSite)
--   3 : release from a beta or RC tag (releaser.idWorkflowReleaseFromTag)
-- Taken from the workflows of the recette database (18/11/2026), written for the schema of workflow 7.
-- Formerly webapp/WEB-INF/sql/plugins/workflow/plugin/init_workflow_data_sample.sql of site-releaser.
--
INSERT INTO workflow_workflow (id_workflow, name, description, creation_date, is_enabled, workgroup_key, uid_workflow) VALUES
(1, 'releaser un composant', 'releaser un composant', NOW(), 1, 'all', UUID()),
(2, 'release un site/Theme', 'release site', NOW(), 1, 'all', UUID()),
(3, 'release from tag', 'release from tag', NOW(), 1, 'all', UUID());

INSERT INTO workflow_state (id_state, name, description, id_workflow, is_initial_state, is_required_workgroup_assigned, id_icon, display_order, uid_state) VALUES
(1, 'etat init', 'etat init', 1, 1, 0, NULL, 1, UUID()),
(2, 'etat final', 'etat final', 1, 0, 0, NULL, 2, UUID()),
(3, 'etat init', 'release site', 2, 1, 0, NULL, 1, UUID()),
(4, 'etat final', 'etat final', 2, 0, 0, NULL, 2, UUID()),
(5, 'etat init', 'etat init', 3, 1, 0, NULL, 1, UUID()),
(6, 'etat final', 'etat final', 3, 0, 0, NULL, 2, UUID());

INSERT INTO workflow_action (id_action, name, description, id_workflow, id_state_after, id_icon, is_automatic, is_mass_action, display_order, is_automatic_reflexive_action, uid_action) VALUES
(1, 'releaser', 'releaser', 1, 2, 2, 0, 0, 1, 0, UUID()),
(2, 'Releaser site', 'Releaser site', 2, 4, 1, 0, 0, 1, 0, UUID()),
(3, 'release from tag', 'release from tag', 3, 6, 1, 0, 0, 1, 0, UUID());

INSERT INTO workflow_action_state_before (id_action, id_state_before) VALUES
(1, 1),
(2, 3),
(3, 5);

INSERT INTO workflow_task (id_task, task_type_key, id_action, display_order, uid_task) VALUES
(1, 'taskCloneRepository', 1, 1, UUID()),
(2, 'taskMergeDevelopMaster', 1, 2, UUID()),
(3, 'taskeReleasePrepareComponent', 1, 3, UUID()),
(4, 'taskeReleasePerformComponent', 1, 4, UUID()),
(5, 'taskUpdateBugtrackerVersions', 1, 5, UUID()),
(14, 'taskCloneRepository', 2, 1, UUID()),
(15, 'taskMergeDevelopMaster', 2, 2, UUID()),
(16, 'taskeReleasePrepareSite', 2, 3, UUID()),
(17, 'taskeReleasePerformSite', 2, 4, UUID()),
(18, 'taskCreateDockerImage', 2, 5, UUID()),
(8, 'taskCloneRepository', 3, 1, UUID()),
(9, 'taskReleaseFromTagPrepare', 3, 2, UUID()),
(10, 'taskReleaseFromTagDeploy', 3, 3, UUID()),
(11, 'taskReleaseFromTagUpdateMaster', 3, 4, UUID()),
(12, 'taskReleaseFromTagBumpDevelop', 3, 5, UUID()),
(13, 'taskReleaseFromTagMarkOurs', 3, 6, UUID());
