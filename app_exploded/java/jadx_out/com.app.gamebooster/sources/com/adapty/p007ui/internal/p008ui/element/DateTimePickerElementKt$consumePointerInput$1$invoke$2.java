package com.adapty.p007ui.internal.p008ui.element;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC11248hI1;
import p000.InterfaceC6427dM;
import p000.InterfaceC7978ql;
import p000.InterfaceC8489yF;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.DateTimePickerElementKt$consumePointerInput$1$invoke$2", m28806f = "DateTimePickerElement.kt", m28807l = {463}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"Lql;", "LTi2;", "<anonymous>", "(Lql;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$consumePointerInput$1$invoke$2 extends AbstractC11248hI1 implements Function2 {
    private /* synthetic */ Object L$0;
    int label;

    public DateTimePickerElementKt$consumePointerInput$1$invoke$2(InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        DateTimePickerElementKt$consumePointerInput$1$invoke$2 dateTimePickerElementKt$consumePointerInput$1$invoke$2 = new DateTimePickerElementKt$consumePointerInput$1$invoke$2(interfaceC8489yF);
        dateTimePickerElementKt$consumePointerInput$1$invoke$2.L$0 = obj;
        return dateTimePickerElementKt$consumePointerInput$1$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC7978ql interfaceC7978ql, InterfaceC8489yF interfaceC8489yF) {
        return ((DateTimePickerElementKt$consumePointerInput$1$invoke$2) create(interfaceC7978ql, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0042 A[LOOP:0: B:6:0x003c->B:8:0x0042, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002f -> B:5:0x0032). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r5.L$0
            ql r1 = (p000.InterfaceC7978ql) r1
            p000.AbstractC13426uh0.m34954S(r6)
            goto L32
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            p000.AbstractC13426uh0.m34954S(r6)
            java.lang.Object r6 = r5.L$0
            ql r6 = (p000.InterfaceC7978ql) r6
        L20:
            Np1 r1 = p000.EnumC9387Np1.f10455a
            r5.L$0 = r6
            r5.label = r2
            X32 r6 = (p000.X32) r6
            java.lang.Object r1 = r6.m8119c(r1, r5)
            if (r1 != r0) goto L2f
            return r0
        L2f:
            r4 = r1
            r1 = r6
            r6 = r4
        L32:
            Lp1 r6 = (p000.C9279Lp1) r6
            java.lang.Object r6 = r6.f8964a
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L3c:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L4c
            java.lang.Object r3 = r6.next()
            Up1 r3 = (p000.C9765Up1) r3
            r3.m7423a()
            goto L3c
        L4c:
            r6 = r1
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.DateTimePickerElementKt$consumePointerInput$1$invoke$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
