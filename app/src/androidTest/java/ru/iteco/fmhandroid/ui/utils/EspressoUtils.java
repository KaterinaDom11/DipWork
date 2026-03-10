package ru.iteco.fmhandroid.ui.utils;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;

import android.view.View;

import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;

import org.hamcrest.Matcher;

public class EspressoUtils {
    public static ViewAction waitDisplayed(final Matcher<View> matcher, final long millis) {
        return new ViewAction() {
            @Override
            public Matcher<View> getConstraints() {
                return isRoot();
            }

            @Override
            public String getDescription() {
                return "wait for view matching " + matcher.toString();
            }

            @Override
            public void perform(UiController uiController, View view) {
                long endTime = System.currentTimeMillis() + millis;
                while (System.currentTimeMillis() < endTime) {
                    try {
                        onView(matcher).check(matches(isDisplayed()));
                        return;
                    } catch (Exception e) {
                        uiController.loopMainThreadForAtLeast(100);
                    }
                }
                throw new RuntimeException("Элемент не найден за " + millis + " мс");
            }
        };
    }
}

