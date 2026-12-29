package com.safedk.android.analytics.brandsafety;

import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;

/* renamed from: com.safedk.android.analytics.brandsafety.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5624k {

    /* renamed from: a */
    String f40395a = null;

    /* renamed from: b */
    String f40396b = null;

    /* renamed from: c */
    long f40397c = 0;

    /* renamed from: d */
    int f40398d = 0;

    /* renamed from: e */
    int f40399e = 0;

    /* renamed from: f */
    BrandSafetyUtils.ScreenShotOrientation f40400f = null;

    /* renamed from: g */
    boolean f40401g = false;

    public C5624k(String str, String str2, long j, int i, int i2, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, boolean z) {
        m26503a(str, str2, j, i, i2, screenShotOrientation, z);
    }

    public C5624k(String str, String str2, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation) {
        m26503a(str, str2, 0L, 0, 0, screenShotOrientation, false);
    }

    /* renamed from: a */
    private void m26503a(String str, String str2, long j, int i, int i2, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, boolean z) {
        this.f40395a = str;
        this.f40396b = str2;
        this.f40397c = j;
        this.f40398d = i;
        this.f40399e = i2;
        this.f40400f = screenShotOrientation;
        this.f40401g = z;
    }

    /* renamed from: a */
    public float m26504a(int i) {
        return (this.f40398d * 100) / i;
    }

    public String toString() {
        return "fileName=" + this.f40396b + ", hashValue=" + this.f40395a;
    }
}
