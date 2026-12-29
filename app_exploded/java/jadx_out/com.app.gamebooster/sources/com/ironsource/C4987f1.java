package com.ironsource;

import com.ironsource.InterfaceC4946d1;
import p000.AbstractC10379bz0;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.f1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4987f1 {
    /* renamed from: a */
    public final InterfaceC4946d1 m21708a(String str, EnumC12072mN0 enumC12072mN0, InterfaceC3726Y8 interfaceC3726Y8) {
        AbstractC10379bz0.m10865q(str, "adUnitId");
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(interfaceC3726Y8, "sdkConfigService");
        if (str.length() == 0) {
            return new InterfaceC4946d1.a(C4965e1.f34912a);
        }
        if (!interfaceC3726Y8.mo18651c()) {
            return new InterfaceC4946d1.a(C4965e1.f34913b);
        }
        C5133mb mo18648a = interfaceC3726Y8.mo18648a();
        return (mo18648a == null || !mo18648a.m22423a(str, enumC12072mN0)) ? new InterfaceC4946d1.a(C4965e1.f34914c) : InterfaceC4946d1.b.f34811a;
    }
}
