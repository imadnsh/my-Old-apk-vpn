package p000;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* renamed from: sU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8104sU {

    /* renamed from: a */
    public final Object f57011a;

    /* renamed from: b */
    public final Object f57012b;

    /* renamed from: c */
    public final Object f57013c;

    /* renamed from: d */
    public final Object f57014d;

    /* renamed from: e */
    public final Object f57015e;

    /* renamed from: f */
    public final Object f57016f;

    public C8104sU(final C8175tU c8175tU) {
        OM0 om0 = OM0.f10861a;
        this.f57011a = AbstractC13019s81.m34079V(om0, new C7961qU(c8175tU, 1));
        final int i = 0;
        this.f57012b = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0(this) { // from class: rU

            /* renamed from: b */
            public final /* synthetic */ C8104sU f56173b;

            {
                this.f56173b = this;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.Lazy] */
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        Q60 q60 = (Q60) this.f56173b.f57011a.getValue();
                        C8175tU c8175tU2 = c8175tU;
                        C6773ig c6773ig = c8175tU2.f57753b;
                        C9076Hw0 m30359h = c6773ig.m30359h(0);
                        AbstractC10379bz0.m10864p(m30359h, "getPooledByteBufferFactory(...)");
                        C6454dm m30360i = c6773ig.m30360i();
                        AbstractC10379bz0.m10864p(m30360i, "getPooledByteStreams(...)");
                        C8097sN c8097sN = (C8097sN) c8175tU2.f57754c;
                        ExecutorService executorService = (ExecutorService) c8097sN.f56941e;
                        AbstractC10379bz0.m10864p(executorService, "forLocalStorageRead(...)");
                        ExecutorService executorService2 = (ExecutorService) c8097sN.f56941e;
                        AbstractC10379bz0.m10864p(executorService2, "forLocalStorageWrite(...)");
                        return new C7841or(q60, m30359h, m30360i, executorService, executorService2, c8175tU2.f57755d);
                    case 1:
                        Q60 q602 = (Q60) this.f56173b.f57013c.getValue();
                        C8175tU c8175tU3 = c8175tU;
                        C6773ig c6773ig2 = c8175tU3.f57753b;
                        C9076Hw0 m30359h2 = c6773ig2.m30359h(0);
                        AbstractC10379bz0.m10864p(m30359h2, "getPooledByteBufferFactory(...)");
                        C6454dm m30360i2 = c6773ig2.m30360i();
                        AbstractC10379bz0.m10864p(m30360i2, "getPooledByteStreams(...)");
                        C8097sN c8097sN2 = (C8097sN) c8175tU3.f57754c;
                        ExecutorService executorService3 = (ExecutorService) c8097sN2.f56941e;
                        AbstractC10379bz0.m10864p(executorService3, "forLocalStorageRead(...)");
                        ExecutorService executorService4 = (ExecutorService) c8097sN2.f56941e;
                        AbstractC10379bz0.m10864p(executorService4, "forLocalStorageWrite(...)");
                        return new C7841or(q602, m30359h2, m30360i2, executorService3, executorService4, c8175tU3.f57755d);
                    default:
                        C8175tU c8175tU4 = c8175tU;
                        V20 v20 = c8175tU4.f57754c;
                        C6773ig c6773ig3 = c8175tU4.f57753b;
                        Map map = (Map) this.f56173b.f57015e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            Q60 q603 = (Q60) entry.getValue();
                            C9076Hw0 m30359h3 = c6773ig3.m30359h(0);
                            AbstractC10379bz0.m10864p(m30359h3, "getPooledByteBufferFactory(...)");
                            C6454dm m30360i3 = c6773ig3.m30360i();
                            AbstractC10379bz0.m10864p(m30360i3, "getPooledByteStreams(...)");
                            C8097sN c8097sN3 = (C8097sN) v20;
                            ExecutorService executorService5 = (ExecutorService) c8097sN3.f56941e;
                            AbstractC10379bz0.m10864p(executorService5, "forLocalStorageRead(...)");
                            ExecutorService executorService6 = (ExecutorService) c8097sN3.f56941e;
                            AbstractC10379bz0.m10864p(executorService6, "forLocalStorageWrite(...)");
                            linkedHashMap.put(key, new C7841or(q603, m30359h3, m30360i3, executorService5, executorService6, c8175tU4.f57755d));
                        }
                        return new C13133ss0(linkedHashMap);
                }
            }
        });
        this.f57013c = AbstractC13019s81.m34079V(om0, new C7961qU(c8175tU, 2));
        final int i2 = 1;
        this.f57014d = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0(this) { // from class: rU

            /* renamed from: b */
            public final /* synthetic */ C8104sU f56173b;

            {
                this.f56173b = this;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.Lazy] */
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        Q60 q60 = (Q60) this.f56173b.f57011a.getValue();
                        C8175tU c8175tU2 = c8175tU;
                        C6773ig c6773ig = c8175tU2.f57753b;
                        C9076Hw0 m30359h = c6773ig.m30359h(0);
                        AbstractC10379bz0.m10864p(m30359h, "getPooledByteBufferFactory(...)");
                        C6454dm m30360i = c6773ig.m30360i();
                        AbstractC10379bz0.m10864p(m30360i, "getPooledByteStreams(...)");
                        C8097sN c8097sN = (C8097sN) c8175tU2.f57754c;
                        ExecutorService executorService = (ExecutorService) c8097sN.f56941e;
                        AbstractC10379bz0.m10864p(executorService, "forLocalStorageRead(...)");
                        ExecutorService executorService2 = (ExecutorService) c8097sN.f56941e;
                        AbstractC10379bz0.m10864p(executorService2, "forLocalStorageWrite(...)");
                        return new C7841or(q60, m30359h, m30360i, executorService, executorService2, c8175tU2.f57755d);
                    case 1:
                        Q60 q602 = (Q60) this.f56173b.f57013c.getValue();
                        C8175tU c8175tU3 = c8175tU;
                        C6773ig c6773ig2 = c8175tU3.f57753b;
                        C9076Hw0 m30359h2 = c6773ig2.m30359h(0);
                        AbstractC10379bz0.m10864p(m30359h2, "getPooledByteBufferFactory(...)");
                        C6454dm m30360i2 = c6773ig2.m30360i();
                        AbstractC10379bz0.m10864p(m30360i2, "getPooledByteStreams(...)");
                        C8097sN c8097sN2 = (C8097sN) c8175tU3.f57754c;
                        ExecutorService executorService3 = (ExecutorService) c8097sN2.f56941e;
                        AbstractC10379bz0.m10864p(executorService3, "forLocalStorageRead(...)");
                        ExecutorService executorService4 = (ExecutorService) c8097sN2.f56941e;
                        AbstractC10379bz0.m10864p(executorService4, "forLocalStorageWrite(...)");
                        return new C7841or(q602, m30359h2, m30360i2, executorService3, executorService4, c8175tU3.f57755d);
                    default:
                        C8175tU c8175tU4 = c8175tU;
                        V20 v20 = c8175tU4.f57754c;
                        C6773ig c6773ig3 = c8175tU4.f57753b;
                        Map map = (Map) this.f56173b.f57015e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            Q60 q603 = (Q60) entry.getValue();
                            C9076Hw0 m30359h3 = c6773ig3.m30359h(0);
                            AbstractC10379bz0.m10864p(m30359h3, "getPooledByteBufferFactory(...)");
                            C6454dm m30360i3 = c6773ig3.m30360i();
                            AbstractC10379bz0.m10864p(m30360i3, "getPooledByteStreams(...)");
                            C8097sN c8097sN3 = (C8097sN) v20;
                            ExecutorService executorService5 = (ExecutorService) c8097sN3.f56941e;
                            AbstractC10379bz0.m10864p(executorService5, "forLocalStorageRead(...)");
                            ExecutorService executorService6 = (ExecutorService) c8097sN3.f56941e;
                            AbstractC10379bz0.m10864p(executorService6, "forLocalStorageWrite(...)");
                            linkedHashMap.put(key, new C7841or(q603, m30359h3, m30360i3, executorService5, executorService6, c8175tU4.f57755d));
                        }
                        return new C13133ss0(linkedHashMap);
                }
            }
        });
        this.f57015e = AbstractC13019s81.m34079V(om0, new C8475y2(c8175tU, this));
        final int i3 = 2;
        this.f57016f = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0(this) { // from class: rU

            /* renamed from: b */
            public final /* synthetic */ C8104sU f56173b;

            {
                this.f56173b = this;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.Lazy] */
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        Q60 q60 = (Q60) this.f56173b.f57011a.getValue();
                        C8175tU c8175tU2 = c8175tU;
                        C6773ig c6773ig = c8175tU2.f57753b;
                        C9076Hw0 m30359h = c6773ig.m30359h(0);
                        AbstractC10379bz0.m10864p(m30359h, "getPooledByteBufferFactory(...)");
                        C6454dm m30360i = c6773ig.m30360i();
                        AbstractC10379bz0.m10864p(m30360i, "getPooledByteStreams(...)");
                        C8097sN c8097sN = (C8097sN) c8175tU2.f57754c;
                        ExecutorService executorService = (ExecutorService) c8097sN.f56941e;
                        AbstractC10379bz0.m10864p(executorService, "forLocalStorageRead(...)");
                        ExecutorService executorService2 = (ExecutorService) c8097sN.f56941e;
                        AbstractC10379bz0.m10864p(executorService2, "forLocalStorageWrite(...)");
                        return new C7841or(q60, m30359h, m30360i, executorService, executorService2, c8175tU2.f57755d);
                    case 1:
                        Q60 q602 = (Q60) this.f56173b.f57013c.getValue();
                        C8175tU c8175tU3 = c8175tU;
                        C6773ig c6773ig2 = c8175tU3.f57753b;
                        C9076Hw0 m30359h2 = c6773ig2.m30359h(0);
                        AbstractC10379bz0.m10864p(m30359h2, "getPooledByteBufferFactory(...)");
                        C6454dm m30360i2 = c6773ig2.m30360i();
                        AbstractC10379bz0.m10864p(m30360i2, "getPooledByteStreams(...)");
                        C8097sN c8097sN2 = (C8097sN) c8175tU3.f57754c;
                        ExecutorService executorService3 = (ExecutorService) c8097sN2.f56941e;
                        AbstractC10379bz0.m10864p(executorService3, "forLocalStorageRead(...)");
                        ExecutorService executorService4 = (ExecutorService) c8097sN2.f56941e;
                        AbstractC10379bz0.m10864p(executorService4, "forLocalStorageWrite(...)");
                        return new C7841or(q602, m30359h2, m30360i2, executorService3, executorService4, c8175tU3.f57755d);
                    default:
                        C8175tU c8175tU4 = c8175tU;
                        V20 v20 = c8175tU4.f57754c;
                        C6773ig c6773ig3 = c8175tU4.f57753b;
                        Map map = (Map) this.f56173b.f57015e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            Q60 q603 = (Q60) entry.getValue();
                            C9076Hw0 m30359h3 = c6773ig3.m30359h(0);
                            AbstractC10379bz0.m10864p(m30359h3, "getPooledByteBufferFactory(...)");
                            C6454dm m30360i3 = c6773ig3.m30360i();
                            AbstractC10379bz0.m10864p(m30360i3, "getPooledByteStreams(...)");
                            C8097sN c8097sN3 = (C8097sN) v20;
                            ExecutorService executorService5 = (ExecutorService) c8097sN3.f56941e;
                            AbstractC10379bz0.m10864p(executorService5, "forLocalStorageRead(...)");
                            ExecutorService executorService6 = (ExecutorService) c8097sN3.f56941e;
                            AbstractC10379bz0.m10864p(executorService6, "forLocalStorageWrite(...)");
                            linkedHashMap.put(key, new C7841or(q603, m30359h3, m30360i3, executorService5, executorService6, c8175tU4.f57755d));
                        }
                        return new C13133ss0(linkedHashMap);
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: a */
    public final C13133ss0 m34240a() {
        Object value = this.f57016f.getValue();
        AbstractC10379bz0.m10864p(value, "getValue(...)");
        return (C13133ss0) value;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: b */
    public final C7841or m34241b() {
        return (C7841or) this.f57012b.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: c */
    public final C7841or m34242c() {
        return (C7841or) this.f57014d.getValue();
    }
}
