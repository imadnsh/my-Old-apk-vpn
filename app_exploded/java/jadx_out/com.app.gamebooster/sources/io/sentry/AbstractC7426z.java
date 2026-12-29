package io.sentry;

import java.io.File;

/* renamed from: io.sentry.z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC7426z {

    /* renamed from: a */
    public final InterfaceC7182h0 f49530a;

    /* renamed from: b */
    public final ILogger f49531b;

    /* renamed from: c */
    public final long f49532c;

    /* renamed from: d */
    public final C7246m3 f49533d;

    public AbstractC7426z(InterfaceC7182h0 interfaceC7182h0, ILogger iLogger, long j, int i) {
        this.f49530a = interfaceC7182h0;
        this.f49531b = iLogger;
        this.f49532c = j;
        this.f49533d = new C7246m3(new C7222j(i));
    }

    /* renamed from: a */
    public abstract boolean mo30446a(String str);

    /* renamed from: b */
    public abstract void mo30447b(File file, C6826L c6826l);
}
