package com.applovin.impl;

import android.app.Activity;
import android.view.ViewGroup;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.C2518g;
import com.applovin.impl.adview.C2522k;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;

/* renamed from: com.applovin.impl.a2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2499a2 extends AbstractC2849x1 {
    public C2499a2(AbstractC2770b abstractC2770b, Activity activity, C2782l c2782l) {
        super(abstractC2770b, activity, c2782l);
    }

    @Override // com.applovin.impl.AbstractC2849x1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo11511a(C2518g c2518g) {
        super.mo11511a(c2518g);
    }

    /* renamed from: a */
    public void m11512a(C2518g c2518g, C2522k c2522k, AppLovinAdView appLovinAdView, ViewGroup viewGroup) {
        this.f26281d.addView(appLovinAdView);
        if (c2518g != null) {
            m15520a(this.f26280c.m14386o(), (this.f26280c.m14401v0() ? 3 : 5) | 48, c2518g);
        }
        if (c2522k != null) {
            this.f26281d.addView(c2522k, this.f26282e);
        }
        if (viewGroup != null) {
            viewGroup.addView(this.f26281d);
        } else {
            this.f26279b.setContentView(this.f26281d);
        }
    }
}
