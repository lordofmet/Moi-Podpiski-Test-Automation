package testdata;

import pages.AddSubscriptionPage;
import pages.MainPage;
import pages.MySubscriptionsPage;

public class SubscriptionFactory {

    public void createSubscriptionToEdit(MainPage mainPage,
                                                        String name,
                                                        String price)
    {

        AddSubscriptionPage addSubscriptionPage = mainPage.clickAddManualSubscriptionButton();
        addSubscriptionPage.enterName(name);
        addSubscriptionPage.enterCategory("Edit Subscription Category");
        addSubscriptionPage.enterDescription("Edit Subscription Description");
        addSubscriptionPage.enterPrice(price);
        addSubscriptionPage.enterStartDate("24-03-2026");
        addSubscriptionPage.selectPeriodicity("Monthly");

        addSubscriptionPage.clickAddButton();

    }

    public void createSubscriptionToDelete(MainPage mainPage,
                                         String name)
    {

        AddSubscriptionPage addSubscriptionPage = mainPage.clickAddManualSubscriptionButton();
        addSubscriptionPage.enterName(name);
        addSubscriptionPage.enterCategory("Edit Subscription Category");
        addSubscriptionPage.enterDescription("Edit Subscription Description");
        addSubscriptionPage.enterPrice("2500");
        addSubscriptionPage.enterStartDate("24-03-2026");
        addSubscriptionPage.selectPeriodicity("Monthly");

        addSubscriptionPage.clickAddButton();

    }

    public void createSubscriptionWithNoCategory(MainPage mainPage)
    {

        AddSubscriptionPage addSubscriptionPage = mainPage.clickAddManualSubscriptionButton();
        addSubscriptionPage.enterName("Empty Category Subscription");
        addSubscriptionPage.enterCategory("");
        addSubscriptionPage.enterDescription("Subscription Description");
        addSubscriptionPage.enterPrice("2500");
        addSubscriptionPage.enterStartDate("24-03-2026");
        addSubscriptionPage.selectPeriodicity("Monthly");

        addSubscriptionPage.clickAddButton();

    }

}
