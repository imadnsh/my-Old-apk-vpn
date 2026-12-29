package com.onesignal.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Keep;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC6490eM;
import p000.E12;
import p000.InterfaceC9864Wl0;
import p000.LV1;
import p000.PS0;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m32050d2 = {"Lcom/onesignal/common/AndroidUtils;", "", "<init>", "()V", "Ljava/lang/Class;", "_class", "", "opaqueHasClass", "(Ljava/lang/Class;)Z", "a", "com.onesignal.core"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidUtils {

    /* renamed from: a */
    public static final AndroidUtils f38450a = new AndroidUtils();

    /* renamed from: b */
    public static final int f38451b = Build.VERSION.SDK_INT;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.onesignal.common.AndroidUtils$a */
    public static final class EnumC5472a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC5472a[] $VALUES;
        public static final a Companion;
        public static final EnumC5472a DATA;
        public static final EnumC5472a HTTP;
        public static final EnumC5472a HTTPS;
        private final String text;

        /* renamed from: com.onesignal.common.AndroidUtils$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        static {
            EnumC5472a enumC5472a = new EnumC5472a("DATA", 0, "data");
            DATA = enumC5472a;
            EnumC5472a enumC5472a2 = new EnumC5472a("HTTPS", 1, "https");
            HTTPS = enumC5472a2;
            EnumC5472a enumC5472a3 = new EnumC5472a("HTTP", 2, C5614g.f40092e);
            HTTP = enumC5472a3;
            EnumC5472a[] enumC5472aArr = {enumC5472a, enumC5472a2, enumC5472a3};
            $VALUES = enumC5472aArr;
            $ENTRIES = LV1.m4405s(enumC5472aArr);
            Companion = new a(null);
        }

        private EnumC5472a(String str, int i, String str2) {
            this.text = str2;
        }

        public static EnumC5472a valueOf(String str) {
            return (EnumC5472a) Enum.valueOf(EnumC5472a.class, str);
        }

        public static EnumC5472a[] values() {
            return (EnumC5472a[]) $VALUES.clone();
        }
    }

    private AndroidUtils() {
    }

    /* renamed from: a */
    public static String m24979a(Context context) {
        Integer num;
        AbstractC10379bz0.m10865q(context, "context");
        try {
            num = Integer.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            num = null;
        }
        if (num != null) {
            return num.toString();
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m24980b(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        Bundle m24981c = m24981c(context);
        if (m24981c != null) {
            return m24981c.getBoolean(str);
        }
        return false;
    }

    /* renamed from: c */
    public static Bundle m24981c(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            AbstractC10379bz0.m10864p(applicationInfo, "getApplicationInfo(...)");
            return applicationInfo.metaData;
        } catch (PackageManager.NameNotFoundException e) {
            PS0.m5635b("Manifest application info not found", e);
            return null;
        }
    }

    /* renamed from: d */
    public static String m24982d(Context context, String str, String str2) {
        AbstractC10379bz0.m10865q(context, "context");
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(str, "string", context.getPackageName());
        return identifier != 0 ? resources.getString(identifier) : str2;
    }

    /* renamed from: e */
    public static boolean m24983e(String str, boolean z, InterfaceC9864Wl0 interfaceC9864Wl0) {
        AbstractC10379bz0.m10865q(str, AdaptyUiEventListener.PERMISSION);
        try {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
            AbstractC10379bz0.m10862n(context);
            PackageManager packageManager = context.getPackageManager();
            Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
            AbstractC10379bz0.m10862n(context2);
            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 4096);
            AbstractC10379bz0.m10864p(packageInfo, "getPackageInfo(...)");
            String[] strArr = packageInfo.requestedPermissions;
            AbstractC10379bz0.m10864p(strArr, "requestedPermissions");
            if (Uv2.m7484S(Arrays.copyOf(strArr, strArr.length)).contains(str)) {
                if (!z) {
                    return true;
                }
                Context context3 = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
                AbstractC10379bz0.m10862n(context3);
                if (AbstractC6490eM.m29076n(context3, str) != -1) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: f */
    public static boolean m24984f(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        boolean z = activity.getWindow().getDecorView().getApplicationWindowToken() != null;
        View decorView = activity.getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView, "getDecorView(...)");
        return z && (decorView.getRootWindowInsets() != null);
    }

    /* renamed from: g */
    public static boolean m24985g(String str) {
        if (str == null) {
            return false;
        }
        Pattern compile = Pattern.compile("^[0-9]");
        AbstractC10379bz0.m10864p(compile, "compile(...)");
        return !compile.matcher(str).matches();
    }

    /* renamed from: h */
    public static Intent m24986h(Uri uri) {
        Intent makeMainSelectorActivity;
        EnumC5472a enumC5472a = null;
        if (uri.getScheme() != null) {
            EnumC5472a.a aVar = EnumC5472a.Companion;
            String scheme = uri.getScheme();
            aVar.getClass();
            EnumC5472a[] values = EnumC5472a.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                EnumC5472a enumC5472a2 = values[i];
                if (E12.m1726m0(enumC5472a2.text, scheme, true)) {
                    enumC5472a = enumC5472a2;
                    break;
                }
                i++;
            }
        }
        if (enumC5472a == null) {
            enumC5472a = EnumC5472a.HTTP;
            String uri2 = uri.toString();
            AbstractC10379bz0.m10864p(uri2, "toString(...)");
            if (!AbstractC13814x12.m35631y0(uri2, "://", false)) {
                uri = Uri.parse(AbstractC5606d.f39679v + uri);
                AbstractC10379bz0.m10864p(uri, "parse(...)");
            }
        }
        int i2 = AbstractC5473a.f38452a[enumC5472a.ordinal()];
        if (i2 != 1) {
            makeMainSelectorActivity = (i2 == 2 || i2 == 3) ? new Intent("android.intent.action.VIEW", uri) : new Intent("android.intent.action.VIEW", uri);
        } else {
            makeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER");
            AbstractC10379bz0.m10864p(makeMainSelectorActivity, "makeMainSelectorActivity(...)");
            makeMainSelectorActivity.setData(uri);
        }
        makeMainSelectorActivity.addFlags(268435456);
        return makeMainSelectorActivity;
    }

    @Keep
    public final boolean opaqueHasClass(Class<?> _class) {
        AbstractC10379bz0.m10865q(_class, "_class");
        return true;
    }
}
