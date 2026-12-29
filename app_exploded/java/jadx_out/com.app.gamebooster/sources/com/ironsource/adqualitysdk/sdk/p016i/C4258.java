package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ব */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4258 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4145 f32247;

    /* renamed from: ｋ */
    public final /* synthetic */ String f32248;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4656 f32249;

    public C4258(C4145 c4145, C4656 c4656, String str) {
        this.f32247 = c4145;
        this.f32249 = c4656;
        this.f32248 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4656 c4656 = this.f32249;
        C4393 c4393 = c4656.f33685;
        if (c4393.f32704 == null) {
            c4393.f32704 = new C3811S0(c4393.f32712.optJSONObject(C4393.f32700));
        }
        C3811S0 c3811s0 = c4393.f32704;
        if (c3811s0 != null) {
            synchronized (c4656) {
                c4656.f33679 = c3811s0;
            }
            if (c4656.f33682.mo20592()) {
                C3817V0.f30663 = c3811s0;
            }
        }
        c4656.f33685.m20762().m20776(StringFog.decrypt("D+qw7ZqoEgwI76Ph\n", "YYvEhOzNUH4=\n"), c4656.f33682);
        Iterator it = c4656.f33685.m20761().keySet().iterator();
        while (it.hasNext()) {
            C4315 c4315 = (C4315) c4656.f33685.m20761().get((String) it.next());
            if (!c4315.f32495) {
                c4656.f33680.add(new C4740(c4656, c4656.f33683, c4656.f33682, c4656.m20955(c4315), c4656.f33685.m20762()));
            }
        }
        c4656.m20956();
        Iterator it2 = c4656.m20954().iterator();
        while (it2.hasNext()) {
            ((C4740) it2.next()).m21006();
        }
        C4145 c4145 = this.f32247;
        C4656 c46562 = this.f32249;
        c4145.getClass();
        AbstractC3865n.m20532(new C4245(c4145, c46562));
        C4058 c4058 = this.f32247.f31927;
        if (c4058 != null) {
            AbstractC3865n.m20532(new C4103(c4058, this.f32248, EnumC4125.f31891));
        }
        AbstractC4050.m20625(StringFog.decrypt("xiuR6C4YtKj3CZ7oKhyltQ==\n", "hUT/hkt7wMc=\n"), this.f32249.f33685.f32709 + StringFog.decrypt("7z+nr0PAh/mgLuiyWMaH6LwvrrRByZ2tpjKhtUTEiOS1Oaw=\n", "z1zIwS2l5I0=\n"));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20717(Throwable th) {
        C4145 c4145 = this.f32247;
        C4656 c4656 = this.f32249;
        c4145.getClass();
        AbstractC3865n.m20532(new C4249(c4145, c4656));
        C4058 c4058 = this.f32247.f31927;
        if (c4058 != null) {
            AbstractC3865n.m20532(new C4121(c4058, this.f32248, EnumC4132.f31906));
        }
        String decrypt = StringFog.decrypt("AbkbdWw9aFUwmxR1aDl5SA==\n", "QtZ1GwleHDo=\n");
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("Rtnfi7mQyolq38SFp9nZjm3MjQ==\n", "A6ut5Muwo+c=\n"));
        sb.append(this.f32249.f33685.f32709);
        AbstractC4831.m21036(decrypt, AbstractC4697.m20998("iTmP3WUL59jGKA==\n", "qVrgswtuhKw=\n", sb), th, true, true, true);
        AbstractC4050.m20620(StringFog.decrypt("o/E/gg6m46+bxiq8\n", "4pVu92/Kits=\n"), StringFog.decrypt("N6KavzJLtcxWo9m5NUuo2xLszbIpVb+eH6LTrilYttcMpdS9YHCJ/xKdz7ssUK7HVp/+kWA=\n", "dsy62kA52r4=\n") + this.f32249.f33685.f32709 + StringFog.decrypt("jWQFzoWEnKjCdUQ=\n", "rQdqoOvh/9w=\n"));
    }
}
