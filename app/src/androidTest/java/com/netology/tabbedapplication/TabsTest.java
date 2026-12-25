package com.netology.tabbedapplication;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;

@RunWith(AndroidJUnit4.class)
public class TabsTest {
    @Rule
    public ActivityScenarioRule<MainActivity> activity =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void switchesFromFirstToSecondTabAndBack() {
        onView(allOf(withText("Page: 1"), isDisplayed())).check(matches(isDisplayed()));
        onView(withText("TAB 2")).perform(click());
        onView(allOf(withText("Page: 2"), isDisplayed())).check(matches(isDisplayed()));
        onView(withText("TAB 1")).perform(click());
        onView(allOf(withText("Page: 1"), isDisplayed())).check(matches(isDisplayed()));
    }
}
