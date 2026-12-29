package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.WebViewContainer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.YE1;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.LoadAdViewer$invoke$4", m28806f = "LoadAdViewer.kt", m28807l = {111, 113}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LoadAdViewer$invoke$4 extends P32 implements Function2 {
    final /* synthetic */ WebViewContainer $container;
    final /* synthetic */ YE1 $player;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadAdViewer$invoke$4(YE1 ye1, WebViewContainer webViewContainer, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$player = ye1;
        this.$container = webViewContainer;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new LoadAdViewer$invoke$4(this.$player, this.$container, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((LoadAdViewer$invoke$4) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (((com.unity3d.ads.adplayer.AdPlayer) r5).destroy(r4) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        if (r5.destroy(r4) == r0) goto L17;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L15:
            p000.AbstractC13426uh0.m34954S(r5)
            goto L38
        L19:
            p000.AbstractC13426uh0.m34954S(r5)
            YE1 r5 = r4.$player
            java.lang.Object r5 = r5.f18428a
            if (r5 == 0) goto L2d
            com.unity3d.ads.adplayer.AdPlayer r5 = (com.unity3d.ads.adplayer.AdPlayer) r5
            r4.label = r3
            java.lang.Object r5 = r5.destroy(r4)
            if (r5 != r0) goto L38
            goto L37
        L2d:
            com.unity3d.ads.adplayer.WebViewContainer r5 = r4.$container
            r4.label = r2
            java.lang.Object r5 = r5.destroy(r4)
            if (r5 != r0) goto L38
        L37:
            return r0
        L38:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.LoadAdViewer$invoke$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
