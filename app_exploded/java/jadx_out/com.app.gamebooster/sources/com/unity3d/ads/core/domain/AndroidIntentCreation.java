package com.unity3d.ads.core.domain;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rH\u0096\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J$\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidIntentCreation;", "Lcom/unity3d/ads/core/domain/IntentCreation;", "contextProvider", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)V", "invoke", "Landroid/content/Intent;", "url", "", "packageName", "action", HandleInvocationsFromAdViewer.KEY_EXTRAS, "", "", "launchIntentFor", "implicitIntent", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidIntentCreation implements IntentCreation {
    private final ApplicationContextProvider contextProvider;

    public AndroidIntentCreation(ApplicationContextProvider applicationContextProvider) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        this.contextProvider = applicationContextProvider;
    }

    private final Intent implicitIntent(String url, String packageName, String action) {
        Intent intent = new Intent();
        if (packageName != null) {
            if (packageName.length() <= 0) {
                packageName = null;
            }
            if (packageName != null) {
                intent.setPackage(packageName);
            }
        }
        if (action != null) {
            if (action.length() <= 0) {
                action = null;
            }
            if (action != null) {
                intent.setAction(action);
            }
        }
        if (url.length() <= 0) {
            url = null;
        }
        if (url != null) {
            Uri parse = Uri.parse(url);
            AbstractC10379bz0.m10864p(parse, "parse(this)");
            intent.setData(parse);
        }
        return intent;
    }

    private final Intent launchIntentFor(String packageName) {
        Object m34972o;
        PackageManager packageManager;
        try {
            Context applicationContext = this.contextProvider.getApplicationContext();
            m34972o = (applicationContext == null || (packageManager = applicationContext.getPackageManager()) == null) ? null : packageManager.getLaunchIntentForPackage(packageName);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        return (Intent) (m34972o instanceof C11411iI1 ? null : m34972o);
    }

    @Override // com.unity3d.ads.core.domain.IntentCreation
    public Intent invoke(String url, String packageName, String action, Map<String, ? extends Object> extras) {
        AbstractC10379bz0.m10865q(url, "url");
        Intent intent = null;
        if (packageName != null) {
            String str = (url.length() != 0 || packageName.length() <= 0) ? null : packageName;
            if (str != null) {
                intent = launchIntentFor(str);
            }
        }
        if (intent == null) {
            intent = implicitIntent(url, packageName, action);
        }
        if (extras != null) {
            for (Map.Entry<String, ? extends Object> entry : extras.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    intent.putExtra(key, (String) value);
                } else if (value instanceof Integer) {
                    intent.putExtra(key, ((Number) value).intValue());
                } else if (value instanceof Boolean) {
                    intent.putExtra(key, ((Boolean) value).booleanValue());
                } else if (value instanceof Float) {
                    intent.putExtra(key, ((Number) value).floatValue());
                } else if (value instanceof Double) {
                    intent.putExtra(key, ((Number) value).doubleValue());
                }
            }
        }
        return intent;
    }
}
