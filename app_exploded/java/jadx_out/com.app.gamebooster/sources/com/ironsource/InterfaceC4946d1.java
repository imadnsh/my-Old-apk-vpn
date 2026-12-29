package com.ironsource;

import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.d1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC4946d1 {

    /* renamed from: com.ironsource.d1$a */
    public static final class a implements InterfaceC4946d1 {

        /* renamed from: a */
        private final String f34810a;

        public a(String str) {
            AbstractC10379bz0.m10865q(str, "reason");
            this.f34810a = str;
        }

        /* renamed from: a */
        public final String m21349a() {
            return this.f34810a;
        }

        /* renamed from: b */
        public final String m21350b() {
            return this.f34810a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && AbstractC10379bz0.m10859k(this.f34810a, ((a) obj).f34810a);
        }

        public int hashCode() {
            return this.f34810a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("Invalid(reason=", this.f34810a, ")");
        }

        /* renamed from: a */
        public final a m21348a(String str) {
            AbstractC10379bz0.m10865q(str, "reason");
            return new a(str);
        }

        /* renamed from: a */
        public static /* synthetic */ a m21347a(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.f34810a;
            }
            return aVar.m21348a(str);
        }
    }

    /* renamed from: com.ironsource.d1$b */
    public static final class b implements InterfaceC4946d1 {

        /* renamed from: a */
        public static final b f34811a = new b();

        private b() {
        }
    }
}
