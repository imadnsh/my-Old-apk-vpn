package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.o7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface InterfaceC5214o7 {

    /* renamed from: com.ironsource.o7$a */
    public static final class a implements InterfaceC5214o7 {

        /* renamed from: a */
        private final InterfaceC5107l7 f36901a;

        public a(InterfaceC5107l7 interfaceC5107l7) {
            AbstractC10379bz0.m10865q(interfaceC5107l7, "failure");
            this.f36901a = interfaceC5107l7;
        }

        /* renamed from: a */
        public final InterfaceC5107l7 m23220a() {
            return this.f36901a;
        }

        /* renamed from: b */
        public final InterfaceC5107l7 m23222b() {
            return this.f36901a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && AbstractC10379bz0.m10859k(this.f36901a, ((a) obj).f36901a);
        }

        public int hashCode() {
            return this.f36901a.hashCode();
        }

        public String toString() {
            return "Failure(failure=" + this.f36901a + ")";
        }

        /* renamed from: a */
        public final a m23221a(InterfaceC5107l7 interfaceC5107l7) {
            AbstractC10379bz0.m10865q(interfaceC5107l7, "failure");
            return new a(interfaceC5107l7);
        }

        /* renamed from: a */
        public static /* synthetic */ a m23219a(a aVar, InterfaceC5107l7 interfaceC5107l7, int i, Object obj) {
            if ((i & 1) != 0) {
                interfaceC5107l7 = aVar.f36901a;
            }
            return aVar.m23221a(interfaceC5107l7);
        }

        @Override // com.ironsource.InterfaceC5214o7
        /* renamed from: a */
        public void mo23218a(InterfaceC5233p7 interfaceC5233p7) {
            AbstractC10379bz0.m10865q(interfaceC5233p7, "handler");
            interfaceC5233p7.mo5182a(this.f36901a);
        }
    }

    /* renamed from: a */
    default void mo23218a(InterfaceC5233p7 interfaceC5233p7) {
        AbstractC10379bz0.m10865q(interfaceC5233p7, "handler");
    }
}
