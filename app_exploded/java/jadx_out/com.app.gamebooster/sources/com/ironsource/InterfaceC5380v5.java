package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import kotlin.jvm.functions.Function1;
import p000.AbstractC13426uh0;
import p000.C11574jI1;

/* renamed from: com.ironsource.v5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface InterfaceC5380v5<T> extends InterfaceC5094kd {
    /* renamed from: b */
    void mo21260b(C3565P8 c3565p8);

    /* renamed from: c */
    String mo21261c();

    /* renamed from: d */
    InterfaceC5194n6 mo21262d();

    /* renamed from: i */
    Function1 mo21263i();

    /* renamed from: j */
    default boolean m24507j() {
        return mo21264k().exists();
    }

    /* renamed from: k */
    C3565P8 mo21264k();

    /* renamed from: l */
    InterfaceC3546O7 mo21265l();

    /* renamed from: m */
    default void m24508m() {
        mo21265l().mo19236a(this);
        if (mo21264k().exists()) {
            IronSourceStorageUtils.deleteFile(mo21264k());
        }
        try {
            mo21265l().mo19234a(mo21264k(), mo21262d().value(), 5, 5);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            mo21263i().invoke(new C11574jI1(AbstractC13426uh0.m34972o(e)));
        }
    }
}
