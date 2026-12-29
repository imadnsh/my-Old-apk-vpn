package com.ironsource;

import android.p002os.OutcomeReceiver;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.InterfaceC8489yF;
import p000.Ti2;

/* renamed from: com.ironsource.C1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3324C1 {

    /* renamed from: com.ironsource.C1$a */
    public static final class a implements OutcomeReceiver {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8489yF f28190a;

        public a(InterfaceC8489yF interfaceC8489yF) {
            this.f28190a = interfaceC8489yF;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            AbstractC10379bz0.m10865q(exc, "error");
            this.f28190a.resumeWith(AbstractC13426uh0.m34972o(exc));
        }

        public void onResult(Object obj) {
            this.f28190a.resumeWith(Ti2.f14964a);
        }
    }

    /* renamed from: a */
    public static final OutcomeReceiver m17874a(InterfaceC8489yF interfaceC8489yF) {
        AbstractC10379bz0.m10865q(interfaceC8489yF, "<this>");
        return new a(interfaceC8489yF);
    }
}
