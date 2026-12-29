package com.adapty.p007ui.internal.script;

import com.google.android.gms.ads.AdError;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C13676wA0;
import p000.C9696Ti0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSEngineAndroidx$execute$2", m28806f = "JSEngineAndroidx.kt", m28807l = {TelnetCommand.EOF}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LwA0;", "isolate", "", "<anonymous>", "(LwA0;)Ljava/lang/Object;"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSEngineAndroidx$execute$2 extends P32 implements Function2 {
    final /* synthetic */ String $wrappedExpr;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ JSEngineAndroidx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSEngineAndroidx$execute$2(String str, JSEngineAndroidx jSEngineAndroidx, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$wrappedExpr = str;
        this.this$0 = jSEngineAndroidx;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        JSEngineAndroidx$execute$2 jSEngineAndroidx$execute$2 = new JSEngineAndroidx$execute$2(this.$wrappedExpr, this.this$0, interfaceC8489yF);
        jSEngineAndroidx$execute$2.L$0 = obj;
        return jSEngineAndroidx$execute$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C13676wA0 c13676wA0, InterfaceC8489yF interfaceC8489yF) {
        return ((JSEngineAndroidx$execute$2) create(c13676wA0, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C9696Ti0 c9696Ti0;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            ListenableFuture m35329g = ((C13676wA0) this.L$0).m35329g(this.$wrappedExpr);
            AbstractC10379bz0.m10864p(m35329g, "isolate.evaluateJavaScriptAsync(wrappedExpr)");
            this.label = 1;
            obj = ListenableFutureAwaitKt.await(m35329g, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        String str = (String) obj;
        if (str == null || str.length() == 0 || AbstractC10379bz0.m10859k(str, AdError.UNDEFINED_DOMAIN)) {
            return null;
        }
        c9696Ti0 = this.this$0.gson;
        return c9696Ti0.m7074d(str, Object.class);
    }
}
