package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: lj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11963lj1 {

    /* renamed from: a */
    public static final C11963lj1 f51764a = new C11963lj1();

    /* renamed from: b */
    public static final AtomicLong f51765b = new AtomicLong(0);

    /* renamed from: c */
    public static final C11037g02 f51766c;

    /* renamed from: d */
    public static final C13360uD1 f51767d;

    /* renamed from: e */
    public static final LinkedHashMap f51768e;

    /* renamed from: f */
    public static Integer f51769f;

    static {
        C11037g02 m2690d = AbstractC8978Ga2.m2690d(C12994s00.f56619a);
        f51766c = m2690d;
        f51767d = new C13360uD1(m2690d);
        f51768e = new LinkedHashMap();
    }

    /* renamed from: a */
    public static void m32308a(long j, long j2) {
        C11037g02 c11037g02 = f51766c;
        Iterable<C11800kj1> iterable = (Iterable) c11037g02.getValue();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable, 10));
        for (C11800kj1 c11800kj1 : iterable) {
            long j3 = c11800kj1.f51084a;
            EnumC12126mj1 enumC12126mj1 = c11800kj1.f51089f;
            if (j3 == j && enumC12126mj1 == EnumC12126mj1.f52656b) {
                c11800kj1 = new C11800kj1(c11800kj1.f51084a, c11800kj1.f51085b, c11800kj1.f51086c, c11800kj1.f51087d, Long.valueOf(j2), enumC12126mj1);
            }
            arrayList.add(c11800kj1);
        }
        c11037g02.getClass();
        c11037g02.m29682k(null, arrayList);
    }

    /* renamed from: b */
    public static void m32309b(C11800kj1 c11800kj1) {
        C11037g02 c11037g02 = f51766c;
        ArrayList m34826v1 = AbstractC8207tz.m34826v1((Collection) c11037g02.getValue());
        m34826v1.add(0, c11800kj1);
        while (m34826v1.size() > 100) {
            m34826v1.remove(Uv2.m7475H(m34826v1));
        }
        c11037g02.getClass();
        c11037g02.m29682k(null, m34826v1);
    }
}
