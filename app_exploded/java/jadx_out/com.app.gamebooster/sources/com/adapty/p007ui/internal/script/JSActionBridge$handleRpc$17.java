package com.adapty.p007ui.internal.script;

import com.adapty.p007ui.internal.store.Message;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lcom/adapty/ui/internal/script/ActionHandler;", "it", "LTi2;", "invoke", "(Lcom/adapty/ui/internal/script/ActionHandler;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSActionBridge$handleRpc$17 extends EI0 implements Function1 {
    final /* synthetic */ List<Message.JSCallback.ShowAlertDialog.AlertAction> $actions;
    final /* synthetic */ String $callbackId;
    final /* synthetic */ String $message;
    final /* synthetic */ String $title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSActionBridge$handleRpc$17(String str, String str2, List<Message.JSCallback.ShowAlertDialog.AlertAction> list, String str3) {
        super(1);
        this.$title = str;
        this.$message = str2;
        this.$actions = list;
        this.$callbackId = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ActionHandler) obj);
        return Ti2.f14964a;
    }

    public final void invoke(ActionHandler actionHandler) {
        AbstractC10379bz0.m10865q(actionHandler, "it");
        actionHandler.onShowAlertDialog(this.$title, this.$message, this.$actions, this.$callbackId);
    }
}
