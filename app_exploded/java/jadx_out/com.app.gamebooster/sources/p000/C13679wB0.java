package p000;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: wB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13679wB0 implements InterfaceC12770qf2 {

    /* renamed from: c */
    public static final C13516vB0 f59576c;

    /* renamed from: d */
    public static final C13516vB0 f59577d;

    /* renamed from: a */
    public final C11437iV1 f59578a;

    /* renamed from: b */
    public final ConcurrentHashMap f59579b = new ConcurrentHashMap();

    static {
        int i = 0;
        f59576c = new C13516vB0(i);
        f59577d = new C13516vB0(i);
    }

    public C13679wB0(C11437iV1 c11437iV1) {
        this.f59578a = c11437iV1;
    }

    /* renamed from: a */
    public final AbstractC12607pf2 m35340a(C11437iV1 c11437iV1, C9696Ti0 c9696Ti0, Rg2 rg2, InterfaceC13353uB0 interfaceC13353uB0, boolean z) {
        AbstractC12607pf2 abstractC12607pf2;
        Object mo5470w = c11437iV1.m30301h(Rg2.get(interfaceC13353uB0.value())).mo5470w();
        boolean nullSafe = interfaceC13353uB0.nullSafe();
        if (mo5470w instanceof AbstractC12607pf2) {
            abstractC12607pf2 = (AbstractC12607pf2) mo5470w;
        } else if (mo5470w instanceof InterfaceC12770qf2) {
            InterfaceC12770qf2 interfaceC12770qf2 = (InterfaceC12770qf2) mo5470w;
            if (z) {
                InterfaceC12770qf2 interfaceC12770qf22 = (InterfaceC12770qf2) this.f59579b.putIfAbsent(rg2.getRawType(), interfaceC12770qf2);
                if (interfaceC12770qf22 != null) {
                    interfaceC12770qf2 = interfaceC12770qf22;
                }
            }
            abstractC12607pf2 = interfaceC12770qf2.create(c9696Ti0, rg2);
        } else {
            boolean z2 = mo5470w instanceof InterfaceC13030sC0;
            if (!z2 && !(mo5470w instanceof MB0)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + mo5470w.getClass().getName() + " as a @JsonAdapter for " + rg2.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            De2 de2 = new De2(z2 ? (InterfaceC13030sC0) mo5470w : null, mo5470w instanceof MB0 ? (MB0) mo5470w : null, c9696Ti0, rg2, z ? f59576c : f59577d, nullSafe);
            nullSafe = false;
            abstractC12607pf2 = de2;
        }
        return (abstractC12607pf2 == null || !nullSafe) ? abstractC12607pf2 : abstractC12607pf2.nullSafe();
    }

    @Override // p000.InterfaceC12770qf2
    public final AbstractC12607pf2 create(C9696Ti0 c9696Ti0, Rg2 rg2) {
        InterfaceC13353uB0 interfaceC13353uB0 = (InterfaceC13353uB0) rg2.getRawType().getAnnotation(InterfaceC13353uB0.class);
        if (interfaceC13353uB0 == null) {
            return null;
        }
        return m35340a(this.f59578a, c9696Ti0, rg2, interfaceC13353uB0, true);
    }
}
