package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ܪ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4238 extends AbstractRunnableC4637 {

    /* renamed from: ﻏ */
    public final /* synthetic */ C4145 f32217;

    /* renamed from: ﻐ */
    public final /* synthetic */ boolean f32218;

    /* renamed from: ﻛ */
    public final /* synthetic */ Context f32219;

    /* renamed from: ｋ */
    public final /* synthetic */ boolean f32220;

    /* renamed from: ﾇ */
    public final /* synthetic */ LinkedHashMap f32221;

    public C4238(C4145 c4145, LinkedHashMap linkedHashMap, boolean z, Context context, boolean z2) {
        this.f32217 = c4145;
        this.f32221 = linkedHashMap;
        this.f32220 = z;
        this.f32219 = context;
        this.f32218 = z2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        JSONObject jSONObject;
        C4058 c4058 = this.f32217.f31927;
        if (c4058 != null) {
            C4145 c4145 = this.f32217;
            LinkedHashMap linkedHashMap = this.f32221;
            boolean z = this.f32220;
            c4145.getClass();
            ArrayList arrayList = new ArrayList(C4058.m20639(z));
            Iterator it = linkedHashMap.values().iterator();
            while (true) {
                String str = null;
                if (!it.hasNext()) {
                    break;
                }
                List list = (List) it.next();
                if (list != null && !list.isEmpty() && list.get(0) != null) {
                    str = ((AbstractC3992) list.get(0)).mo20466();
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                c4058.f31613.put(str2, new C4123(str2));
            }
            Context context = this.f32219;
            if (c4058.f31612 == null) {
                c4058.f31612 = new C4730(new C4090(c4058), new C4071(c4058), new C4060(context.getApplicationContext()));
                AbstractC4622 m20895 = AbstractC4622.m20895();
                C4730 c4730 = c4058.f31612;
                C4623 c4623 = (C4623) m20895;
                long m20825 = c4623.f33578.m20825();
                C4469 c4469 = c4623.f33578;
                synchronized (c4469) {
                    jSONObject = c4469.f32993;
                }
                int optInt = jSONObject.optInt(C4469.f32950, 0);
                boolean mo20906 = m20895.mo20906();
                int mo20910 = m20895.mo20910();
                boolean mo20896 = m20895.mo20896();
                if (!c4730.f34030) {
                    c4730.f34030 = true;
                    c4730.f34027 = m20825;
                    c4730.f34026 = optInt;
                    c4730.f34023 = mo20906;
                    c4730.f34022 = mo20910;
                    c4730.f34021 = mo20896;
                    if (mo20906) {
                        Handler handler = c4730.f34031;
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                        Handler handler2 = c4730.f34031;
                        if (handler2 != null) {
                            handler2.postDelayed(new C4759(c4730), c4730.f34022);
                        }
                    }
                }
            }
            if (this.f32218) {
                c4058.f31609 = new ArrayList(C4058.m20639(this.f32220));
                c4058.f31610 = new C4375(c4058);
            }
        }
    }
}
