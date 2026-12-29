package com.unity3d.ads.core.domain.exposure;

import com.unity3d.ads.adplayer.model.OnDownloadProgressEvent;
import java.util.Locale;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C10987fk0;
import p000.C13786ws1;
import p000.EnumC1281TG;
import p000.InterfaceC14273zs1;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1", m28806f = "CommonAdViewerExposedFunctions.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"", "bytesDownloaded", "totalBytes", "LTi2;", "<anonymous>", "(JJ)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5789xa64632ca extends P32 implements InterfaceC9040He0 {
    final /* synthetic */ InterfaceC14273zs1 $$this$channelFlow;
    final /* synthetic */ String $downloadId;
    /* synthetic */ long J$0;
    /* synthetic */ long J$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5789xa64632ca(InterfaceC14273zs1 interfaceC14273zs1, String str, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.$$this$channelFlow = interfaceC14273zs1;
        this.$downloadId = str;
    }

    public final Object invoke(long j, long j2, InterfaceC8489yF interfaceC8489yF) {
        C5789xa64632ca c5789xa64632ca = new C5789xa64632ca(this.$$this$channelFlow, this.$downloadId, interfaceC8489yF);
        c5789xa64632ca.J$0 = j;
        c5789xa64632ca.J$1 = j2;
        return c5789xa64632ca.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        long j = this.J$0;
        long j2 = this.J$1;
        Integer num = j2 > 0 ? new Integer(C10987fk0.m29587r((int) ((100 * j) / j2), 0, 100)) : null;
        InterfaceC14273zs1 interfaceC14273zs1 = this.$$this$channelFlow;
        String str = this.$downloadId;
        Long l = new Long(j2);
        String lowerCase = "REMOTE".toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        ((C13786ws1) interfaceC14273zs1).mo30060l(new OnDownloadProgressEvent(str, num, j, l, false, null, lowerCase));
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC9040He0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(((Number) obj).longValue(), ((Number) obj2).longValue(), (InterfaceC8489yF) obj3);
    }
}
