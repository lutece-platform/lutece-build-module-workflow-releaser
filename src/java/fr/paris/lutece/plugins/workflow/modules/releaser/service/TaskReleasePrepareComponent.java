package fr.paris.lutece.plugins.workflow.modules.releaser.service;

import java.util.Locale;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Named;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;

import fr.paris.lutece.api.user.User;

import org.apache.commons.lang3.StringUtils;


import fr.paris.lutece.plugins.releaser.business.WorkflowReleaseContext;
import fr.paris.lutece.plugins.releaser.service.IWorkflowReleaseContextService;
import fr.paris.lutece.plugins.workflowcore.service.task.SimpleTask;

/**
 * 
 * TaskGitCloneRepository
 *
 */
@Dependent
@Named( "workflow-releaser.taskeReleasePrepareComponent" )
public class TaskReleasePrepareComponent extends  SimpleTask {

	@Inject
    private IWorkflowReleaseContextService _workflowReleaseContextService;
	
    /**
     * Processes the task on the release context of the resource.
     *
     * @param nIdResource
     *            the resource id
     * @param strResourceType
     *            the resource type
     * @param nIdResourceHistory
     *            the resource history id
     * @param request
     *            the request
     * @param locale
     *            the locale
     * @param user
     *            the user
     * @return true, the default next state
     */
    @Override
    public boolean processTaskWithResult( int nIdResource, String strResourceType, int nIdResourceHistory, HttpServletRequest request, Locale locale,
            User user )
    {
        WorkflowReleaseContext workflowReleaseContext=_workflowReleaseContextService.getWorkflowReleaseContext( nIdResource );
        _workflowReleaseContextService.releasePrepareComponent( workflowReleaseContext, locale );

        return true;
    }

    /**
    * {@inheritDoc}
    */
    @Override
    public String getTitle( Locale locale )
    {
        return StringUtils.EMPTY;
    }
	
	

}
