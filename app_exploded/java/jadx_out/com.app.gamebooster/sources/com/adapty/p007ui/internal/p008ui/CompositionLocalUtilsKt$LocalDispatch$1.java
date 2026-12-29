package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.store.Message;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "invoke", "()Lkotlin/jvm/functions/Function1;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CompositionLocalUtilsKt$LocalDispatch$1 extends EI0 implements InterfaceC13254te0 {
    public static final CompositionLocalUtilsKt$LocalDispatch$1 INSTANCE = new CompositionLocalUtilsKt$LocalDispatch$1();

    @Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Message;", "it", "LTi2;", "invoke", "(Lcom/adapty/ui/internal/store/Message;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.internal.ui.CompositionLocalUtilsKt$LocalDispatch$1$1 */
    public static final class C22521 extends EI0 implements Function1 {
        public static final C22521 INSTANCE = new C22521();

        public C22521() {
            super(1);
        }

        public final void invoke(Message message) {
            AbstractC10379bz0.m10865q(message, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Message) obj);
            return Ti2.f14964a;
        }
    }

    public CompositionLocalUtilsKt$LocalDispatch$1() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public final Function1 invoke() {
        return C22521.INSTANCE;
    }
}
