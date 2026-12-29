package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.Cb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC3334Cb<T> {

    /* renamed from: com.ironsource.Cb$a */
    public static final class a<T> implements InterfaceC3334Cb<T> {

        /* renamed from: a */
        private final IronSourceError f28220a;

        public a(IronSourceError ironSourceError) {
            AbstractC10379bz0.m10865q(ironSourceError, "error");
            this.f28220a = ironSourceError;
        }

        /* renamed from: a */
        public final IronSourceError m17923a() {
            return this.f28220a;
        }

        /* renamed from: b */
        public final IronSourceError m17924b() {
            return this.f28220a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && AbstractC10379bz0.m10859k(this.f28220a, ((a) obj).f28220a);
        }

        public int hashCode() {
            return this.f28220a.hashCode();
        }

        public String toString() {
            return "Failure(error=" + this.f28220a + ")";
        }

        /* renamed from: a */
        public final a<T> m17922a(IronSourceError ironSourceError) {
            AbstractC10379bz0.m10865q(ironSourceError, "error");
            return new a<>(ironSourceError);
        }

        /* renamed from: a */
        public static /* synthetic */ a m17921a(a aVar, IronSourceError ironSourceError, int i, Object obj) {
            if ((i & 1) != 0) {
                ironSourceError = aVar.f28220a;
            }
            return aVar.m17922a(ironSourceError);
        }
    }

    /* renamed from: com.ironsource.Cb$b */
    public static final class b<T> implements InterfaceC3334Cb<T> {

        /* renamed from: a */
        private final T f28221a;

        public b(T t) {
            this.f28221a = t;
        }

        /* renamed from: a */
        public final T m17927a() {
            return this.f28221a;
        }

        /* renamed from: b */
        public final T m17928b() {
            return this.f28221a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && AbstractC10379bz0.m10859k(this.f28221a, ((b) obj).f28221a);
        }

        public int hashCode() {
            T t = this.f28221a;
            if (t == null) {
                return 0;
            }
            return t.hashCode();
        }

        public String toString() {
            return AbstractC9327Mm1.m4810q(this.f28221a, "Success(value=", ")");
        }

        /* renamed from: a */
        public final b<T> m17926a(T t) {
            return new b<>(t);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ b m17925a(b bVar, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = bVar.f28221a;
            }
            return bVar.m17926a(obj);
        }
    }
}
