package com.adapty.internal.data.cloud;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager$onConnected$$inlined$flatMapLatest$1", m28806f = "StoreManager.kt", m28807l = {190}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "LA90;", "it", "LTi2;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreManager$onConnected$$inlined$flatMapLatest$1 extends P32 implements InterfaceC9040He0 {
    final /* synthetic */ InterfaceC13254te0 $call$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreManager$onConnected$$inlined$flatMapLatest$1(InterfaceC8489yF interfaceC8489yF, InterfaceC13254te0 interfaceC13254te0) {
        super(3, interfaceC8489yF);
        this.$call$inlined = interfaceC13254te0;
    }

    public final Object invoke(A90 a90, Ti2 ti2, InterfaceC8489yF interfaceC8489yF) {
        StoreManager$onConnected$$inlined$flatMapLatest$1 storeManager$onConnected$$inlined$flatMapLatest$1 = new StoreManager$onConnected$$inlined$flatMapLatest$1(interfaceC8489yF, this.$call$inlined);
        storeManager$onConnected$$inlined$flatMapLatest$1.L$0 = a90;
        storeManager$onConnected$$inlined$flatMapLatest$1.L$1 = ti2;
        return storeManager$onConnected$$inlined$flatMapLatest$1.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            A90 a90 = (A90) this.L$0;
            InterfaceC13999y90 interfaceC13999y90 = (InterfaceC13999y90) this.$call$inlined.invoke();
            this.label = 1;
            if (C90.m1110w(this, interfaceC13999y90, a90) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC9040He0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((A90) obj, (Ti2) obj2, (InterfaceC8489yF) obj3);
    }
}
