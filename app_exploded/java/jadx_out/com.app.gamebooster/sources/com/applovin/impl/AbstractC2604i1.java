package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.C2783m;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import p000.RunnableC7937q6;

/* renamed from: com.applovin.impl.i1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2604i1 {

    /* renamed from: com.applovin.impl.i1$a */
    public class a implements OnSuccessListener {
        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(AppSetIdInfo appSetIdInfo) {
            C2783m.m14752a(new C2783m.b(appSetIdInfo.getId(), appSetIdInfo.getScope()));
        }
    }

    /* renamed from: a */
    public static void m12543a(Context context) {
        new Thread(new RunnableC7937q6(context, 4)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m12544b(Context context) {
        C2783m.m14754a(AbstractC2829v.m15382b(context));
        if (AbstractC2817t7.m15187a("com.google.android.gms.appset.AppSet")) {
            try {
                AppSet.getClient(context).getAppSetIdInfo().addOnSuccessListener(new a());
            } catch (Throwable unused) {
            }
        }
    }
}
