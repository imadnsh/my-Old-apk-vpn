package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC8323vk;
import p000.C1624YX;
import p000.C1691ZX;

/* renamed from: com.ironsource.ie */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC5057ie {

    /* renamed from: com.ironsource.ie$a */
    public static final class a implements InterfaceC5057ie {

        /* renamed from: a */
        public static final a f35291a = new a();

        private a() {
        }
    }

    /* renamed from: com.ironsource.ie$b */
    public static final class b implements InterfaceC5057ie {

        /* renamed from: a */
        private final long f35292a;

        public /* synthetic */ b(long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(j);
        }

        /* renamed from: a */
        public final long m22059a() {
            return this.f35292a;
        }

        /* renamed from: b */
        public final long m22061b() {
            return this.f35292a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C1691ZX.m8999e(this.f35292a, ((b) obj).f35292a);
        }

        public int hashCode() {
            long j = this.f35292a;
            C1624YX c1624yx = C1691ZX.f19391b;
            return Long.hashCode(j);
        }

        public String toString() {
            return AbstractC8323vk.m35203n("Retry(delay=", C1691ZX.m9006l(this.f35292a), ")");
        }

        private b(long j) {
            this.f35292a = j;
        }

        /* renamed from: a */
        public final b m22060a(long j) {
            return new b(j, null);
        }

        /* renamed from: a */
        public static /* synthetic */ b m22058a(b bVar, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = bVar.f35292a;
            }
            return bVar.m22060a(j);
        }
    }
}
