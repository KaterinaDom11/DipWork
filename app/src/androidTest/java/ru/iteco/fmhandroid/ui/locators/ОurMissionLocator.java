package ru.iteco.fmhandroid.ui.locators;

import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.hamcrest.Matchers.allOf;

import android.view.View;

import org.hamcrest.Matcher;

import ru.iteco.fmhandroid.R;

public class ОurMissionLocator {

    public static final Matcher<View> BUTTEFLY = //кнопка бабочка
            withId(R.id.our_mission_image_button);

    public static final Matcher<View> TITLE_MISSION = //заголовок
            withId(R.id.our_mission_title_text_view);
    public static final Matcher<View> TEXT_TWO =
            allOf(withId(R.id.our_mission_item_title_text_view), withText("Хоспис в своем истинном понимании - это творчество"),
                    isDisplayed());

    public static final Matcher<View> DESCRIPTION_TWO =
            allOf(withId(R.id.our_mission_item_description_text_view), withText("Нет шаблона и стандарта, есть только дух, который живет в разных домах по-разному. Но всегда он добрый, любящий и помогающий."),
                    isDisplayed());
}
