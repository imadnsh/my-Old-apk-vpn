package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.inject.Provider;
import java.util.Map;

/* renamed from: com.google.firebase.components.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC3015a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f27315a;

    /* renamed from: b */
    public final /* synthetic */ Object f27316b;

    /* renamed from: c */
    public final /* synthetic */ Object f27317c;

    public /* synthetic */ RunnableC3015a(int i, Object obj, Object obj2) {
        this.f27315a = i;
        this.f27317c = obj;
        this.f27316b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27315a) {
            case 0:
                ((OptionalProvider) this.f27317c).set((Provider) this.f27316b);
                break;
            case 1:
                ((LazySet) this.f27317c).add((Provider) this.f27316b);
                break;
            default:
                EventBus.lambda$publish$0((Map.Entry) this.f27317c, (Event) this.f27316b);
                break;
        }
    }
}
