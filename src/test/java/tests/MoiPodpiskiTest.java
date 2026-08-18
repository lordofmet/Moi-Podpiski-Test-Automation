package tests;

import org.junit.Assert;
import org.junit.Test;
import pages.*;
import testdata.SubscriptionFactory;

public class MoiPodpiskiTest extends BaseTest {

    @Test
    public void testNavigationFromCatalogToMySubscriptions_ID2_1() {

        // ---------- PRECONDITION ----------
        mainPage.clickCatalogLink();

        // ---------- STEPS ----------
        MySubscriptionsPage mySubscriptionsPage = mainPage.clickMySubscriptionsLink();

        // ---------- ASSERT ----------
        Assert.assertTrue("Should be on My Subscriptions page",
                mySubscriptionsPage.getCurrentUrl().contains("/my_subscriptions"));
    }

    @Test
    public void testAddSubscriptionWithNegativePrice_ID3_13_ExpectedToFail() {

        // ---------- PRECONDITION ----------
        AddSubscriptionPage addSubscriptionPage = mainPage.clickAddManualSubscriptionButton();
        addSubscriptionPage.waitForUrlToContain("/add_manual_subscription");

        // ---------- STEPS ----------
        addSubscriptionPage.enterPrice("-50.0");
        addSubscriptionPage.clickAddButton();

        // ---------- ASSERT ----------

        Assert.assertEquals(
                "Subscription with negative price is restricted",
                "Цена должна быть больше 0",
                addSubscriptionPage.getPriceValidationMessage());
    }

    @Test
    public void testAddSubscriptionWithZeroPrice_ID3_14() {

        // ---------- PRECONDITION ----------
        AddSubscriptionPage addSubscriptionPage = mainPage.clickAddManualSubscriptionButton();
        addSubscriptionPage.waitForUrlToContain("/add_manual_subscription");

        // ---------- STEPS ----------
        addSubscriptionPage.enterPrice("0.0");
        addSubscriptionPage.clickAddButton();

        // ---------- ASSERT ----------

        Assert.assertEquals(
                "Browser validation error should not appear",
                "",
                addSubscriptionPage.getPriceValidationMessage());
    }

    @Test
    public void testAddSubscriptionWithMaxPrice_ID3_15() {

        // ---------- PRECONDITION ----------
        AddSubscriptionPage addSubscriptionPage = mainPage.clickAddManualSubscriptionButton();
        addSubscriptionPage.waitForUrlToContain("/add_manual_subscription");

        // ---------- STEPS ----------
        addSubscriptionPage.enterPrice("100000000000000000000000000000000000000"); //1e38
        addSubscriptionPage.clickAddButton();

        // ---------- ASSERT ----------

        Assert.assertEquals(
                "Browser validation error should not appear",
                "",
                addSubscriptionPage.getPriceValidationMessage());
    }

    @Test
    public void testAddSubscriptionWithBiggerThanMaxPrice_ID3_16_ExpectedToFail() {

        // ---------- PRECONDITION ----------
        AddSubscriptionPage addSubscriptionPage = mainPage.clickAddManualSubscriptionButton();
        addSubscriptionPage.waitForUrlToContain("/add_manual_subscription");

        // ---------- STEPS ----------
        addSubscriptionPage.enterName("More than max price sub");
        addSubscriptionPage.enterCategory("Category");
        addSubscriptionPage.enterDescription("Description");
        addSubscriptionPage.enterStartDate("24-03-2026");
        addSubscriptionPage.selectPeriodicity("Monthly");
        addSubscriptionPage.enterPrice("1000000000000000000000000000000000000000"); //1e39
        addSubscriptionPage.clickAddButton();

        // ---------- ASSERT ----------

        Assert.assertTrue("Validation error message should be displayed",
                addSubscriptionPage.getFlashMessage().contains("Цена больше максимально возможного значения"));
    }

    @Test
    public void testChangeNotificationSettings_ID4_1() {
        // ---------- PRECONDITION ----------
        SettingsPage settingsPage = mainPage.clickSettingsLink();
        settingsPage.waitForUrlToContain("/settings");

        // ---------- STEPS ----------
        settingsPage.selectNotificationTime("1 день");
        settingsPage.setEnableNotifications(true);
        settingsPage.clickSaveSettingsButton();

        // ---------- ASSERT ----------
        Assert.assertTrue("Success message should be displayed",
                settingsPage.getFlashMessage().contains("Настройки были сохранены"));
        Assert.assertEquals("Notification time should be '1 день'", "1 день",
                settingsPage.getSelectedNotificationTime());
        Assert.assertTrue("Notifications should be enabled", settingsPage.isNotificationsEnabled());
    }

    @Test
    public void testDisableNotifications_ID4_2() {
        // ---------- PRECONDITION ----------
        SettingsPage settingsPage = mainPage.clickSettingsLink();
        settingsPage.waitForUrlToContain("/settings");

        // ---------- STEPS ----------
        settingsPage.setEnableNotifications(false);
        settingsPage.clickSaveSettingsButton();

        // ---------- ASSERT ----------
        Assert.assertTrue("Success message should be displayed",
                settingsPage.getFlashMessage().contains("Настройки были сохранены"));
        Assert.assertTrue("Notifications should be enabled",
                settingsPage.isNotificationsDisabled());
    }

