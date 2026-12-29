package com.ironsource;

import com.ironsource.InterfaceC3733Yf;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Wf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface InterfaceC3697Wf {

    /* renamed from: com.ironsource.Wf$a */
    public static final class a {

        /* renamed from: a */
        private final InterfaceC3733Yf.a f30159a;

        /* renamed from: b */
        private boolean f30160b;

        public a(InterfaceC3733Yf.a aVar) {
            AbstractC10379bz0.m10865q(aVar, "onCancel");
            this.f30159a = aVar;
        }

        /* renamed from: a */
        public final void m20147a() {
            this.f30159a.cancel();
            this.f30160b = true;
        }

        /* renamed from: b */
        public final boolean m20148b() {
            return this.f30160b;
        }
    }

    /* renamed from: a */
    default <T> a m20146a(T t, long j, @InterfaceC3460Jb Function1 function1) {
        Runnable m20220b;
        AbstractC10379bz0.m10865q(t, "owner");
        AbstractC10379bz0.m10865q(function1, "block");
        m20220b = C3715Xf.m20220b(t, function1);
        return mo19993b(m20220b, j);
    }

    /* renamed from: a */
    a mo19992a(Runnable runnable, long j);

    /* renamed from: b */
    a mo19993b(@InterfaceC3460Jb Runnable runnable, long j);
}
