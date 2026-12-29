package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class J40 {

    /* renamed from: a */
    public final C13207tI1 f6825a;

    /* renamed from: b */
    public final InterfaceC13254te0 f6826b;

    /* renamed from: J40$a */
    public static final class C0598a extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C0598a f6827i = new C0598a();

        public C0598a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            AbstractC0740L1 abstractC0740L1 = AbstractC10541cy1.f42956a;
            return Double.valueOf(AbstractC10541cy1.f42956a.mo4230g().nextDouble());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public J40() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r14v6, types: [uQ] */
    /* JADX WARN: Type inference failed for: r14v7, types: [uQ] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0118 -> B:11:0x011d). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m3735a(p000.C1079QA r25, p000.C12900rS0 r26, p000.AbstractC0017AF r27) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.J40.m3735a(QA, rS0, AF):java.lang.Object");
    }

    public J40(C13207tI1 c13207tI1, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(c13207tI1, "policy");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "nextRandom");
        this.f6825a = c13207tI1;
        this.f6826b = interfaceC13254te0;
    }

    public /* synthetic */ J40(C13207tI1 c13207tI1, InterfaceC13254te0 interfaceC13254te0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C13207tI1(0, 0L, 0L, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0L, 63, null) : c13207tI1, (i & 2) != 0 ? C0598a.f6827i : interfaceC13254te0);
    }
}
