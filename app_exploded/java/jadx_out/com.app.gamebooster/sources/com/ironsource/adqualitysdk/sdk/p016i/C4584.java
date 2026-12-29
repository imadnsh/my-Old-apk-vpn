package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ḷ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4584 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4533 f33475;

    /* renamed from: ﻛ */
    public final /* synthetic */ ViewOnLayoutChangeListenerC4602 f33476;

    /* renamed from: ｋ */
    public final /* synthetic */ C4587 f33477;

    /* renamed from: ﾇ */
    public final /* synthetic */ ViewGroup f33478;

    public C4584(C4533 c4533, ViewGroup viewGroup, C4587 c4587, ViewOnLayoutChangeListenerC4602 viewOnLayoutChangeListenerC4602) {
        this.f33475 = c4533;
        this.f33478 = viewGroup;
        this.f33477 = c4587;
        this.f33476 = viewOnLayoutChangeListenerC4602;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4533 c4533 = this.f33475;
        ViewGroup viewGroup = this.f33478;
        C4587 c4587 = this.f33477;
        c4533.getClass();
        View.OnTouchListener m20815 = AbstractC4465.m20815(viewGroup);
        if (!(m20815 instanceof ViewOnTouchListenerC4772)) {
            viewGroup.setOnTouchListener(new ViewOnTouchListenerC4772(m20815, c4587));
        }
        for (int i = 0; i < this.f33478.getChildCount(); i++) {
            View childAt = this.f33478.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                C4533 c45332 = this.f33475;
                ViewOnLayoutChangeListenerC4602 viewOnLayoutChangeListenerC4602 = this.f33476;
                c45332.getClass();
                new Handler(Looper.getMainLooper()).post(new C4584(c45332, (ViewGroup) childAt, new C4587(c45332), viewOnLayoutChangeListenerC4602));
            } else {
                C4533 c45333 = this.f33475;
                C4587 c45872 = this.f33477;
                c45333.getClass();
                View.OnTouchListener m208152 = AbstractC4465.m20815(childAt);
                if (!(m208152 instanceof ViewOnTouchListenerC4772)) {
                    childAt.setOnTouchListener(new ViewOnTouchListenerC4772(m208152, c45872));
                }
            }
        }
        this.f33478.removeOnLayoutChangeListener(this.f33476);
        this.f33478.addOnLayoutChangeListener(this.f33476);
    }
}
