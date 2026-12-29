package com.vungle.ads.internal.p022ui;

import android.app.Activity;
import android.content.Intent;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.vungle.ads.internal.presenter.InterfaceC6211d0;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.ui.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6309k implements InterfaceC6211d0 {

    /* renamed from: a */
    public final /* synthetic */ AbstractActivityC6310l f42641a;

    public C6309k(AbstractActivityC6310l abstractActivityC6310l) {
        this.f42641a = abstractActivityC6310l;
    }

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m28413xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41165d);
        p0.startActivityForResult(p1, p2);
    }

    /* renamed from: a */
    public final Pair m28414a(Intent intent) {
        Object m34972o;
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        AbstractC10379bz0.m10865q(intent, "intent");
        AbstractActivityC6310l abstractActivityC6310l = this.f42641a;
        try {
            atomicBoolean2 = abstractActivityC6310l.f42651h;
            atomicBoolean2.set(true);
            m28413xcc933c3a(abstractActivityC6310l, intent, Sdk.SDKError.Reason.AD_NO_FILL_VALUE);
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        AbstractActivityC6310l abstractActivityC6310l2 = this.f42641a;
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            return new Pair(Boolean.TRUE, null);
        }
        atomicBoolean = abstractActivityC6310l2.f42651h;
        atomicBoolean.set(false);
        return new Pair(Boolean.FALSE, m31478a.getLocalizedMessage());
    }
}
