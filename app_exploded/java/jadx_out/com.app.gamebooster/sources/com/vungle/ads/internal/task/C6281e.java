package com.vungle.ads.internal.task;

import android.os.Bundle;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.task.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6281e implements Cloneable {

    /* renamed from: a */
    public final String f42585a;

    /* renamed from: b */
    public boolean f42586b;

    /* renamed from: c */
    public long f42587c;

    /* renamed from: d */
    public Bundle f42588d;

    /* renamed from: e */
    public int f42589e;

    public C6281e(String str) {
        AbstractC10379bz0.m10865q(str, "jobTag");
        this.f42585a = str;
        this.f42588d = new Bundle();
        this.f42589e = 2;
    }

    /* renamed from: a */
    public final C6281e m28375a(boolean z) {
        this.f42586b = z;
        return this;
    }

    /* renamed from: b */
    public final long m28376b() {
        return this.f42587c;
    }

    /* renamed from: c */
    public final Bundle m28377c() {
        return this.f42588d;
    }

    public final Object clone() {
        return super.clone();
    }

    /* renamed from: d */
    public final String m28378d() {
        return this.f42585a;
    }

    /* renamed from: e */
    public final int m28379e() {
        return this.f42589e;
    }

    /* renamed from: f */
    public final boolean m28380f() {
        return this.f42586b;
    }

    /* renamed from: g */
    public final void m28381g() {
        this.f42587c = 0L;
    }

    /* renamed from: h */
    public final C6281e m28382h() {
        this.f42589e = 0;
        return this;
    }

    /* renamed from: a */
    public final C6281e m28374a(Bundle bundle) {
        AbstractC10379bz0.m10865q(bundle, HandleInvocationsFromAdViewer.KEY_EXTRAS);
        this.f42588d = bundle;
        return this;
    }

    /* renamed from: a */
    public final C6281e m28373a() {
        try {
            Object clone = super.clone();
            AbstractC10379bz0.m10863o(clone, "null cannot be cast to non-null type com.vungle.ads.internal.task.JobInfo");
            return (C6281e) clone;
        } catch (CloneNotSupportedException e) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("JobInfo", "Cannot copy JobInfo " + this, e);
            return null;
        }
    }
}
