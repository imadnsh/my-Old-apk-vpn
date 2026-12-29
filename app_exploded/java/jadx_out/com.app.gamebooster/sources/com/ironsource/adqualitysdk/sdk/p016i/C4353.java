package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᒌ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4353 extends AbstractRunnableC4637 {

    /* renamed from: ﺙ */
    public final /* synthetic */ C4145 f32612;

    /* renamed from: ﻏ */
    public final /* synthetic */ C4371 f32613;

    /* renamed from: ﻐ */
    public final /* synthetic */ List f32614;

    /* renamed from: ﻛ */
    public final /* synthetic */ String f32615;

    /* renamed from: ｋ */
    public final /* synthetic */ Context f32616;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f32617;

    public C4353(C4145 c4145, String str, Context context, String str2, List list, C4371 c4371) {
        this.f32612 = c4145;
        this.f32617 = str;
        this.f32616 = context;
        this.f32615 = str2;
        this.f32614 = list;
        this.f32613 = c4371;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        AbstractC4050.m20625(StringFog.decrypt("oDOr7ebA+6WREaTt4sTquA==\n", "41zFg4Ojj8o=\n"), StringFog.decrypt("OMqZMt+vh5QLzZ4hlq2Ekx/BkzLZvMs=\n", "caTwRrbO6/0=\n") + this.f32617);
        try {
            C4145 c4145 = this.f32612;
            Context context = this.f32616;
            String str = this.f32615;
            String str2 = this.f32617;
            List list = this.f32614;
            C4371 c4371 = this.f32613;
            c4145.getClass();
            C4340 c4340 = new C4340(new AtomicBoolean(false), c4371);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c4145.m20678(context, str, str2, (AbstractC3992) it.next(), c4340);
            }
        } catch (Throwable th) {
            C4058 c4058 = this.f32612.f31927;
            if (c4058 != null) {
                AbstractC3865n.m20532(new C4121(c4058, this.f32617, EnumC4132.f31905));
            }
            HashMap m20667 = C4145.m20667(this.f32612);
            String str3 = this.f32615;
            Throwable th2 = th;
            while (th2.getCause() != null) {
                th2 = th2.getCause();
            }
            m20667.put(str3, th2.toString());
            AbstractC4831.m21036(StringFog.decrypt("JBGMElYeAO4VM4MSUhoR8w==\n", "Z37ifDN9dIE=\n"), StringFog.decrypt("YnY850Q0P31CZTrhWHN8bEhqIO1VYDN9Bw==\n", "JwROiDYUXA8=\n") + this.f32617, th, true, true, false);
        }
    }
}
