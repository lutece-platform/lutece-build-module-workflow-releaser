-- liquibase formatted sql
-- lutece runAfter:workflow
-- changeset workflow-releaser:update_db_workflow_releaser-1.4.2-2.0.0.sql
-- preconditions onFail:MARK_RAN onError:WARN
--
-- Upgrade 1.4.2 -> 2.0.0
--
-- LUT-33282 : the Tweet task was removed in 1.4.1. An orphan task row breaks the release
-- ("TaskFactory ERROR: The task type is not found"), so it is deleted. Formerly a manual script of site-releaser.
--
DELETE FROM workflow_task WHERE task_type_key = 'taskTweet';

-- changeset workflow-releaser:update_db_workflow_releaser-1.4.2-2.0.0-rev1.sql
-- preconditions onFail:MARK_RAN onError:WARN
--
-- The "release from tag" workflow (releaser.idWorkflowReleaseFromTag = 3), on a database that does not have it yet.
-- Formerly the manual script upgrade_workflow_release_from_tag.sql of site-releaser, written here for the schema of
-- workflow 7 (the state before an action is in workflow_action_state_before). Each row is inserted only when its id
-- is free, so a database that already has the workflow is left as it is.
--
INSERT INTO workflow_workflow (id_workflow, name, description, creation_date, is_enabled, workgroup_key, uid_workflow)
SELECT 3, 'release from tag', 'release from tag', NOW(), 1, 'all', UUID() FROM dual
WHERE NOT EXISTS (SELECT 1 FROM workflow_workflow WHERE id_workflow = 3);

INSERT INTO workflow_state (id_state, name, description, id_workflow, is_initial_state, is_required_workgroup_assigned, id_icon, display_order, uid_state)
SELECT 5, 'etat init', 'etat init', 3, 1, 0, NULL, 1, UUID() FROM dual
WHERE NOT EXISTS (SELECT 1 FROM workflow_state WHERE id_state = 5);

INSERT INTO workflow_state (id_state, name, description, id_workflow, is_initial_state, is_required_workgroup_assigned, id_icon, display_order, uid_state)
SELECT 6, 'etat final', 'etat final', 3, 0, 0, NULL, 2, UUID() FROM dual
WHERE NOT EXISTS (SELECT 1 FROM workflow_state WHERE id_state = 6);

INSERT INTO workflow_action (id_action, name, description, id_workflow, id_state_after, id_icon, is_automatic, is_mass_action, display_order, is_automatic_reflexive_action, uid_action)
SELECT 3, 'release from tag', 'release from tag', 3, 6, 1, 0, 0, 1, 0, UUID() FROM dual
WHERE NOT EXISTS (SELECT 1 FROM workflow_action WHERE id_action = 3);

INSERT INTO workflow_action_state_before (id_action, id_state_before)
SELECT 3, 5 FROM dual
WHERE NOT EXISTS (SELECT 1 FROM workflow_action_state_before WHERE id_action = 3);

INSERT INTO workflow_task (id_task, task_type_key, id_action, display_order, uid_task)
SELECT 8, 'taskCloneRepository', 3, 1, UUID() FROM dual WHERE NOT EXISTS (SELECT 1 FROM workflow_task WHERE id_task = 8);
INSERT INTO workflow_task (id_task, task_type_key, id_action, display_order, uid_task)
SELECT 9, 'taskReleaseFromTagPrepare', 3, 2, UUID() FROM dual WHERE NOT EXISTS (SELECT 1 FROM workflow_task WHERE id_task = 9);
INSERT INTO workflow_task (id_task, task_type_key, id_action, display_order, uid_task)
SELECT 10, 'taskReleaseFromTagDeploy', 3, 3, UUID() FROM dual WHERE NOT EXISTS (SELECT 1 FROM workflow_task WHERE id_task = 10);
INSERT INTO workflow_task (id_task, task_type_key, id_action, display_order, uid_task)
SELECT 11, 'taskReleaseFromTagUpdateMaster', 3, 4, UUID() FROM dual WHERE NOT EXISTS (SELECT 1 FROM workflow_task WHERE id_task = 11);
INSERT INTO workflow_task (id_task, task_type_key, id_action, display_order, uid_task)
SELECT 12, 'taskReleaseFromTagBumpDevelop', 3, 5, UUID() FROM dual WHERE NOT EXISTS (SELECT 1 FROM workflow_task WHERE id_task = 12);
INSERT INTO workflow_task (id_task, task_type_key, id_action, display_order, uid_task)
SELECT 13, 'taskReleaseFromTagMarkOurs', 3, 6, UUID() FROM dual WHERE NOT EXISTS (SELECT 1 FROM workflow_task WHERE id_task = 13);
