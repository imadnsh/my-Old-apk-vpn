package com.adapty.p007ui.internal.p008ui;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.C6548fC;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00010\u0000j\u0002`\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lkotlin/Function0;", "Lcom/adapty/ui/internal/script/StateAccessor;", "Lcom/adapty/ui/internal/ui/element/ResolveState;", "invoke", "()Lkotlin/jvm/functions/Function2;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CompositionLocalUtilsKt$LocalResolveState$1 extends EI0 implements InterfaceC13254te0 {
    public static final CompositionLocalUtilsKt$LocalResolveState$1 INSTANCE = new CompositionLocalUtilsKt$LocalResolveState$1();

    @Metadata(m32049d1 = {"\u0000\b\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"", "invoke", "(LXB;I)Ljava/lang/Void;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.internal.ui.CompositionLocalUtilsKt$LocalResolveState$1$1 */
    public static final class C22531 extends EI0 implements Function2 {
        public static final C22531 INSTANCE = new C22531();

        public C22531() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        }

        public final Void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
            ((C6548fC) interfaceC1537XB).m29338Z(-2107319635);
            throw new IllegalStateException("LocalResolveState not provided");
        }
    }

    public CompositionLocalUtilsKt$LocalResolveState$1() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public final Function2 invoke() {
        return C22531.INSTANCE;
    }
}
