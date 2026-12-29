package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.text.StringId;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C6548fC;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.InterfaceC9094Ie0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000j\u0002`\u0004H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"Lkotlin/Function2;", "Lcom/adapty/ui/internal/text/StringId;", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "Lcom/adapty/ui/internal/text/StringWrapper;", "Lcom/adapty/ui/internal/ui/element/ResolveText;", "invoke", "()LIe0;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CompositionLocalUtilsKt$LocalResolveText$1 extends EI0 implements InterfaceC13254te0 {
    public static final CompositionLocalUtilsKt$LocalResolveText$1 INSTANCE = new CompositionLocalUtilsKt$LocalResolveText$1();

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringId;", "<anonymous parameter 0>", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "<anonymous parameter 1>", "", "invoke", "(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;LXB;I)Ljava/lang/Void;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.internal.ui.CompositionLocalUtilsKt$LocalResolveText$1$1 */
    public static final class C22541 extends EI0 implements InterfaceC9094Ie0 {
        public static final C22541 INSTANCE = new C22541();

        public C22541() {
            super(4);
        }

        @Override // p000.InterfaceC9094Ie0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return invoke((StringId) obj, (BaseTextElement.Attributes) obj2, (InterfaceC1537XB) obj3, ((Number) obj4).intValue());
        }

        public final Void invoke(StringId stringId, BaseTextElement.Attributes attributes, InterfaceC1537XB interfaceC1537XB, int i) {
            AbstractC10379bz0.m10865q(stringId, "$anonymous$parameter$0$");
            ((C6548fC) interfaceC1537XB).m29338Z(472102028);
            throw new IllegalStateException("LocalResolveText not provided");
        }
    }

    public CompositionLocalUtilsKt$LocalResolveText$1() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public final InterfaceC9094Ie0 invoke() {
        return C22541.INSTANCE;
    }
}
