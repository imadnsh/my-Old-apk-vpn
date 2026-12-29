package com.ironsource;

import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;
import p000.InterfaceC11564jD1;
import p000.InterfaceC12711qF0;

/* renamed from: com.ironsource.q7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5252q7 {

    /* renamed from: com.ironsource.q7$a */
    public static final class a implements InterfaceC11564jD1 {

        /* renamed from: a */
        private WeakReference<T> f37070a;

        public a(T t) {
            this.f37070a = new WeakReference<>(t);
        }

        /* renamed from: a */
        public final WeakReference<T> m23456a() {
            return this.f37070a;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Object] */
        @Override // p000.InterfaceC11238hD1
        public T getValue(Object obj, InterfaceC12711qF0 interfaceC12711qF0) {
            AbstractC10379bz0.m10865q(obj, "thisRef");
            AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
            return this.f37070a.get();
        }

        @Override // p000.InterfaceC11564jD1
        public void setValue(Object obj, InterfaceC12711qF0 interfaceC12711qF0, T t) {
            AbstractC10379bz0.m10865q(obj, "thisRef");
            AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
            this.f37070a = new WeakReference<>(t);
        }

        /* renamed from: a */
        public final void m23457a(WeakReference<T> weakReference) {
            AbstractC10379bz0.m10865q(weakReference, "<set-?>");
            this.f37070a = weakReference;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC11564jD1 m23455a(Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = null;
        }
        return m23454a(obj);
    }

    /* renamed from: a */
    public static final <T> InterfaceC11564jD1 m23454a(T t) {
        return new a(t);
    }
}
