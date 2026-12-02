package fr.paris.lutece.plugins.workflow.modules.releaser.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;

import org.junit.jupiter.api.Test;

import fr.paris.lutece.plugins.workflowcore.business.task.ITaskType;
import jakarta.inject.Named;

/**
 * Checks that every task type of workflow-releaser.properties is complete, points at a task bean of the module and is built
 * as declared by its producer.
 */
public class TaskTypeProducerTest
{
    private static final String PROPERTIES_FILE = "webapp/WEB-INF/conf/plugins/workflow-releaser.properties";
    private static final String SUFFIX_KEY = ".key";
    private static final String SUFFIX_TITLE = ".titleI18nKey";
    private static final String SUFFIX_BEAN_NAME = ".beanName";
    private static final String SUFFIX_AUTOMATIC = ".taskForAutomaticAction";
    private static final String CLASS_SUFFIX = ".class";
    private static final int TASK_COUNT = 13;

    /**
     * Each task type declares its four properties and its bean name is the @Named of a task class of the module, one task type per
     * task class.
     *
     * @throws Exception
     *             if the properties or the classes cannot be read
     */
    @Test
    public void testTaskTypesPointAtTaskBeans( ) throws Exception
    {
        Properties properties = loadProperties( );
        Set<String> taskTypes = getTaskTypeIds( properties );
        Map<String, Class<?>> tasksByName = getTaskBeans( );

        assertEquals( TASK_COUNT, taskTypes.size( ) );
        assertEquals( TASK_COUNT, tasksByName.size( ) );

        Set<String> referencedBeans = new TreeSet<>( );
        for ( String strTaskType : taskTypes )
        {
            for ( String strSuffix : new String [ ] {
                    SUFFIX_KEY, SUFFIX_TITLE, SUFFIX_BEAN_NAME, SUFFIX_AUTOMATIC
            } )
            {
                String strValue = properties.getProperty( strTaskType + strSuffix );
                assertNotNull( strValue, strTaskType + strSuffix );
                assertFalse( strValue.isBlank( ), strTaskType + strSuffix );
            }
            String strBeanName = properties.getProperty( strTaskType + SUFFIX_BEAN_NAME );
            assertTrue( tasksByName.containsKey( strBeanName ), strTaskType + " : no task bean named " + strBeanName );
            referencedBeans.add( strBeanName );
        }
        assertEquals( tasksByName.keySet( ), referencedBeans );
    }

    /**
     * Each producer method of TaskTypeProducer builds its task type from the properties of the same name.
     *
     * @throws Exception
     *             if the properties cannot be read or a producer cannot be called
     */
    @Test
    public void testProducersBuildDeclaredTaskTypes( ) throws Exception
    {
        Properties properties = loadProperties( );
        Map<String, Method> producers = new HashMap<>( );
        for ( Method method : TaskTypeProducer.class.getDeclaredMethods( ) )
        {
            Named named = method.getAnnotation( Named.class );
            if ( named != null )
            {
                producers.put( named.value( ), method );
            }
        }

        Set<String> taskTypes = getTaskTypeIds( properties );
        assertEquals( taskTypes, new TreeSet<>( producers.keySet( ) ) );

        TaskTypeProducer producer = new TaskTypeProducer( );
        for ( String strTaskType : taskTypes )
        {
            boolean bAutomatic = Boolean.parseBoolean( properties.getProperty( strTaskType + SUFFIX_AUTOMATIC ) );
            ITaskType taskType = (ITaskType) producers.get( strTaskType ).invoke( producer, properties.getProperty( strTaskType + SUFFIX_KEY ),
                    properties.getProperty( strTaskType + SUFFIX_TITLE ), properties.getProperty( strTaskType + SUFFIX_BEAN_NAME ), bAutomatic );

            assertEquals( properties.getProperty( strTaskType + SUFFIX_KEY ), taskType.getKey( ), strTaskType );
            assertEquals( properties.getProperty( strTaskType + SUFFIX_TITLE ), taskType.getTitleI18nKey( ), strTaskType );
            assertEquals( properties.getProperty( strTaskType + SUFFIX_BEAN_NAME ), taskType.getBeanName( ), strTaskType );
            assertEquals( bAutomatic, taskType.isTaskForAutomaticAction( ), strTaskType );
        }
    }

    /**
     * Loads the properties file of the module.
     *
     * @return the properties
     * @throws IOException
     *             if the file cannot be read
     */
    private static Properties loadProperties( ) throws IOException
    {
        Properties properties = new Properties( );
        try ( InputStream is = Files.newInputStream( Paths.get( PROPERTIES_FILE ) ) )
        {
            properties.load( is );
        }
        return properties;
    }

    /**
     * Returns the ids of the task types declared in the properties, read from their key property.
     *
     * @param properties
     *            the properties of the module
     * @return the sorted task type ids
     */
    private static Set<String> getTaskTypeIds( Properties properties )
    {
        Set<String> ids = new TreeSet<>( );
        for ( String strName : properties.stringPropertyNames( ) )
        {
            if ( strName.endsWith( SUFFIX_KEY ) )
            {
                ids.add( strName.substring( 0, strName.length( ) - SUFFIX_KEY.length( ) ) );
            }
        }
        return ids;
    }

    /**
     * Returns the task classes of the service package, by the value of their @Named annotation.
     *
     * @return the task classes by bean name
     * @throws ClassNotFoundException
     *             if a class of the package cannot be loaded
     * @throws URISyntaxException
     *             if the package folder cannot be located
     */
    private static Map<String, Class<?>> getTaskBeans( ) throws ClassNotFoundException, URISyntaxException
    {
        String strPackage = TaskTypeProducer.class.getPackageName( );
        URL url = TaskTypeProducer.class.getResource( TaskTypeProducer.class.getSimpleName( ) + CLASS_SUFFIX );
        File folder = new File( url.toURI( ) ).getParentFile( );
        Map<String, Class<?>> tasks = new HashMap<>( );
        for ( String strFile : folder.list( ) )
        {
            if ( strFile.endsWith( CLASS_SUFFIX ) && !strFile.contains( "$" ) )
            {
                Class<?> clazz = Class.forName( strPackage + "." + strFile.substring( 0, strFile.length( ) - CLASS_SUFFIX.length( ) ) );
                Named named = clazz.getAnnotation( Named.class );
                if ( named != null && clazz != TaskTypeProducer.class )
                {
                    tasks.put( named.value( ), clazz );
                }
            }
        }
        return tasks;
    }
}
