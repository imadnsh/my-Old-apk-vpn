package com.adapty.p007ui;

import android.content.Context;
import com.adapty.internal.p006di.Dependencies;
import kotlin.Metadata;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "()V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyUI$initAllDeps$5 extends EI0 implements InterfaceC13254te0 {
    public static final AdaptyUI$initAllDeps$5 INSTANCE = new AdaptyUI$initAllDeps$5();

    public AdaptyUI$initAllDeps$5() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36460invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36460invoke() {
        AdaptyUI.INSTANCE.contributeDepsOnAdaptyReady((Context) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(Context.class), null));
    }
}
