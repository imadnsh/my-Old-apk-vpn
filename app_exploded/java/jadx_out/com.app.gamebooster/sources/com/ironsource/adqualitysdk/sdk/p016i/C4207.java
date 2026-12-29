package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ڒ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4207 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4200 f32163;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f32164;

    public C4207(C4200 c4200, String str) {
        this.f32163 = c4200;
        this.f32164 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        if (this.f32163.f32144.f31936.get()) {
            return;
        }
        AbstractC4050.m20625(StringFog.decrypt("q/+HKDNmWIqa3YgoN2JJlw==\n", "6JDpRlYFLOU=\n"), StringFog.decrypt("O7NwvDWVXCsItHevfJdfLBy4erwzhhA=\n", "ct0ZyFz0MEI=\n") + this.f32164);
        try {
            C4200 c4200 = this.f32163;
            c4200.f32144.m20678(c4200.f32147, c4200.f32148, this.f32164, c4200.f32146, c4200.f32145);
        } catch (Throwable th) {
            C4058 c4058 = this.f32163.f32144.f31927;
            if (c4058 != null) {
                AbstractC3865n.m20532(new C4121(c4058, this.f32164, EnumC4132.f31905));
            }
            HashMap m20667 = C4145.m20667(this.f32163.f32144);
            String str = this.f32163.f32148;
            Throwable th2 = th;
            while (th2.getCause() != null) {
                th2 = th2.getCause();
            }
            m20667.put(str, th2.toString());
            AbstractC4831.m21036(StringFog.decrypt("C7WHlmO4TAA6l4iWZ7xdHQ==\n", "SNrp+AbbOG8=\n"), StringFog.decrypt("DenrvoxDdPIt+u24kAQ34yf197SdF3jyaA==\n", "SJuZ0f5jF4A=\n") + this.f32164, th, true, true, true);
        }
    }
}
