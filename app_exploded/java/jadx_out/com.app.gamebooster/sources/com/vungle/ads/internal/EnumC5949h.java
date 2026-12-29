package com.vungle.ads.internal;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import p000.AbstractC10379bz0;
import p000.AbstractC13190tB0;
import p000.Uv2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.vungle.ads.internal.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class EnumC5949h {

    /* renamed from: a */
    public static final C5891e f41817a;

    /* renamed from: b */
    public static final C5866d f41818b;

    /* renamed from: c */
    public static final C5945g f41819c;

    /* renamed from: d */
    public static final C5941f f41820d;

    /* renamed from: e */
    public static final C5862c f41821e;

    /* renamed from: f */
    public static final C5851b f41822f;

    /* renamed from: g */
    public static final C5846a f41823g;

    /* renamed from: h */
    public static final /* synthetic */ EnumC5949h[] f41824h;

    static {
        C5891e c5891e = new C5891e();
        f41817a = c5891e;
        C5866d c5866d = new C5866d();
        f41818b = c5866d;
        C5945g c5945g = new C5945g();
        f41819c = c5945g;
        C5941f c5941f = new C5941f();
        f41820d = c5941f;
        C5862c c5862c = new C5862c();
        f41821e = c5862c;
        C5851b c5851b = new C5851b();
        f41822f = c5851b;
        C5846a c5846a = new C5846a();
        f41823g = c5846a;
        f41824h = new EnumC5949h[]{c5891e, c5866d, c5945g, c5941f, c5862c, c5851b, c5846a};
    }

    public /* synthetic */ EnumC5949h(String str, int i, int i2) {
        this(str, i);
    }

    public static EnumC5949h valueOf(String str) {
        return (EnumC5949h) Enum.valueOf(EnumC5949h.class, str);
    }

    public static EnumC5949h[] values() {
        return (EnumC5949h[]) f41824h.clone();
    }

    /* renamed from: a */
    public final boolean m27797a() {
        return Uv2.m7484S(f41822f, f41823g).contains(this);
    }

    /* renamed from: a */
    public abstract boolean mo27619a(EnumC5949h enumC5949h);

    /* renamed from: b */
    public final EnumC5949h m27798b(EnumC5949h enumC5949h) {
        AbstractC10379bz0.m10865q(enumC5949h, "adState");
        if (this != enumC5949h && !mo27619a(enumC5949h)) {
            StringBuilder m17298a = AbstractC3251l.m17298a("Cannot transition from ");
            m17298a.append(name());
            m17298a.append(" to ");
            m17298a.append(enumC5949h.name());
            String sb = m17298a.toString();
            AbstractC13190tB0 abstractC13190tB0 = AbstractC6295u.f42610o;
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("AdInternal", "Illegal state transition", new IllegalStateException(sb));
        }
        return enumC5949h;
    }

    public EnumC5949h(String str, int i) {
    }
}
