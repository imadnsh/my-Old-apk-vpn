package com.safedk.android.internal;

import android.app.Application;
import android.content.ContentProvider;
import android.content.Context;
import com.safedk.android.SafeDK;
import com.safedk.android.utils.Logger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class DexBridge {
    private static final String TAG = "DexBridge";

    public static String generateString(String content) {
        return content;
    }

    public static Context getContext() {
        return SafeDK.getInstance().m25140m();
    }

    public static void appClassOnCreateBefore(Application app) {
        Logger.m26788d("SafeDKApplication", "onCreate");
        SafeDK.m25060a(app.getApplicationContext(), app);
    }

    public static void providerOnCreateBefore(ContentProvider provider) {
        Logger.m26788d(TAG, "Content Provider: onCreate (not active)");
    }
}
