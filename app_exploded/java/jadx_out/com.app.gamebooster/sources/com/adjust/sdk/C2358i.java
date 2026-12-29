package com.adjust.sdk;

/* renamed from: com.adjust.sdk.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2358i {

    /* renamed from: a */
    public final int f22939a;

    /* renamed from: b */
    public final int f22940b;

    /* renamed from: c */
    public final int f22941c;

    /* renamed from: d */
    public final long f22942d;

    /* renamed from: e */
    public final long f22943e;

    /* renamed from: f */
    public final String f22944f;

    /* renamed from: g */
    public final String f22945g;

    public C2358i(ActivityState activityState) {
        this.f22939a = -1;
        this.f22940b = -1;
        this.f22941c = -1;
        this.f22942d = -1L;
        this.f22943e = -1L;
        this.f22944f = null;
        this.f22945g = null;
        if (activityState == null) {
            return;
        }
        this.f22939a = activityState.eventCount;
        this.f22940b = activityState.sessionCount;
        this.f22941c = activityState.subsessionCount;
        this.f22942d = activityState.timeSpent;
        this.f22943e = activityState.sessionLength;
        this.f22944f = activityState.uuid;
        this.f22945g = activityState.pushToken;
    }
}
