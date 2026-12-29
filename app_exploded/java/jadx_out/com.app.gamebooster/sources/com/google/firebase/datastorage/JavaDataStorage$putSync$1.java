package com.google.firebase.datastorage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C10037Zq1;
import p000.C10683dr1;
import p000.EnumC1281TG;
import p000.I31;
import p000.InterfaceC1218SG;
import p000.InterfaceC1284TJ;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1", m28806f = "JavaDataStorage.kt", m28807l = {145}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lbr1;", "<anonymous>", "(LSG;)Lbr1;"}, m32051k = 3, m32052mv = {2, 0, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JavaDataStorage$putSync$1 extends P32 implements Function2 {
    final /* synthetic */ C10037Zq1 $key;
    final /* synthetic */ T $value;
    int label;
    final /* synthetic */ JavaDataStorage this$0;

    @InterfaceC6427dM(m28805c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1$1", m28806f = "JavaDataStorage.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LI31;", "it", "LTi2;", "<anonymous>", "(LI31;)V"}, m32051k = 3, m32052mv = {2, 0, 0})
    /* renamed from: com.google.firebase.datastorage.JavaDataStorage$putSync$1$1 */
    public static final class C30301 extends P32 implements Function2 {
        final /* synthetic */ C10037Zq1 $key;
        final /* synthetic */ T $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30301(C10037Zq1 c10037Zq1, T t, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$key = c10037Zq1;
            this.$value = t;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C30301 c30301 = new C30301(this.$key, this.$value, interfaceC8489yF);
            c30301.L$0 = obj;
            return c30301;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(I31 i31, InterfaceC8489yF interfaceC8489yF) {
            return ((C30301) create(i31, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            ((I31) this.L$0).m3413g(this.$key, this.$value);
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaDataStorage$putSync$1(JavaDataStorage javaDataStorage, C10037Zq1 c10037Zq1, T t, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = javaDataStorage;
        this.$key = c10037Zq1;
        this.$value = t;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new JavaDataStorage$putSync$1(this.this$0, this.$key, this.$value, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((JavaDataStorage$putSync$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        InterfaceC1284TJ interfaceC1284TJ;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        interfaceC1284TJ = this.this$0.dataStore;
        C30301 c30301 = new C30301(this.$key, this.$value, null);
        this.label = 1;
        Object mo142a = interfaceC1284TJ.mo142a(new C10683dr1(c30301, null), this);
        return mo142a == enumC1281TG ? enumC1281TG : mo142a;
    }
}
