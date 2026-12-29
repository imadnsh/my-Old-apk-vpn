package com.ironsource;

import com.vungle.ads.internal.executor.FutureC5932b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C12994s00;

/* renamed from: com.ironsource.S5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC3615S5<T> {

    /* renamed from: com.ironsource.S5$a */
    public static final class a<T> implements InterfaceC3615S5<T> {

        /* renamed from: a */
        private final ArrayList<T> f29775a;

        /* renamed from: b */
        private final ArrayList<T> f29776b;

        public a(ArrayList<T> arrayList, ArrayList<T> arrayList2) {
            AbstractC10379bz0.m10865q(arrayList, "a");
            AbstractC10379bz0.m10865q(arrayList2, FutureC5932b.f41786b);
            this.f29775a = arrayList;
            this.f29776b = arrayList2;
        }

        @Override // com.ironsource.InterfaceC3615S5
        public boolean contains(T t) {
            return this.f29775a.contains(t) || this.f29776b.contains(t);
        }

        @Override // com.ironsource.InterfaceC3615S5
        public int size() {
            return this.f29776b.size() + this.f29775a.size();
        }

        @Override // com.ironsource.InterfaceC3615S5
        public List<T> value() {
            return AbstractC8207tz.m34810f1(this.f29776b, this.f29775a);
        }
    }

    /* renamed from: com.ironsource.S5$b */
    public static final class b<T> implements InterfaceC3615S5<T> {

        /* renamed from: a */
        private final InterfaceC3615S5<T> f29777a;

        /* renamed from: b */
        private final Comparator<T> f29778b;

        public b(InterfaceC3615S5<T> interfaceC3615S5, Comparator<T> comparator) {
            AbstractC10379bz0.m10865q(interfaceC3615S5, "collection");
            AbstractC10379bz0.m10865q(comparator, "comparator");
            this.f29777a = interfaceC3615S5;
            this.f29778b = comparator;
        }

        @Override // com.ironsource.InterfaceC3615S5
        public boolean contains(T t) {
            return this.f29777a.contains(t);
        }

        @Override // com.ironsource.InterfaceC3615S5
        public int size() {
            return this.f29777a.size();
        }

        @Override // com.ironsource.InterfaceC3615S5
        public List<T> value() {
            return AbstractC8207tz.m34819o1(this.f29778b, this.f29777a.value());
        }
    }

    /* renamed from: com.ironsource.S5$c */
    public static final class c<T> implements InterfaceC3615S5<T> {

        /* renamed from: a */
        private final int f29779a;

        /* renamed from: b */
        private final List<T> f29780b;

        public c(InterfaceC3615S5<T> interfaceC3615S5, int i) {
            AbstractC10379bz0.m10865q(interfaceC3615S5, "collection");
            this.f29779a = i;
            this.f29780b = interfaceC3615S5.value();
        }

        /* renamed from: a */
        public final List<T> m19564a() {
            int size = this.f29780b.size();
            int i = this.f29779a;
            if (size <= i) {
                return C12994s00.f56619a;
            }
            List<T> list = this.f29780b;
            return list.subList(i, list.size());
        }

        /* renamed from: b */
        public final List<T> m19565b() {
            List<T> list = this.f29780b;
            int size = list.size();
            int i = this.f29779a;
            if (size > i) {
                size = i;
            }
            return list.subList(0, size);
        }

        @Override // com.ironsource.InterfaceC3615S5
        public boolean contains(T t) {
            return this.f29780b.contains(t);
        }

        @Override // com.ironsource.InterfaceC3615S5
        public int size() {
            return this.f29780b.size();
        }

        @Override // com.ironsource.InterfaceC3615S5
        public List<T> value() {
            return this.f29780b;
        }
    }

    boolean contains(T t);

    int size();

    List<T> value();
}
