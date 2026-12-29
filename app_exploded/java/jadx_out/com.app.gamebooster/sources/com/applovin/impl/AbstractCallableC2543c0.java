package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.c0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractCallableC2543c0 implements Callable {

    /* renamed from: a */
    protected final C2782l f23371a;

    /* renamed from: b */
    protected final String f23372b;

    /* renamed from: c */
    protected final C2803p f23373c;

    /* renamed from: e */
    protected final AtomicBoolean f23375e = new AtomicBoolean();

    /* renamed from: d */
    private final Context f23374d = C2782l.m14609p();

    public AbstractCallableC2543c0(String str, C2782l c2782l) {
        this.f23372b = str;
        this.f23371a = c2782l;
        this.f23373c = c2782l.m14635Q();
    }

    /* renamed from: a */
    public Context m11866a() {
        return this.f23374d;
    }

    /* renamed from: a */
    public void m11867a(boolean z) {
        this.f23375e.set(z);
    }
}
