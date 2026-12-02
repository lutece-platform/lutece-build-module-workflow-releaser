package fr.paris.lutece.plugins.workflow.modules.releaser.service;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import fr.paris.lutece.plugins.workflow.business.task.TaskTypeBuilder;
import fr.paris.lutece.plugins.workflowcore.business.task.ITaskType;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Named;

/**
 * Produces the task types of the releaser workflow, read from workflow-releaser.properties.
 */
@ApplicationScoped
public class TaskTypeProducer
{
    /**
     * Produces the task type workflow-releaser.taskTypeCloneRepository.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeCloneRepository" )
    public ITaskType produceTaskTypeCloneRepository( @ConfigProperty( name = "workflow-releaser.taskTypeCloneRepository.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeCloneRepository.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeCloneRepository.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeCloneRepository.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

    /**
     * Produces the task type workflow-releaser.taskTypeMergeDevelopMaster.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeMergeDevelopMaster" )
    public ITaskType produceTaskTypeMergeDevelopMaster( @ConfigProperty( name = "workflow-releaser.taskTypeMergeDevelopMaster.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeMergeDevelopMaster.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeMergeDevelopMaster.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeMergeDevelopMaster.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

    /**
     * Produces the task type workflow-releaser.taskTypeReleasePerformComponent.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeReleasePerformComponent" )
    public ITaskType produceTaskTypeReleasePerformComponent( @ConfigProperty( name = "workflow-releaser.taskTypeReleasePerformComponent.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleasePerformComponent.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleasePerformComponent.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleasePerformComponent.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

    /**
     * Produces the task type workflow-releaser.taskTypeReleasePerformSite.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeReleasePerformSite" )
    public ITaskType produceTaskTypeReleasePerformSite( @ConfigProperty( name = "workflow-releaser.taskTypeReleasePerformSite.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleasePerformSite.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleasePerformSite.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleasePerformSite.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

    /**
     * Produces the task type workflow-releaser.taskTypeReleasePrepareComponent.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeReleasePrepareComponent" )
    public ITaskType produceTaskTypeReleasePrepareComponent( @ConfigProperty( name = "workflow-releaser.taskTypeReleasePrepareComponent.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleasePrepareComponent.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleasePrepareComponent.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleasePrepareComponent.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

    /**
     * Produces the task type workflow-releaser.taskTypeReleasePrepareSite.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeReleasePrepareSite" )
    public ITaskType produceTaskTypeReleasePrepareSite( @ConfigProperty( name = "workflow-releaser.taskTypeReleasePrepareSite.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleasePrepareSite.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleasePrepareSite.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleasePrepareSite.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

    /**
     * Produces the task type workflow-releaser.taskTypeCreateDockerImage.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeCreateDockerImage" )
    public ITaskType produceTaskTypeCreateDockerImage( @ConfigProperty( name = "workflow-releaser.taskTypeCreateDockerImage.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeCreateDockerImage.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeCreateDockerImage.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeCreateDockerImage.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

    /**
     * Produces the task type workflow-releaser.taskTypeUpdateBugtrackerVersions.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeUpdateBugtrackerVersions" )
    public ITaskType produceTaskTypeUpdateBugtrackerVersions( @ConfigProperty( name = "workflow-releaser.taskTypeUpdateBugtrackerVersions.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeUpdateBugtrackerVersions.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeUpdateBugtrackerVersions.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeUpdateBugtrackerVersions.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

    /**
     * Produces the task type workflow-releaser.taskTypeReleaseFromTagPrepare.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeReleaseFromTagPrepare" )
    public ITaskType produceTaskTypeReleaseFromTagPrepare( @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagPrepare.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagPrepare.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagPrepare.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagPrepare.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

    /**
     * Produces the task type workflow-releaser.taskTypeReleaseFromTagDeploy.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeReleaseFromTagDeploy" )
    public ITaskType produceTaskTypeReleaseFromTagDeploy( @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagDeploy.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagDeploy.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagDeploy.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagDeploy.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

    /**
     * Produces the task type workflow-releaser.taskTypeReleaseFromTagUpdateMaster.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeReleaseFromTagUpdateMaster" )
    public ITaskType produceTaskTypeReleaseFromTagUpdateMaster( @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagUpdateMaster.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagUpdateMaster.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagUpdateMaster.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagUpdateMaster.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

    /**
     * Produces the task type workflow-releaser.taskTypeReleaseFromTagBumpDevelop.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeReleaseFromTagBumpDevelop" )
    public ITaskType produceTaskTypeReleaseFromTagBumpDevelop( @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagBumpDevelop.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagBumpDevelop.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagBumpDevelop.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagBumpDevelop.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

    /**
     * Produces the task type workflow-releaser.taskTypeReleaseFromTagMarkOurs.
     *
     * @param strKey
     *            the task type key
     * @param strTitleI18nKey
     *            the i18n key of the task title
     * @param strBeanName
     *            the name of the task bean
     * @param bTaskForAutomaticAction
     *            true when the task runs in an automatic action
     * @return the task type
     */
    @Produces
    @ApplicationScoped
    @Named( "workflow-releaser.taskTypeReleaseFromTagMarkOurs" )
    public ITaskType produceTaskTypeReleaseFromTagMarkOurs( @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagMarkOurs.key" ) String strKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagMarkOurs.titleI18nKey" ) String strTitleI18nKey,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagMarkOurs.beanName" ) String strBeanName,
            @ConfigProperty( name = "workflow-releaser.taskTypeReleaseFromTagMarkOurs.taskForAutomaticAction", defaultValue = "false" ) boolean bTaskForAutomaticAction )
    {
        return TaskTypeBuilder.buildTaskType( strKey, strTitleI18nKey, strBeanName, null, false, false, bTaskForAutomaticAction );
    }

}
