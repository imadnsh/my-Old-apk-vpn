package com.adapty.p007ui.internal.script;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lcom/adapty/ui/internal/script/ActionHandler;", "it", "LTi2;", "invoke", "(Lcom/adapty/ui/internal/script/ActionHandler;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSActionBridge$handleRpc$5 extends EI0 implements Function1 {
    final /* synthetic */ String $callbackId;
    final /* synthetic */ String $openIn;
    final /* synthetic */ String $paywallId;
    final /* synthetic */ String $productId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSActionBridge$handleRpc$5(String str, String str2, String str3, String str4) {
        super(1);
        this.$productId = str;
        this.$paywallId = str2;
        this.$openIn = str3;
        this.$callbackId = str4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ActionHandler) obj);
        return Ti2.f14964a;
    }

    public final void invoke(ActionHandler actionHandler) {
        AbstractC10379bz0.m10865q(actionHandler, "it");
        actionHandler.onWebPurchaseProduct(this.$productId, this.$paywallId, this.$openIn, this.$callbackId);
    }
}
