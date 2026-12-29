package com.applovin.impl;

import android.app.Activity;
import android.text.TextUtils;
import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import java.util.List;
import p000.FA2;

/* renamed from: com.applovin.impl.p5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2715p5 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final List f25230g;

    /* renamed from: h */
    private final Activity f25231h;

    public C2715p5(List list, Activity activity, C2782l c2782l) {
        super("TaskAutoInitAdapters", c2782l, true);
        this.f25230g = list;
        this.f25231h = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13701a(C2703o3 c2703o3) {
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Auto-initing adapter: " + c2703o3);
        }
        this.f25138a.m14642U().m13360a(c2703o3, this.f25231h);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f25230g.size() > 0) {
            if (C2803p.m15039a()) {
                C2803p c2803p = this.f25140c;
                String str = this.f25139b;
                StringBuilder sb = new StringBuilder("Auto-initing ");
                sb.append(this.f25230g.size());
                sb.append(" adapters");
                sb.append(this.f25138a.m14710u0().m12941c() ? " in test mode" : "");
                sb.append("...");
                c2803p.m15050a(str, sb.toString());
            }
            if (TextUtils.isEmpty(this.f25138a.m14647X())) {
                this.f25138a.m14636Q0();
            } else if (!this.f25138a.m14625I0()) {
                C2803p.m15046h("AppLovinSdk", "Auto-initing adapters for non-MAX mediation provider: " + this.f25138a.m14647X());
            }
            if (this.f25231h == null) {
                C2803p.m15046h("AppLovinSdk", "\n**********\nAttempting to init 3rd-party SDKs without an Activity instance.\n**********\n");
            }
            for (C2703o3 c2703o3 : this.f25230g) {
                if (c2703o3.m13595s()) {
                    this.f25138a.m14706s0().m12646a(new FA2(0, this, c2703o3), C2609i6.b.MEDIATION);
                } else {
                    this.f25138a.m14635Q();
                    if (C2803p.m15039a()) {
                        this.f25138a.m14635Q().m15050a(this.f25139b, "Skipping eager auto-init for adapter " + c2703o3);
                    }
                }
            }
        }
    }
}
