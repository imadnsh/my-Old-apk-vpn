package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.mediation.C2683h;
import com.applovin.mediation.MaxError;

/* renamed from: com.applovin.impl.mediation.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC2685j implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f25096a;

    /* renamed from: b */
    public final /* synthetic */ C2683h.b f25097b;

    /* renamed from: c */
    public final /* synthetic */ Object f25098c;

    public /* synthetic */ RunnableC2685j(C2683h.b bVar, Object obj, int i) {
        this.f25096a = i;
        this.f25097b = bVar;
        this.f25098c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25096a) {
            case 0:
                this.f25097b.m13483j((Bundle) this.f25098c);
                break;
            case 1:
                this.f25097b.m13473e((Bundle) this.f25098c);
                break;
            case 2:
                this.f25097b.m13481i((Bundle) this.f25098c);
                break;
            case 3:
                this.f25097b.m13451a((Bundle) this.f25098c);
                break;
            case 4:
                this.f25097b.m13475f((Bundle) this.f25098c);
                break;
            case 5:
                this.f25097b.m13477g((Bundle) this.f25098c);
                break;
            case 6:
                this.f25097b.m13479h((Bundle) this.f25098c);
                break;
            case 7:
                this.f25097b.m13471d((Bundle) this.f25098c);
                break;
            case 8:
                this.f25097b.m13468c((Bundle) this.f25098c);
                break;
            case 9:
                this.f25097b.m13465b((Bundle) this.f25098c);
                break;
            default:
                this.f25097b.m13458a((MaxError) this.f25098c);
                break;
        }
    }
}
