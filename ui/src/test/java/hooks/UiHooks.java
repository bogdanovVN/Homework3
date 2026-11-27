package hooks;

import Drivers.PlaywrightPageProvider;
import com.microsoft.playwright.Page;
import io.cucumber.java.Before;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;

@RequiredArgsConstructor
public class UiHooks {

    @Value("${ui.base.url}")
    private String baseUrl;

    public Page page;

    private final PlaywrightPageProvider pageProvider;

    @Before(value = "@ui", order = 1)
    public void preparePlaywrightInstance() {
        page = pageProvider.getPage();
        page.navigate(baseUrl);
    }
}