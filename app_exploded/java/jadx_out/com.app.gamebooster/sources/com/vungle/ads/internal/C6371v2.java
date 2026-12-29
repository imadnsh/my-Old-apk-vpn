package com.vungle.ads.internal;

import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.v2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6371v2 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C6379x2 f42796a;

    /* renamed from: b */
    public final /* synthetic */ VungleError f42797b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6371v2(C6379x2 c6379x2, VungleError vungleError) {
        super(0);
        this.f42796a = c6379x2;
        this.f42797b = vungleError;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28588b("VungleInitializer", "onError");
        CopyOnWriteArrayList copyOnWriteArrayList = this.f42796a.f42808c;
        VungleError vungleError = this.f42797b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((InitializationListener) it.next()).onError(vungleError);
        }
        this.f42796a.f42808c.clear();
        return Ti2.f14964a;
    }
}
