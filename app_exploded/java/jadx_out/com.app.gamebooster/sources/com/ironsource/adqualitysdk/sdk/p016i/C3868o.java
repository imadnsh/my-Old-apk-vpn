package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3868o implements InterfaceC4806 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3871p f30869;

    public C3868o(C3871p c3871p) {
        this.f30869 = c3871p;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4806
    /* renamed from: ﾒ */
    public final void mo20549() {
        JSONObject jSONObject;
        C4469 c4469 = ((C4623) AbstractC4622.m20895()).f33578;
        synchronized (c4469) {
            jSONObject = c4469.f32993;
        }
        long optLong = jSONObject.optLong(C4469.f32953, 0L);
        if (optLong == 0) {
            this.f30869.f30878 = Boolean.FALSE;
            optLong = c4469.m20826();
            AbstractC4831.m21035(StringFog.decrypt("G7+K/vhnQkw/hZ716HtRTiG/nf75\n", "T9bnm4sTIyE=\n"), StringFog.decrypt("k0syG81wfo32XiUAyzl5hPZKJQbJNWXDolAtEcwkdo6m\n", "1jlAdL9QF+M=\n"), (Throwable) null, false);
        } else {
            this.f30869.f30878 = Boolean.TRUE;
        }
        this.f30869.f30877 = c4469.m20825();
        this.f30869.f30876 = c4469.m20826();
        C3871p c3871p = this.f30869;
        c3871p.f30875 = optLong - c3871p.f30877;
        c3871p.f30874 = optLong - c3871p.f30876;
    }
}
