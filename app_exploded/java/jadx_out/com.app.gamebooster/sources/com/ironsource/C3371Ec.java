package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Ec */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3371Ec {

    /* renamed from: e */
    public static final a f28340e = new a(null);

    /* renamed from: f */
    private static volatile C3371Ec f28341f;

    /* renamed from: a */
    private C4959de f28342a;

    /* renamed from: b */
    private final AtomicBoolean f28343b;

    /* renamed from: c */
    private String f28344c;

    /* renamed from: d */
    private C4949d4 f28345d;

    /* renamed from: com.ironsource.Ec$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C3371Ec m18227a() {
            C3371Ec c3371Ec;
            C3371Ec c3371Ec2 = C3371Ec.f28341f;
            if (c3371Ec2 != null) {
                return c3371Ec2;
            }
            synchronized (this) {
                c3371Ec = C3371Ec.f28341f;
                if (c3371Ec == null) {
                    c3371Ec = new C3371Ec(null);
                    C3371Ec.f28341f = c3371Ec;
                }
            }
            return c3371Ec;
        }

        private a() {
        }

        /* renamed from: a */
        public final InterfaceC5123m1 m18228a(IronSource.EnumC5137a enumC5137a) {
            AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
            C3371Ec c3371Ec = C3371Ec.f28341f;
            C4949d4 m18222b = c3371Ec != null ? c3371Ec.m18222b() : null;
            C3371Ec c3371Ec2 = C3371Ec.f28341f;
            C4959de m18224e = c3371Ec2 != null ? c3371Ec2.m18224e() : null;
            if (m18222b != null && m18224e != null) {
                return new C3290A3(m18222b, m18224e, enumC5137a);
            }
            return new C5436y5();
        }
    }

    public /* synthetic */ C3371Ec(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: d */
    public static final C3371Ec m18218d() {
        return f28340e.m18227a();
    }

    /* renamed from: b */
    public final C4949d4 m18222b() {
        return this.f28345d;
    }

    /* renamed from: c */
    public final AtomicBoolean m18223c() {
        return this.f28343b;
    }

    /* renamed from: e */
    public final C4959de m18224e() {
        return this.f28342a;
    }

    /* renamed from: f */
    public final String m18225f() {
        return this.f28344c;
    }

    /* renamed from: g */
    public final void m18226g() {
        this.f28343b.set(true);
    }

    private C3371Ec() {
        this.f28343b = new AtomicBoolean(false);
        this.f28344c = "";
    }

    /* renamed from: a */
    public final void m18220a(C4959de c4959de) {
        this.f28342a = c4959de;
    }

    /* renamed from: a */
    public final void m18221a(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f28344c = str;
    }

    /* renamed from: a */
    public final void m18219a(C4949d4 c4949d4) {
        this.f28345d = c4949d4;
    }
}
