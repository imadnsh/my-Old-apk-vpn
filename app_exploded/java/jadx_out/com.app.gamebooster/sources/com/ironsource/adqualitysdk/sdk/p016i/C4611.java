package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.concurrent.Executors;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ỉ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4611 implements InterfaceC4151 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4593 f33539;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4635 f33540;

    /* renamed from: ﾒ */
    public final /* synthetic */ InterfaceC4135 f33541;

    public C4611(C4593 c4593, InterfaceC4135 interfaceC4135, C4635 c4635) {
        this.f33539 = c4593;
        this.f33541 = interfaceC4135;
        this.f33540 = c4635;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4151
    /* renamed from: ﾒ */
    public final void mo20686() {
        C4535 c4535 = this.f33539.f33490.f33489;
        synchronized (c4535) {
            c4535.f33282.remove(this);
        }
        C4592 c4592 = this.f33539.f33490;
        InterfaceC4135 interfaceC4135 = this.f33541;
        C4635 c4635 = this.f33540;
        if (c4592.f33488) {
            AbstractC4050.m20618(C4592.f33487, StringFog.decrypt("xZdWBIP0+OniilIEiLrppraRVReD8fib84lOBJ/uvb7+nVVBov/pvvmKUCyN9Pyu84obFo3pvbr+\njU8Fg+3z\n", "lvg7Yeyanck=\n"));
            return;
        }
        C4593 c4593 = new C4593(c4592, interfaceC4135, c4635);
        String str = AbstractC3929.f31263;
        try {
            Executors.newSingleThreadExecutor().execute(c4593);
        } catch (Throwable th) {
            AbstractC4831.m21035(AbstractC3929.f31263, StringFog.decrypt("RBwP4uGkdPpkDQj5+up2omAdBOPwpGXjcgU=\n", "AW59jZOEEYI=\n"), th, false);
        }
    }
}
