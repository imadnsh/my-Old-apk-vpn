package com.vungle.ads.internal.task;

import android.os.Bundle;
import android.os.Process;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.task.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6282f extends AbstractC6285i {

    /* renamed from: e */
    public static final String f42590e = "f";

    /* renamed from: a */
    public final C6281e f42591a;

    /* renamed from: b */
    public final InterfaceC6280d f42592b;

    /* renamed from: c */
    public final InterfaceC6283g f42593c;

    /* renamed from: d */
    public final InterfaceC6289m f42594d;

    public C6282f(C6281e c6281e, InterfaceC6280d interfaceC6280d, InterfaceC6283g interfaceC6283g, InterfaceC6289m interfaceC6289m) {
        AbstractC10379bz0.m10865q(c6281e, "jobinfo");
        AbstractC10379bz0.m10865q(interfaceC6280d, "creator");
        AbstractC10379bz0.m10865q(interfaceC6283g, "jobRunner");
        this.f42591a = c6281e;
        this.f42592b = interfaceC6280d;
        this.f42593c = interfaceC6283g;
        this.f42594d = interfaceC6289m;
    }

    @Override // com.vungle.ads.internal.task.AbstractC6285i
    /* renamed from: a */
    public final int mo27654a() {
        return this.f42591a.f42589e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC6289m interfaceC6289m = this.f42594d;
        if (interfaceC6289m != null) {
            try {
                int m28383a = ((C6284h) interfaceC6289m).m28383a(this.f42591a);
                Process.setThreadPriority(m28383a);
                boolean z = AbstractC6364w.f42790a;
                String str = f42590e;
                AbstractC10379bz0.m10864p(str, "TAG");
                AbstractC6363v.m28583a(str, "Setting process thread prio = " + m28383a + " for " + this.f42591a.m28378d());
            } catch (Throwable unused) {
                boolean z2 = AbstractC6364w.f42790a;
                String str2 = f42590e;
                AbstractC10379bz0.m10864p(str2, "TAG");
                AbstractC6363v.m28588b(str2, "Error on setting process thread priority");
            }
        }
        try {
            String m28378d = this.f42591a.m28378d();
            Bundle m28377c = this.f42591a.m28377c();
            boolean z3 = AbstractC6364w.f42790a;
            String str3 = f42590e;
            AbstractC10379bz0.m10864p(str3, "TAG");
            AbstractC6363v.m28583a(str3, "Start job " + m28378d + "Thread " + Thread.currentThread().getName());
            int mo28371a = ((C6291o) this.f42592b).m28385a(m28378d).mo28371a(m28377c, this.f42593c);
            AbstractC6363v.m28583a(str3, "On job finished " + m28378d + " with result " + mo28371a);
            if (mo28371a == 2) {
                this.f42591a.getClass();
            }
        } catch (Exception e) {
            boolean z4 = AbstractC6364w.f42790a;
            String str4 = f42590e;
            AbstractC10379bz0.m10864p(str4, "TAG");
            AbstractC6363v.m28588b(str4, "Cannot create job" + e.getLocalizedMessage());
        }
    }
}
