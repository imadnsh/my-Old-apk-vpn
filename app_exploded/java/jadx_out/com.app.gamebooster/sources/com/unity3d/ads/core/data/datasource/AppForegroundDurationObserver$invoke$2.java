package com.unity3d.ads.core.data.datasource;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.datasource.AppForegroundDurationObserver$invoke$2", m28806f = "AppForegroundDurationObserver.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"", "active", "LTi2;", "<anonymous>", "(Z)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AppForegroundDurationObserver$invoke$2 extends P32 implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ AppForegroundDurationObserver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppForegroundDurationObserver$invoke$2(AppForegroundDurationObserver appForegroundDurationObserver, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = appForegroundDurationObserver;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AppForegroundDurationObserver$invoke$2 appForegroundDurationObserver$invoke$2 = new AppForegroundDurationObserver$invoke$2(this.this$0, interfaceC8489yF);
        appForegroundDurationObserver$invoke$2.Z$0 = ((Boolean) obj).booleanValue();
        return appForegroundDurationObserver$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), (InterfaceC8489yF) obj2);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        if (this.Z$0) {
            this.this$0.onForeground();
        } else {
            this.this$0.onBackground();
        }
        return Ti2.f14964a;
    }

    public final Object invoke(boolean z, InterfaceC8489yF interfaceC8489yF) {
        return ((AppForegroundDurationObserver$invoke$2) create(Boolean.valueOf(z), interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }
}
