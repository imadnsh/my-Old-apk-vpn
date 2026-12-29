package com.adapty.internal.data.cloud;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.media3.common.C1848C;
import com.adapty.internal.utils.Logger;
import com.adapty.internal.utils.Logger$log$1;
import com.adapty.models.AdaptyWebPresentation;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC0411GI;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C0954OI;
import p000.C11411iI1;

@Metadata(m32049d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u0018*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/BrowserLauncher;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "url", "LTi2;", "openInAppBrowser", "(Landroid/content/Context;Landroid/net/Uri;)V", "openExternalBrowser", "", "getCustomTabsPackage", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "getBrowserPackage", "Landroid/content/Intent;", "createBrowsableIntent", "(Landroid/net/Uri;)Landroid/content/Intent;", "Landroid/content/pm/PackageManager;", "intent", "Landroid/content/pm/ResolveInfo;", "resolveDefaultActivity", "(Landroid/content/pm/PackageManager;Landroid/content/Intent;)Landroid/content/pm/ResolveInfo;", "", "queryIntentActivities", "(Landroid/content/pm/PackageManager;Landroid/content/Intent;)Ljava/util/List;", "Lcom/adapty/models/AdaptyWebPresentation;", "presentation", "openUrl", "(Landroid/content/Context;Landroid/net/Uri;Lcom/adapty/models/AdaptyWebPresentation;)V", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class BrowserLauncher {
    private final Intent createBrowsableIntent(Uri url) {
        Intent intent = new Intent("android.intent.action.VIEW", url);
        intent.addCategory("android.intent.category.BROWSABLE");
        return intent;
    }

    private final String getBrowserPackage(Context context, Uri url) {
        Object m34972o;
        Object obj;
        ActivityInfo activityInfo;
        ActivityInfo activityInfo2;
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent createBrowsableIntent = createBrowsableIntent(url);
            AbstractC10379bz0.m10864p(packageManager, "pm");
            ResolveInfo resolveDefaultActivity = resolveDefaultActivity(packageManager, createBrowsableIntent);
            if (resolveDefaultActivity == null || (activityInfo2 = resolveDefaultActivity.activityInfo) == null || (m34972o = activityInfo2.packageName) == null || m34972o.equals("android")) {
                m34972o = null;
            }
            if (m34972o == null) {
                Iterator<T> it = queryIntentActivities(packageManager, createBrowsableIntent).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    ActivityInfo activityInfo3 = ((ResolveInfo) obj).activityInfo;
                    if (!AbstractC10379bz0.m10859k(activityInfo3 != null ? activityInfo3.packageName : null, "android")) {
                        break;
                    }
                }
                ResolveInfo resolveInfo = (ResolveInfo) obj;
                m34972o = (resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null) ? null : activityInfo.packageName;
            }
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        return (String) (m34972o instanceof C11411iI1 ? null : m34972o);
    }

    private final String getCustomTabsPackage(Context context, Uri url) {
        Object m34972o;
        String str;
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent createBrowsableIntent = createBrowsableIntent(url);
            AbstractC10379bz0.m10864p(packageManager, "pm");
            List<ResolveInfo> queryIntentActivities = queryIntentActivities(packageManager, createBrowsableIntent);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = queryIntentActivities.iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                if (activityInfo == null || (str = activityInfo.packageName) == null || str.equals("android")) {
                    str = null;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            m34972o = AbstractC0411GI.m2545b(context, arrayList, false);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        return (String) (m34972o instanceof C11411iI1 ? null : m34972o);
    }

    private final void openExternalBrowser(Context context, Uri url) {
        Intent createBrowsableIntent = createBrowsableIntent(url);
        if (!(context instanceof Activity)) {
            createBrowsableIntent.addFlags(268435456);
        }
        String browserPackage = getBrowserPackage(context, url);
        if (browserPackage != null) {
            createBrowsableIntent.setPackage(browserPackage);
        }
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, createBrowsableIntent);
        } catch (Throwable unused) {
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
            if (logger.canLog(adaptyLogLevel.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel, "Couldn't find an app that can process this url", logger.getLogExecutor());
            }
        }
    }

    private final void openInAppBrowser(Context context, Uri url) {
        try {
            String customTabsPackage = getCustomTabsPackage(context, url);
            if (customTabsPackage != null) {
                CustomTabsIntent m5191a = new C0954OI().m5191a();
                m5191a.intent.setPackage(customTabsPackage);
                m11216x5025ccdc(m5191a, context, url);
            } else {
                Logger logger = Logger.INSTANCE;
                AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.WARN;
                if (logger.canLog(adaptyLogLevel.value)) {
                    logger.getLogExecutor().execute(new Logger$log$1(adaptyLogLevel, "No Custom Tabs browser found, falling back to external browser"));
                }
                openExternalBrowser(context, url);
            }
        } catch (Throwable th) {
            Logger logger2 = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel2 = AdaptyLogLevel.WARN;
            if (logger2.canLog(adaptyLogLevel2.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel2, AbstractC8323vk.m35202m("In-app browser failed, falling back to external browser: ", th.getMessage()), logger2.getLogExecutor());
            }
            openExternalBrowser(context, url);
        }
    }

    private final List<ResolveInfo> queryIntentActivities(PackageManager packageManager, Intent intent) {
        PackageManager.ResolveInfoFlags of;
        List<ResolveInfo> queryIntentActivities;
        if (Build.VERSION.SDK_INT < 33) {
            List<ResolveInfo> queryIntentActivities2 = packageManager.queryIntentActivities(intent, 0);
            AbstractC10379bz0.m10864p(queryIntentActivities2, "{\n            @Suppress(…ties(intent, 0)\n        }");
            return queryIntentActivities2;
        }
        of = PackageManager.ResolveInfoFlags.of(0L);
        queryIntentActivities = packageManager.queryIntentActivities(intent, of);
        AbstractC10379bz0.m10864p(queryIntentActivities, "{\n            queryInten…nfoFlags.of(0))\n        }");
        return queryIntentActivities;
    }

    private final ResolveInfo resolveDefaultActivity(PackageManager packageManager, Intent intent) {
        PackageManager.ResolveInfoFlags of;
        ResolveInfo resolveActivity;
        if (Build.VERSION.SDK_INT < 33) {
            return packageManager.resolveActivity(intent, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
        }
        of = PackageManager.ResolveInfoFlags.of(65536L);
        resolveActivity = packageManager.resolveActivity(intent, of);
        return resolveActivity;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        com.safedk.android.utils.Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* renamed from: safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91 */
    public static void m11216x5025ccdc(CustomTabsIntent p0, Context p1, Uri p2) {
        com.safedk.android.utils.Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V");
        if (p2 == null) {
            return;
        }
        p0.launchUrl(p1, p2);
    }

    public final void openUrl(Context context, Uri url, AdaptyWebPresentation presentation) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(url, "url");
        AbstractC10379bz0.m10865q(presentation, "presentation");
        if (presentation instanceof AdaptyWebPresentation.InAppBrowser) {
            openInAppBrowser(context, url);
        } else if (presentation instanceof AdaptyWebPresentation.ExternalBrowser) {
            openExternalBrowser(context, url);
        }
    }
}
