package com.google.firebase.datastorage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10356br1;
import p000.AbstractC13426uh0;
import p000.C13157t00;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC1284TJ;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.google.firebase.datastorage.JavaDataStorage$getAllSync$1", m28806f = "JavaDataStorage.kt", m28807l = {170}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LSG;", "", "LZq1;", "", "<anonymous>", "(LSG;)Ljava/util/Map;"}, m32051k = 3, m32052mv = {2, 0, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JavaDataStorage$getAllSync$1 extends P32 implements Function2 {
    int label;
    final /* synthetic */ JavaDataStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaDataStorage$getAllSync$1(JavaDataStorage javaDataStorage, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = javaDataStorage;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new JavaDataStorage$getAllSync$1(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((JavaDataStorage$getAllSync$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        InterfaceC1284TJ interfaceC1284TJ;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            interfaceC1284TJ = this.this$0.dataStore;
            InterfaceC13999y90 data = interfaceC1284TJ.getData();
            this.label = 1;
            obj = C90.m1053E(data, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        AbstractC10356br1 abstractC10356br1 = (AbstractC10356br1) obj;
        return abstractC10356br1 != null ? abstractC10356br1.mo3409a() : C13157t00.f57499a;
    }
}
