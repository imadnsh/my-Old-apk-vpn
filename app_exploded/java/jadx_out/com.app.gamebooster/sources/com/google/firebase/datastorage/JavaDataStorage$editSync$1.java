package com.google.firebase.datastorage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10356br1;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C10683dr1;
import p000.EnumC1281TG;
import p000.I31;
import p000.InterfaceC1218SG;
import p000.InterfaceC1284TJ;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1", m28806f = "JavaDataStorage.kt", m28807l = {220}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lbr1;", "<anonymous>", "(LSG;)Lbr1;"}, m32051k = 3, m32052mv = {2, 0, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JavaDataStorage$editSync$1 extends P32 implements Function2 {
    final /* synthetic */ Function1 $transform;
    int label;
    final /* synthetic */ JavaDataStorage this$0;

    @InterfaceC6427dM(m28805c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1$1", m28806f = "JavaDataStorage.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LI31;", "it", "LTi2;", "<anonymous>", "(LI31;)V"}, m32051k = 3, m32052mv = {2, 0, 0})
    /* renamed from: com.google.firebase.datastorage.JavaDataStorage$editSync$1$1 */
    public static final class C30291 extends P32 implements Function2 {
        final /* synthetic */ Function1 $transform;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30291(Function1 function1, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$transform = function1;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C30291 c30291 = new C30291(this.$transform, interfaceC8489yF);
            c30291.L$0 = obj;
            return c30291;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(I31 i31, InterfaceC8489yF interfaceC8489yF) {
            return ((C30291) create(i31, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            this.$transform.invoke((I31) this.L$0);
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaDataStorage$editSync$1(JavaDataStorage javaDataStorage, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = javaDataStorage;
        this.$transform = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new JavaDataStorage$editSync$1(this.this$0, this.$transform, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((JavaDataStorage$editSync$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ThreadLocal threadLocal;
        ThreadLocal threadLocal2;
        ThreadLocal threadLocal3;
        InterfaceC1284TJ interfaceC1284TJ;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                threadLocal2 = this.this$0.editLock;
                Object obj2 = threadLocal2.get();
                Boolean bool = Boolean.TRUE;
                if (AbstractC10379bz0.m10859k(obj2, bool)) {
                    throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                }
                threadLocal3 = this.this$0.editLock;
                threadLocal3.set(bool);
                interfaceC1284TJ = this.this$0.dataStore;
                C30291 c30291 = new C30291(this.$transform, null);
                this.label = 1;
                obj = interfaceC1284TJ.mo142a(new C10683dr1(c30291, null), this);
                if (obj == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return (AbstractC10356br1) obj;
        } finally {
            threadLocal = this.this$0.editLock;
            threadLocal.set(Boolean.FALSE);
        }
    }
}
