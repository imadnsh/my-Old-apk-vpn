package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.k0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC5081k0 {

    /* renamed from: com.ironsource.k0$a */
    public static final class a implements InterfaceC5081k0 {

        /* renamed from: c */
        public static final C8632a f35350c = new C8632a(null);

        /* renamed from: a */
        private final String f35351a;

        /* renamed from: b */
        private final boolean f35352b;

        /* renamed from: com.ironsource.k0$a$a, reason: collision with other inner class name */
        public static final class C8632a {
            public /* synthetic */ C8632a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final a m22137a(String str) {
                return new a(str);
            }

            private C8632a() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: a */
        public final a m22134a(String str) {
            return new a(str);
        }

        /* renamed from: b */
        public final String m22135b() {
            return this.f35351a;
        }

        /* renamed from: c */
        public final String m22136c() {
            return this.f35351a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && AbstractC10379bz0.m10859k(this.f35351a, ((a) obj).f35351a);
        }

        public int hashCode() {
            String str = this.f35351a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("NotReady(reason=", this.f35351a, ")");
        }

        public a(String str) {
            this.f35351a = str;
        }

        /* renamed from: a */
        public static /* synthetic */ a m22133a(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.f35351a;
            }
            return aVar.m22134a(str);
        }

        public /* synthetic */ a(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // com.ironsource.InterfaceC5081k0
        /* renamed from: a */
        public boolean mo22132a() {
            return this.f35352b;
        }
    }

    /* renamed from: com.ironsource.k0$b */
    public static final class b implements InterfaceC5081k0 {

        /* renamed from: a */
        public static final b f35353a = new b();

        /* renamed from: b */
        private static final boolean f35354b = true;

        private b() {
        }

        @Override // com.ironsource.InterfaceC5081k0
        /* renamed from: a */
        public boolean mo22132a() {
            return f35354b;
        }
    }

    /* renamed from: a */
    boolean mo22132a();
}
