package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᔄ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4424 {

    /* renamed from: ﻛ */
    public static C4424 f32817;

    /* renamed from: ﾒ */
    public final ArrayList f32820 = new ArrayList();

    /* renamed from: ﾇ */
    public final ArrayList f32819 = new ArrayList();

    /* renamed from: ｋ */
    public final C4461 f32818 = new C4461(this);

    static {
        StringFog.decrypt("nsdB28NKqna62krRyU+1ervYRtzJ\n", "ya4vv6w95h8=\n");
    }

    /* renamed from: ﾒ */
    public static synchronized C4424 m20767() {
        C4424 c4424;
        synchronized (C4424.class) {
            try {
                if (f32817 == null) {
                    f32817 = new C4424();
                }
                c4424 = f32817;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4424;
    }

    /* renamed from: ﾇ */
    public final void m20768(InterfaceC3858k1 interfaceC3858k1) {
        synchronized (this) {
            try {
                this.f32819.remove(interfaceC3858k1);
                if (this.f32819.size() == 0) {
                    C4866 m21073 = C4866.m21073();
                    C4461 c4461 = this.f32818;
                    m21073.getClass();
                    AbstractC3865n.m20533(new C4894(m21073, c4461));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ﾒ */
    public final void m20769(InterfaceC3858k1 interfaceC3858k1) {
        synchronized (this) {
            this.f32819.add(interfaceC3858k1);
        }
        C4866 m21073 = C4866.m21073();
        C4461 c4461 = this.f32818;
        m21073.getClass();
        AbstractC3865n.m20533(new C3904(m21073, c4461));
        AbstractC3865n.m20533(new C4434(this, interfaceC3858k1));
    }
}
