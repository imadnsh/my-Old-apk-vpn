package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.k0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3857k0 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C3866n0 f30826;

    /* renamed from: ｋ */
    public final /* synthetic */ View f30827;

    /* renamed from: ﾇ */
    public final /* synthetic */ Activity f30828;

    public C3857k0(C3866n0 c3866n0, Activity activity, View view) {
        this.f30826 = c3866n0;
        this.f30828 = activity;
        this.f30827 = view;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f30826.f30860.clear();
        C3866n0 c3866n0 = this.f30826;
        Activity activity = this.f30828;
        View view = this.f30827;
        Class cls = c3866n0.f30862;
        C3863m0 c3863m0 = c3866n0.f30861;
        boolean z = c3863m0.f30844;
        List list = c3863m0.f30840;
        List list2 = c3863m0.f30838;
        ArrayList arrayList = c3866n0.f30860;
        if (view != null) {
            AbstractC3869o0.m20550(view, cls, null, false, z, list, list2, arrayList);
        } else {
            AbstractC3869o0.m20553(activity, cls, -1, null, false, z, list, list2, arrayList);
        }
        View view2 = this.f30827;
        C3866n0 c3866n02 = this.f30826;
        Class cls2 = c3866n02.f30862;
        C3863m0 c3863m02 = c3866n02.f30861;
        if (AbstractC3869o0.m20555(view2, cls2, null, c3863m02.f30840, c3863m02.f30838)) {
            this.f30826.f30860.add(this.f30827);
        }
        ArrayList arrayList2 = new ArrayList(this.f30826.f30860);
        C3866n0 c3866n03 = this.f30826;
        if (c3866n03.f30861.f30841) {
            AbstractC3865n.m20534(new C3854j0(this, arrayList2));
        } else {
            C3866n0.m20538(c3866n03, arrayList2);
        }
    }
}
