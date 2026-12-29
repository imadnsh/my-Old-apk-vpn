package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.ftp.FTPReply;
import p000.AbstractC13426uh0;
import p000.AbstractC9917Xk1;
import p000.C9271Ll1;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$2$1", m28806f = "PagerElement.kt", m28807l = {FTPReply.FILE_STATUS_OK}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$renderPagerInternal$2$1 extends P32 implements Function2 {
    final /* synthetic */ Integer $bindingPage;
    final /* synthetic */ AbstractC9917Xk1 $pagerState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerElement$renderPagerInternal$2$1(Integer num, AbstractC9917Xk1 abstractC9917Xk1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$bindingPage = num;
        this.$pagerState = abstractC9917Xk1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new PagerElement$renderPagerInternal$2$1(this.$bindingPage, this.$pagerState, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((PagerElement$renderPagerInternal$2$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            if (this.$bindingPage != null && !this.$pagerState.f17959k.mo2271a()) {
                int m4510h = ((C9271Ll1) this.$pagerState.f17952d.f49898c).m4510h();
                Integer num = this.$bindingPage;
                if (num == null || m4510h != num.intValue()) {
                    AbstractC9917Xk1 abstractC9917Xk1 = this.$pagerState;
                    int intValue = this.$bindingPage.intValue();
                    this.label = 1;
                    if (AbstractC9917Xk1.m8249g(abstractC9917Xk1, intValue, null, this, 6) == enumC1281TG) {
                        return enumC1281TG;
                    }
                }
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
