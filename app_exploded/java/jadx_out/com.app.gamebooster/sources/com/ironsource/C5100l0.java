package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.ext.SdkExtensions;
import androidx.media3.common.PlaybackException;
import p000.AbstractC10379bz0;
import p000.AbstractC13106sj0;

/* renamed from: com.ironsource.l0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5100l0 {

    /* renamed from: a */
    public static final C5100l0 f35422a = new C5100l0();

    private C5100l0() {
    }

    @SuppressLint({"WrongConstant", "NewApi"})
    /* renamed from: a */
    public static final int m22221a() {
        int extensionVersion;
        if (Build.VERSION.SDK_INT < 30) {
            return 0;
        }
        try {
            extensionVersion = SdkExtensions.getExtensionVersion(PlaybackException.CUSTOM_ERROR_CODE_BASE);
            return extensionVersion;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return 0;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m22223b() {
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static final MeasurementManager m22222a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        if (Build.VERSION.SDK_INT < 30 || m22221a() < 4) {
            return null;
        }
        try {
            return AbstractC13106sj0.m34388d(context.getSystemService(AbstractC13106sj0.m34402r()));
        } catch (Exception unused) {
            return null;
        }
    }
}
