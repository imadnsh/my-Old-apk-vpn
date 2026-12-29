package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.os.Bundle;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.NativeFinder;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledFuture;

/* renamed from: com.safedk.android.analytics.brandsafety.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5633t extends C5573c {

    /* renamed from: W */
    boolean f40542W;

    /* renamed from: X */
    boolean f40543X;

    /* renamed from: Y */
    boolean f40544Y;

    /* renamed from: Z */
    ScheduledFuture<?> f40545Z;

    /* renamed from: aa */
    ScheduledFuture<?> f40546aa;

    /* renamed from: ab */
    WeakReference<Activity> f40547ab;

    /* renamed from: ac */
    public NativeFinder.RunnableC5570a f40548ac;

    /* renamed from: ad */
    boolean f40549ad;

    /* renamed from: ae */
    long f40550ae;

    /* renamed from: af */
    long f40551af;

    /* renamed from: ag */
    float f40552ag;

    /* renamed from: ah */
    String f40553ah;

    /* renamed from: ai */
    boolean f40554ai;

    public C5633t(String[] strArr, String str, int i, String str2, Bundle bundle, String str3) {
        this(strArr, str, i, str2, bundle, str3, BrandSafetyUtils.AdType.NATIVE);
    }

    public C5633t(String str, long j) {
        super(str, j, BrandSafetyUtils.AdType.NATIVE);
        this.f40542W = false;
        this.f40543X = false;
        this.f40544Y = false;
        this.f40548ac = null;
        this.f40549ad = false;
        this.f40550ae = 0L;
        this.f40551af = 0L;
        this.f40552ag = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f40553ah = null;
        this.f40554ai = false;
    }

    public C5633t(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        this(str, str2, str3, screenShotOrientation, str4, str5, BrandSafetyUtils.AdType.NATIVE);
    }

    protected C5633t(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5, BrandSafetyUtils.AdType adType) {
        super(str, str2, str3, screenShotOrientation, str4, adType);
        this.f40542W = false;
        this.f40543X = false;
        this.f40544Y = false;
        this.f40548ac = null;
        this.f40549ad = false;
        this.f40550ae = 0L;
        this.f40551af = 0L;
        this.f40552ag = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f40553ah = null;
        this.f40554ai = false;
        this.f39162q = str5;
    }

    private C5633t(String[] strArr, String str, int i, String str2, Bundle bundle, String str3, BrandSafetyUtils.AdType adType) {
        super(strArr, i, bundle, null, str, null, BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED, adType);
        this.f40542W = false;
        this.f40543X = false;
        this.f40544Y = false;
        this.f40548ac = null;
        this.f40549ad = false;
        this.f40550ae = 0L;
        this.f40551af = 0L;
        this.f40552ag = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f40553ah = null;
        this.f40554ai = false;
        this.f40553ah = str2;
        if (str3 != null) {
            this.f39146L = str3;
        }
    }
}
