package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.AdPlayer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C0009A7;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$invoke$2$1", m28806f = "AndroidRecoverAdPlayer.kt", m28807l = {96}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA7;", "it", "LTi2;", "<anonymous>", "(LA7;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidRecoverAdPlayer$invoke$2$1 extends P32 implements Function2 {
    final /* synthetic */ AdPlayer $player;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidRecoverAdPlayer$invoke$2$1(AdPlayer adPlayer, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$player = adPlayer;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AndroidRecoverAdPlayer$invoke$2$1 androidRecoverAdPlayer$invoke$2$1 = new AndroidRecoverAdPlayer$invoke$2$1(this.$player, interfaceC8489yF);
        androidRecoverAdPlayer$invoke$2$1.L$0 = obj;
        return androidRecoverAdPlayer$invoke$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0009A7 c0009a7, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidRecoverAdPlayer$invoke$2$1) create(c0009a7, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C0009A7 c0009a7 = (C0009A7) this.L$0;
            AdPlayer adPlayer = this.$player;
            byte[] byteArray = c0009a7.toByteArray();
            AbstractC10379bz0.m10864p(byteArray, "toByteArray(...)");
            this.label = 1;
            if (adPlayer.onAllowedPiiChange(byteArray, this) == enumC1281TG) {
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
}
