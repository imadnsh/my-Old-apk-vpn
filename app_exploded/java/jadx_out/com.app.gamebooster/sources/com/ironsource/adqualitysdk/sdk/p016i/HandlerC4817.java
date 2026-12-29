package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﺭ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HandlerC4817 extends Handler {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4796 f34280;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC4817(C4796 c4796, Looper looper) {
        super(looper);
        this.f34280 = c4796;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        AbstractC4814[] abstractC4814Arr;
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        C4796 c4796 = this.f34280;
        do {
            synchronized (c4796.f34252) {
                try {
                    size = c4796.f34250.size();
                    if (size <= 0) {
                        return;
                    }
                    abstractC4814Arr = new AbstractC4814[size];
                    c4796.f34250.toArray(abstractC4814Arr);
                    c4796.f34250.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (size <= 0);
        AbstractC4814 abstractC4814 = abstractC4814Arr[0];
        throw null;
    }
}
