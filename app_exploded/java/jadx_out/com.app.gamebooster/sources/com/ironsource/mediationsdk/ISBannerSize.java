package com.ironsource.mediationsdk;

import android.content.Context;
import com.ironsource.C5089k8;
import com.ironsource.C5208o1;
import com.ironsource.C5356u0;
import com.safedk.android.internal.C5651d;
import com.unity3d.mediation.LevelPlayAdSize;
import com.vungle.ads.internal.protos.Sdk;
import p000.AbstractC10379bz0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class ISBannerSize {

    /* renamed from: a */
    private final int f36115a;

    /* renamed from: b */
    private final int f36116b;

    /* renamed from: c */
    private final String f36117c;

    /* renamed from: d */
    private boolean f36118d;

    /* renamed from: e */
    C5089k8 f36119e;
    public static final ISBannerSize BANNER = C5166j.m22782a("BANNER", Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
    public static final ISBannerSize LARGE = C5166j.m22782a(C5166j.f36413b, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 90);
    public static final ISBannerSize RECTANGLE = C5166j.m22782a(C5166j.f36414c, C5651d.f40912a, 250);

    /* renamed from: f */
    protected static final ISBannerSize f36114f = C5166j.m22781a();
    public static final ISBannerSize SMART = C5166j.m22782a(C5166j.f36416e, 0, 0);

    public ISBannerSize(int i, int i2) {
        this(C5166j.f36417f, i, i2);
    }

    public static int getMaximalAdaptiveHeight(int i) {
        return C5166j.m22796b(i);
    }

    /* renamed from: a */
    public void m22446a(C5089k8 c5089k8) {
        if (C5166j.m22795a(c5089k8, this.f36115a, this.f36116b)) {
            this.f36119e = c5089k8;
        }
    }

    public String getDescription() {
        return this.f36117c;
    }

    public int getHeight() {
        return this.f36116b;
    }

    public int getWidth() {
        return this.f36115a;
    }

    public boolean isAdaptive() {
        return this.f36118d;
    }

    public boolean isSmart() {
        return this.f36117c.equals(C5166j.f36416e);
    }

    public void setAdaptive(boolean z) {
        this.f36118d = z;
    }

    public LevelPlayAdSize toLevelPlayAdSize(Context context) {
        if (isAdaptive()) {
            Integer valueOf = Integer.valueOf(this.f36119e.m22190d());
            AbstractC10379bz0.m10865q(context, "context");
            return new C5208o1(new C5356u0()).m23196a(context, valueOf);
        }
        String description = getDescription();
        description.getClass();
        switch (description) {
            case "RECTANGLE":
            case "MEDIUM_RECTANGLE":
                return LevelPlayAdSize.MEDIUM_RECTANGLE;
            case "LARGE":
                return LevelPlayAdSize.LARGE;
            case "BANNER":
                return LevelPlayAdSize.BANNER;
            case "CUSTOM":
                return LevelPlayAdSize.createCustomSize(this.f36115a, this.f36116b);
            default:
                return LevelPlayAdSize.BANNER;
        }
    }

    public ISBannerSize(String str, int i, int i2) {
        this.f36117c = str;
        this.f36115a = i;
        this.f36116b = i2;
        this.f36119e = new C5089k8(i, i2);
    }
}
