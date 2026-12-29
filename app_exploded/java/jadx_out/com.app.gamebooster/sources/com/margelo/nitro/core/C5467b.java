package com.margelo.nitro.core;

import com.margelo.nitro.core.Promise;
import kotlin.jvm.functions.Function1;
import p000.InterfaceC8986Ge0;
import p000.InterfaceC9472Pe0;

/* renamed from: com.margelo.nitro.core.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C5467b implements Promise.OnRejectedCallback, InterfaceC9472Pe0 {

    /* renamed from: a */
    public final /* synthetic */ Function1 f38422a;

    public C5467b(Function1 function1) {
        this.f38422a = function1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Promise.OnRejectedCallback) || !(obj instanceof InterfaceC9472Pe0)) {
            return false;
        }
        return this.f38422a.equals(((InterfaceC9472Pe0) obj).getFunctionDelegate());
    }

    @Override // p000.InterfaceC9472Pe0
    public final InterfaceC8986Ge0 getFunctionDelegate() {
        return this.f38422a;
    }

    public final int hashCode() {
        return this.f38422a.hashCode();
    }

    @Override // com.margelo.nitro.core.Promise.OnRejectedCallback
    public final /* synthetic */ void onRejected(Throwable th) {
        this.f38422a.invoke(th);
    }
}
