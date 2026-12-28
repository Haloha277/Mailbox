package com.mailbox.client;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;

import androidx.browser.customtabs.CustomTabsIntent;

/**
 * Opens the hosted MailBox PWA in the system browser's Custom Tab.
 * Using the browser preserves normal web authentication behavior.
 */
public final class MainActivity extends Activity {
    private static final Uri MAILBOX_URL =
            Uri.parse("https://mailbox-six-plum.vercel.app/");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        CustomTabsIntent customTabsIntent = new CustomTabsIntent.Builder()
                .setShowTitle(false)
                .build();

        customTabsIntent.launchUrl(this, MAILBOX_URL);
        finish();
    }
}
