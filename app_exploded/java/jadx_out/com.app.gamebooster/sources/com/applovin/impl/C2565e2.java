package com.applovin.impl;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.applovin.impl.adview.C2518g;
import com.applovin.impl.adview.C2522k;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;

/* renamed from: com.applovin.impl.e2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2565e2 extends AbstractC2849x1 {
    public C2565e2(AbstractC2770b abstractC2770b, Activity activity, C2782l c2782l) {
        super(abstractC2770b, activity, c2782l);
    }

    @Override // com.applovin.impl.AbstractC2849x1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo11511a(C2518g c2518g) {
        super.mo11511a(c2518g);
    }

    @Override // com.applovin.impl.AbstractC2849x1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo12133a(View view) {
        super.mo12133a(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0088  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m12134a(android.widget.ImageView r18, com.applovin.impl.adview.C2518g r19, com.applovin.impl.C2496a r20, android.widget.ProgressBar r21, com.applovin.impl.C2623k0 r22, android.view.View r23, android.view.View r24, com.applovin.adview.AppLovinAdView r25, com.applovin.impl.adview.C2522k r26, android.widget.ImageView r27, android.view.ViewGroup r28) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C2565e2.m12134a(android.widget.ImageView, com.applovin.impl.adview.g, com.applovin.impl.a, android.widget.ProgressBar, com.applovin.impl.k0, android.view.View, android.view.View, com.applovin.adview.AppLovinAdView, com.applovin.impl.adview.k, android.widget.ImageView, android.view.ViewGroup):void");
    }

    /* renamed from: a */
    public void m12135a(C2518g c2518g, C2522k c2522k, View view, ProgressBar progressBar) {
        if (view != null) {
            view.setVisibility(0);
        }
        if (((Boolean) this.f26278a.m14652a(C2548c5.f23637a7)).booleanValue()) {
            AbstractC2746s.m14026b(this.f26281d, view);
        } else {
            AbstractC2746s.m14024a(this.f26281d, view);
        }
        if (c2518g != null) {
            m15520a(this.f26280c.m14386o(), (this.f26280c.m14401v0() ? 3 : 5) | 48, c2518g);
        }
        if (progressBar != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 20, ((Boolean) this.f26278a.m14652a(C2548c5.f23820v2)).booleanValue() ? 80 : 48);
            layoutParams.setMargins(0, 0, 0, ((Integer) this.f26278a.m14652a(C2548c5.f23829w2)).intValue());
            this.f26281d.addView(progressBar, layoutParams);
        }
        if (c2522k != null) {
            this.f26281d.addView(c2522k, this.f26282e);
        }
    }
}