    @Test
    public void testEditSubscription_ID5_1() {

        // ---------- PRECONDITION ----------
        SubscriptionFactory factory = new SubscriptionFactory();
        factory.createSubscriptionToEdit(mainPage, "Edit Subscription Name", "2500");

        // ---------- STEPS ----------
        MySubscriptionsPage mySubscriptionsPage = mainPage.clickMySubscriptionsLink();
        mySubscriptionsPage.waitForUrlToContain("/my_subscriptions");
        EditSubscriptionPage editSubscriptionPage =
                mySubscriptionsPage.clickEditButton("Edit Subscription Name");

        String newName = "New (Edited) Subscription Name";
        String newPrice = "250.99";
        editSubscriptionPage.enterName(newName);
        editSubscriptionPage.enterPrice(newPrice);
        mySubscriptionsPage = editSubscriptionPage.clickSaveButton();

        // ---------- ASSERT ----------
        Assert.assertTrue("Success message should be displayed",
                mySubscriptionsPage.getFlashMessage().contains("Подписка была обновлена"));
        Assert.assertTrue("Fields of Subscription should be updated",
                mySubscriptionsPage.isSubscriptionUpdated(newName, newPrice));
    }

    @Test
    public void testAddSubscriptionFromCatalog_ID5_2() {
        // ---------- PRECONDITION ----------
        CatalogPage catalogPage = mainPage.clickCatalogLink();
        catalogPage.waitForUrlToContain("/catalogue");
        String subscriptionToAddToCart = "Amediateka";

        // ---------- STEPS ----------
        MySubscriptionsPage mySubscriptionsPage =
                catalogPage.clickAddButtonForSubscription(subscriptionToAddToCart);

        // ---------- ASSERT ----------
        Assert.assertTrue("Success message should be displayed",
                mySubscriptionsPage.getFlashMessage().contains("Успешно добавили подписку!"));
        mySubscriptionsPage = mainPage.clickMySubscriptionsLink();
        Assert.assertTrue("Subscription should be displayed on My Subscriptions page",
                mySubscriptionsPage.isSubscriptionDisplayed(subscriptionToAddToCart));
    }

    @Test
    public void testSubscriptionDelete_ID_5_3() {

        // ---------- PRECONDITION ----------
        SubscriptionFactory factory = new SubscriptionFactory();
        String subscriptionToDeleteName = "Subscription To Delete";
        factory.createSubscriptionToDelete(mainPage, subscriptionToDeleteName);

        // ---------- STEPS ----------
        MySubscriptionsPage mySubscriptionsPage = mainPage.clickMySubscriptionsLink();
        mySubscriptionsPage.waitForUrlToContain("/my_subscriptions");
        mySubscriptionsPage.clickDeleteButton(subscriptionToDeleteName);

        // ---------- ASSERT ----------
        Assert.assertFalse("Subscripton named \"Subscription To Delete\" is found",
                mySubscriptionsPage.isSubscriptionDisplayed(subscriptionToDeleteName));
    }

    @Test
    public void testFilterSubscriptionByCategory_ID_5_4() {
        // ---------- PRECONDITION ----------
        CatalogPage catalogPage = mainPage.clickCatalogLink();
        catalogPage.waitForUrlToContain("/catalogue");
        String filter = "Video";
        String referenceName = "Amediateka";

        // ---------- STEPS ----------
        catalogPage.selectSubscriptionFilter(filter);

        // ---------- ASSERT ----------
        Assert.assertTrue("Subscripton named 'Amediateka' not found",
                catalogPage.isSubscriptionDisplayed(referenceName));
    }

    @Test
    public void testSearchSubscriptionByName_ID_5_5() {
        // ---------- PRECONDITION ----------
        CatalogPage catalogPage = mainPage.clickCatalogLink();
        catalogPage.waitForUrlToContain("/catalogue");
        String searchRequest = "Amedia";
        String referenceName = "Amediateka";

        // ---------- STEPS ----------
        catalogPage.enterSearchQuery(searchRequest);
        catalogPage.pressEnterInSearchField();

        // ---------- ASSERT ----------
        Assert.assertTrue("Subscripton named 'Amediateka' not found",
                catalogPage.isSubscriptionDisplayed(referenceName));
    }

    @Test
    public void testAddSubscriptionWithEmptyCategory_ID5_8_ExpectedToFail() {
        //SubscriptionFactory factory = new SubscriptionFactory();
        //factory.createSubscriptionWithNoCategory(mainPage);

        // ---------- PRECONDITION ----------
        AddSubscriptionPage addSubscriptionPage = mainPage.clickAddManualSubscriptionButton();
        addSubscriptionPage.waitForUrlToContain("/add_manual_subscription");

        // ---------- STEPS ----------
        addSubscriptionPage.enterName("Empty Category Subscription");
        addSubscriptionPage.enterCategory("");
        addSubscriptionPage.enterDescription("Subscription Description");
        addSubscriptionPage.enterPrice("2500");
        addSubscriptionPage.enterStartDate("24-03-2026");
        addSubscriptionPage.selectPeriodicity("Monthly");

        addSubscriptionPage.clickAddButton();

        // ---------- ASSERT ----------
        MySubscriptionsPage mySubscriptionsPage = mainPage.clickMySubscriptionsLink();
        mySubscriptionsPage.waitForUrlToContain("/my_subscriptions");

        // 2 arg=true -> return false
        Assert.assertFalse(
                "Subscription with empty category should be restricted to add",
                mySubscriptionsPage.isSubscriptionDisplayed("Empty Category Subscription"));
    }

}
