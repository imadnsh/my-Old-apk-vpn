package com.ironsource;

import android.content.Context;
import com.ironsource.C5115lf;
import com.ironsource.environment.NetworkStateReceiver;

/* renamed from: com.ironsource.bf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface InterfaceC4922bf {
    /* renamed from: a */
    static /* synthetic */ void m21249a(InterfaceC4922bf interfaceC4922bf, Runnable runnable, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postOnUIThread");
        }
        if ((i & 2) != 0) {
            j = 0;
        }
        interfaceC4922bf.mo21133a(runnable, j);
    }

    /* renamed from: a */
    InterfaceC3528N7 mo21124a();

    /* renamed from: a */
    NetworkStateReceiver mo21125a(Context context, InterfaceC3730Yc interfaceC3730Yc);

    /* renamed from: a */
    C5115lf mo21126a(Context context, String str);

    /* renamed from: a */
    String mo21127a(Context context);

    /* renamed from: a */
    void mo21128a(long j, C5115lf.a aVar);

    /* renamed from: a */
    void mo21129a(Context context, NetworkStateReceiver networkStateReceiver);

    /* renamed from: a */
    void mo21130a(C3665V1 c3665v1);

    /* renamed from: a */
    void mo21131a(EnumC3732Ye enumC3732Ye);

    /* renamed from: a */
    void mo21132a(Runnable runnable);

    /* renamed from: a */
    void mo21133a(Runnable runnable, long j);

    /* renamed from: a */
    void mo21134a(String str, String str2);

    /* renamed from: b */
    void mo21135b();

    /* renamed from: b */
    void mo21136b(Runnable runnable);

    /* renamed from: b */
    boolean mo21137b(Context context);

    /* renamed from: c */
    C5366ua mo21138c();

    /* renamed from: c */
    String mo21139c(Context context);

    /* renamed from: c */
    void mo21140c(@InterfaceC3460Jb Runnable runnable);

    @InterfaceC3460Jb
    /* renamed from: d */
    void mo21141d(Context context);

    /* renamed from: d */
    void mo21142d(Runnable runnable);

    /* renamed from: d */
    boolean mo21143d();

    /* renamed from: e */
    void mo21144e();

    /* renamed from: f */
    void mo21145f();

    /* renamed from: g */
    void mo21146g();

    /* renamed from: h */
    void mo21147h();

    /* renamed from: i */
    C5198na mo21148i();
}
