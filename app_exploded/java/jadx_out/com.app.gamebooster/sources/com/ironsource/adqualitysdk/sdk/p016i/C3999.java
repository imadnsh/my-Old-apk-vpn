package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ʕ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3999 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4864 f31378;

    /* renamed from: ｋ */
    public final /* synthetic */ C4740 f31379;

    /* renamed from: ﾇ */
    public final /* synthetic */ boolean f31380;

    /* renamed from: ﾒ */
    public final /* synthetic */ String f31381;

    public C3999(C4864 c4864, String str, boolean z, C4740 c4740) {
        this.f31378 = c4864;
        this.f31381 = str;
        this.f31380 = z;
        this.f31379 = c4740;
    }

    /* renamed from: ﾒ */
    public final void m20609(Object obj, Method method, Object[] objArr) {
        if (method != null) {
            try {
                String str = this.f31381 + StringFog.decrypt("oA==\n", "ji59rlQWbaA=\n") + method.getName();
                ArrayList m21061 = C4864.m21061(this.f31378, objArr != null ? Arrays.asList(objArr) : new ArrayList(), new Object[]{(InterfaceC4213) obj});
                ArrayList arrayList = new ArrayList();
                if (this.f31380) {
                    arrayList.add(m21061);
                    m21061 = arrayList;
                }
                C4293 c4293 = this.f31379.f34075;
                C4740.m21004(c4293.f32442, str, true, false, m21061);
                C4740 c4740 = c4293.f32442;
                C4331 c4331 = new C4331(c4293, str, false, m21061);
                c4740.getClass();
                try {
                    AbstractC3865n.m20536(c4331);
                } catch (Throwable unused) {
                }
                C4740 c47402 = c4293.f32442;
                C4331 c43312 = new C4331(c4293, str, true, m21061);
                c47402.getClass();
                try {
                    AbstractC3865n.m20534(new C4169(c43312));
                } catch (Throwable unused2) {
                }
            } catch (Throwable th) {
                String m21007 = this.f31379.m21007();
                StringBuilder sb = new StringBuilder();
                sb.append(StringFog.decrypt("Fax+Usqdv9QmsWdU1tr2\n", "UN4MPbi91ro=\n"));
                sb.append(method.getName());
                sb.append(StringFog.decrypt("2JRiijeWuHiXlyc=\n", "+PkH/l/53Fg=\n"));
                sb.append(this.f31381);
                AbstractC4831.m21035(m21007, AbstractC4697.m20998("p4793UpIpbX1\n", "h+KUrj4ty9A=\n", sb), th, false);
            }
        }
    }
}
