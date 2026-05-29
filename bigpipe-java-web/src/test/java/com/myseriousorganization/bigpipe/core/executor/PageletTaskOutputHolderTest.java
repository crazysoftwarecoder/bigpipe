package com.myseriousorganization.bigpipe.core.executor;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import com.myseriousorganization.bigpipe.core.marker.ViewObject;

public class PageletTaskOutputHolderTest {

	private PageletTaskOutputHolder holder;

	@Before
	public void setUp() {
		holder = new PageletTaskOutputHolder();
	}

	@Test
	public void roundTripsTheViewObject() {
		ViewObject vo = new ViewObject() {};
		holder.addPageletTask("left");
		holder.putViewObject("left", vo);

		assertSame(vo, holder.getViewObject("left"));
	}

	@Test
	public void tracksWhichPageletsExist() {
		assertFalse(holder.doesPageletExist("left"));
		holder.addPageletTask("left");
		assertTrue(holder.doesPageletExist("left"));
	}

	@Test(expected = IllegalArgumentException.class)
	public void rejectsDuplicatePageletRegistration() {
		holder.addPageletTask("left");
		holder.addPageletTask("left");
	}

	@Test(expected = IllegalArgumentException.class)
	public void rejectsSecondViewObjectForSamePagelet() {
		holder.addPageletTask("left");
		holder.putViewObject("left", new ViewObject() {});
		holder.putViewObject("left", new ViewObject() {});
	}

	@Test(expected = IllegalArgumentException.class)
	public void putForUnknownPageletFails() {
		holder.putViewObject("missing", new ViewObject() {});
	}

	@Test(expected = IllegalArgumentException.class)
	public void getForUnknownPageletFails() {
		holder.getViewObject("missing");
	}
}
