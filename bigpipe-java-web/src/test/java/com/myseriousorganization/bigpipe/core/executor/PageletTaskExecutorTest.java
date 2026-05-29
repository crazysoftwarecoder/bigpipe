package com.myseriousorganization.bigpipe.core.executor;

import org.junit.Test;

import com.myseriousorganization.bigpipe.core.annotations.PageletTask;
import com.myseriousorganization.bigpipe.core.exception.TaskExecutionException;

public class PageletTaskExecutorTest {

	@PageletTask(name = "annotated")
	static class AnnotatedTask {
	}

	static class PlainObject {
	}

	@Test(expected = TaskExecutionException.class)
	public void rejectsObjectWithoutPageletTaskAnnotation() throws Exception {
		new PageletTaskExecutor(1).execute(new PlainObject(), null);
	}

	@Test(expected = IllegalArgumentException.class)
	public void rejectsNullTask() throws Exception {
		new PageletTaskExecutor(1).execute(null, null);
	}
}
