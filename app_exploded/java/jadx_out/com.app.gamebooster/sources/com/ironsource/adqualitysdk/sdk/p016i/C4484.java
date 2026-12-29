package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᘆ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4484 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4461 f32989;

    /* renamed from: ﾇ */
    public final /* synthetic */ ArrayList f32990;

    public C4484(C4461 c4461, ArrayList arrayList) {
        this.f32989 = c4461;
        this.f32990 = arrayList;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        ArrayList m20552 = AbstractC3869o0.m20552(this.f32989.f32878.f32820, this.f32990);
        Iterator it = this.f32990.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            Iterator it2 = this.f32989.f32878.f32820.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((WeakReference) it2.next()).get() == view) {
                        break;
                    }
                } else {
                    this.f32989.f32878.f32820.add(new WeakReference(view));
                    AbstractC3865n.m20532(new C4529(this, view));
                    break;
                }
            }
        }
        for (int i = 0; i < m20552.size(); i++) {
            AbstractC3865n.m20532(new C4501(this, (View) m20552.get(i)));
        }
    }
}
