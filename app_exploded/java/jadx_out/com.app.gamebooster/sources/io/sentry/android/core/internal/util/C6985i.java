package io.sentry.android.core.internal.util;

import android.content.Context;
import com.adjust.sdk.Constants;
import io.sentry.ILogger;
import io.sentry.android.core.C6926T;
import io.sentry.util.AbstractC7386b;
import java.nio.charset.Charset;

/* renamed from: io.sentry.android.core.internal.util.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6985i {

    /* renamed from: g */
    public static final Charset f48084g = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final Context f48085a;

    /* renamed from: b */
    public final C6926T f48086b;

    /* renamed from: c */
    public final ILogger f48087c;

    /* renamed from: d */
    public final String[] f48088d;

    /* renamed from: e */
    public final String[] f48089e;

    /* renamed from: f */
    public final Runtime f48090f;

    public C6985i(Context context, ILogger iLogger, C6926T c6926t) {
        Runtime runtime = Runtime.getRuntime();
        this.f48085a = context;
        AbstractC7386b.m31279t(c6926t, "The BuildInfoProvider is required.");
        this.f48086b = c6926t;
        AbstractC7386b.m31279t(iLogger, "The Logger is required.");
        this.f48087c = iLogger;
        this.f48088d = new String[]{"/sbin/su", "/data/local/xbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/bin/su", "/system/app/Superuser.apk", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu"};
        this.f48089e = new String[]{"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su"};
        AbstractC7386b.m31279t(runtime, "The Runtime is required.");
        this.f48090f = runtime;
    }
}
