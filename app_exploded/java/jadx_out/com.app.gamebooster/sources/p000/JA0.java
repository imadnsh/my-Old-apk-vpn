package p000;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.apache.commons.p027io.FilenameUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class JA0 {

    /* renamed from: a */
    public static final String f6870a;

    /* renamed from: b */
    public static final String f6871b;

    /* renamed from: c */
    public static final String f6872c;

    /* renamed from: d */
    public static final String f6873d;

    /* renamed from: e */
    public static final C7576kx f6874e;

    /* renamed from: f */
    public static final C9576Rc0 f6875f;

    /* renamed from: g */
    public static final C7576kx f6876g;

    /* renamed from: h */
    public static final HashMap f6877h;

    /* renamed from: i */
    public static final HashMap f6878i;

    /* renamed from: j */
    public static final HashMap f6879j;

    /* renamed from: k */
    public static final HashMap f6880k;

    /* renamed from: l */
    public static final HashMap f6881l;

    /* renamed from: m */
    public static final HashMap f6882m;

    /* renamed from: n */
    public static final List f6883n;

    static {
        StringBuilder sb = new StringBuilder();
        C10482cf0 c10482cf0 = C10482cf0.f22695c;
        sb.append(c10482cf0.f45727a);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb.append(c10482cf0.f45728b);
        f6870a = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        C10646df0 c10646df0 = C10646df0.f43514c;
        sb2.append(c10646df0.f45727a);
        sb2.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb2.append(c10646df0.f45728b);
        f6871b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        C10972ff0 c10972ff0 = C10972ff0.f45096c;
        sb3.append(c10972ff0.f45727a);
        sb3.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb3.append(c10972ff0.f45728b);
        f6872c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        C10809ef0 c10809ef0 = C10809ef0.f44283c;
        sb4.append(c10809ef0.f45727a);
        sb4.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb4.append(c10809ef0.f45728b);
        f6873d = sb4.toString();
        C7576kx m29592t0 = C10987fk0.m29592t0(new C9576Rc0("kotlin.jvm.functions.FunctionN"));
        f6874e = m29592t0;
        f6875f = m29592t0.m32095a();
        f6876g = CZ1.f2064u;
        m3748d(Class.class);
        f6877h = new HashMap();
        f6878i = new HashMap();
        f6879j = new HashMap();
        f6880k = new HashMap();
        f6881l = new HashMap();
        f6882m = new HashMap();
        C7576kx m29592t02 = C10987fk0.m29592t0(FZ1.f4314B);
        C9576Rc0 c9576Rc0 = FZ1.f4322J;
        C9576Rc0 c9576Rc02 = m29592t02.f51275a;
        IA0 ia0 = new IA0(m3748d(Iterable.class), m29592t02, new C7576kx(c9576Rc02, AbstractC13019s81.m34099h0(c9576Rc0, c9576Rc02), false));
        C7576kx m29592t03 = C10987fk0.m29592t0(FZ1.f4313A);
        C9576Rc0 c9576Rc03 = FZ1.f4321I;
        C9576Rc0 c9576Rc04 = m29592t03.f51275a;
        IA0 ia02 = new IA0(m3748d(Iterator.class), m29592t03, new C7576kx(c9576Rc04, AbstractC13019s81.m34099h0(c9576Rc03, c9576Rc04), false));
        C7576kx m29592t04 = C10987fk0.m29592t0(FZ1.f4315C);
        C9576Rc0 c9576Rc05 = FZ1.f4323K;
        C9576Rc0 c9576Rc06 = m29592t04.f51275a;
        IA0 ia03 = new IA0(m3748d(Collection.class), m29592t04, new C7576kx(c9576Rc06, AbstractC13019s81.m34099h0(c9576Rc05, c9576Rc06), false));
        C7576kx m29592t05 = C10987fk0.m29592t0(FZ1.f4316D);
        C9576Rc0 c9576Rc07 = FZ1.f4324L;
        C9576Rc0 c9576Rc08 = m29592t05.f51275a;
        IA0 ia04 = new IA0(m3748d(List.class), m29592t05, new C7576kx(c9576Rc08, AbstractC13019s81.m34099h0(c9576Rc07, c9576Rc08), false));
        C7576kx m29592t06 = C10987fk0.m29592t0(FZ1.f4318F);
        C9576Rc0 c9576Rc09 = FZ1.f4326N;
        C9576Rc0 c9576Rc010 = m29592t06.f51275a;
        IA0 ia05 = new IA0(m3748d(Set.class), m29592t06, new C7576kx(c9576Rc010, AbstractC13019s81.m34099h0(c9576Rc09, c9576Rc010), false));
        C7576kx m29592t07 = C10987fk0.m29592t0(FZ1.f4317E);
        C9576Rc0 c9576Rc011 = FZ1.f4325M;
        C9576Rc0 c9576Rc012 = m29592t07.f51275a;
        IA0 ia06 = new IA0(m3748d(ListIterator.class), m29592t07, new C7576kx(c9576Rc012, AbstractC13019s81.m34099h0(c9576Rc011, c9576Rc012), false));
        C9576Rc0 c9576Rc013 = FZ1.f4319G;
        C7576kx m29592t08 = C10987fk0.m29592t0(c9576Rc013);
        C9576Rc0 c9576Rc014 = FZ1.f4327O;
        C9576Rc0 c9576Rc015 = m29592t08.f51275a;
        IA0 ia07 = new IA0(m3748d(Map.class), m29592t08, new C7576kx(c9576Rc015, AbstractC13019s81.m34099h0(c9576Rc014, c9576Rc015), false));
        C7576kx m32097d = C10987fk0.m29592t0(c9576Rc013).m32097d(FZ1.f4320H.f13237a.m6762f());
        C9576Rc0 c9576Rc016 = FZ1.f4328P;
        C9576Rc0 c9576Rc017 = m32097d.f51275a;
        List<IA0> m7484S = Uv2.m7484S(ia0, ia02, ia03, ia04, ia05, ia06, ia07, new IA0(m3748d(Map.Entry.class), m32097d, new C7576kx(c9576Rc017, AbstractC13019s81.m34099h0(c9576Rc016, c9576Rc017), false)));
        f6883n = m7484S;
        m3747c(Object.class, FZ1.f4339a);
        m3747c(String.class, FZ1.f4349f);
        m3747c(CharSequence.class, FZ1.f4347e);
        m3746b(Throwable.class, FZ1.f4356k);
        m3747c(Cloneable.class, FZ1.f4343c);
        m3747c(Number.class, FZ1.f4354i);
        m3746b(Comparable.class, FZ1.f4357l);
        m3747c(Enum.class, FZ1.f4355j);
        m3746b(Annotation.class, FZ1.f4364s);
        for (IA0 ia08 : m7484S) {
            C7576kx c7576kx = ia08.f6219a;
            C7576kx c7576kx2 = ia08.f6220b;
            C7576kx c7576kx3 = ia08.f6221c;
            m3745a(c7576kx, c7576kx2);
            f6878i.put(c7576kx3.m32095a().f13237a, c7576kx);
            f6881l.put(c7576kx3, c7576kx2);
            f6882m.put(c7576kx2, c7576kx3);
            C9576Rc0 m32095a = c7576kx2.m32095a();
            C9576Rc0 m32095a2 = c7576kx3.m32095a();
            f6879j.put(c7576kx3.m32095a().f13237a, m32095a);
            f6880k.put(m32095a.f13237a, m32095a2);
        }
        for (EnumC12215nD0 enumC12215nD0 : EnumC12215nD0.values()) {
            C9576Rc0 c9576Rc018 = enumC12215nD0.f53046d;
            if (c9576Rc018 == null) {
                EnumC12215nD0.m32648a(15);
                throw null;
            }
            C7576kx c7576kx4 = new C7576kx(c9576Rc018.m6439b(), c9576Rc018.f13237a.m6762f());
            EnumC9931Xr1 m32651d = enumC12215nD0.m32651d();
            AbstractC10379bz0.m10864p(m32651d, "getPrimitiveType(...)");
            C9576Rc0 m6438a = GZ1.f5082l.m6438a(m32651d.f18034a);
            m3745a(c7576kx4, new C7576kx(m6438a.m6439b(), m6438a.f13237a.m6762f()));
        }
        for (C7576kx c7576kx5 : AbstractC0475HA.f5539a) {
            C9576Rc0 c9576Rc019 = new C9576Rc0("kotlin.jvm.internal." + c7576kx5.m32099f().m32911b() + "CompanionObject");
            m3745a(new C7576kx(c9576Rc019.m6439b(), c9576Rc019.f13237a.m6762f()), c7576kx5.m32097d(AbstractC10954fY1.f45043b));
        }
        for (int i = 0; i < 23; i++) {
            C9576Rc0 c9576Rc020 = new C9576Rc0(AbstractC9327Mm1.m4805l(i, "kotlin.jvm.functions.Function"));
            m3745a(new C7576kx(c9576Rc020.m6439b(), c9576Rc020.f13237a.m6762f()), new C7576kx(GZ1.f5082l, C12352o41.m32908e("Function" + i)));
            f6878i.put(new C9576Rc0(AbstractC13186t92.m34591i(i, f6871b, new StringBuilder())).f13237a, f6876g);
        }
        for (int i2 = 0; i2 < 22; i2++) {
            C10809ef0 c10809ef02 = C10809ef0.f44283c;
            f6878i.put(new C9576Rc0((c10809ef02.f45727a + FilenameUtils.EXTENSION_SEPARATOR + c10809ef02.f45728b) + i2).f13237a, f6876g);
        }
        C9576Rc0 c9576Rc021 = new C9576Rc0("kotlin.concurrent.atomics.AtomicInt");
        C7576kx m3748d = m3748d(AtomicInteger.class);
        HashMap hashMap = f6878i;
        hashMap.put(c9576Rc021.f13237a, m3748d);
        hashMap.put(new C9576Rc0("kotlin.concurrent.atomics.AtomicLong").f13237a, m3748d(AtomicLong.class));
        hashMap.put(new C9576Rc0("kotlin.concurrent.atomics.AtomicBoolean").f13237a, m3748d(AtomicBoolean.class));
        hashMap.put(new C9576Rc0("kotlin.concurrent.atomics.AtomicReference").f13237a, m3748d(AtomicReference.class));
        hashMap.put(new C9576Rc0("kotlin.concurrent.atomics.AtomicIntArray").f13237a, m3748d(AtomicIntegerArray.class));
        hashMap.put(new C9576Rc0("kotlin.concurrent.atomics.AtomicLongArray").f13237a, m3748d(AtomicLongArray.class));
        hashMap.put(new C9576Rc0("kotlin.concurrent.atomics.AtomicArray").f13237a, m3748d(AtomicReferenceArray.class));
        hashMap.put(FZ1.f4341b.m6763g().f13237a, m3748d(Void.class));
    }

    /* renamed from: a */
    public static void m3745a(C7576kx c7576kx, C7576kx c7576kx2) {
        f6877h.put(c7576kx.m32095a().f13237a, c7576kx2);
        f6878i.put(c7576kx2.m32095a().f13237a, c7576kx);
    }

    /* renamed from: b */
    public static void m3746b(Class cls, C9576Rc0 c9576Rc0) {
        C7576kx m3748d = m3748d(cls);
        AbstractC10379bz0.m10865q(c9576Rc0, "topLevelFqName");
        m3745a(m3748d, new C7576kx(c9576Rc0.m6439b(), c9576Rc0.f13237a.m6762f()));
    }

    /* renamed from: c */
    public static void m3747c(Class cls, C9630Sc0 c9630Sc0) {
        m3746b(cls, c9630Sc0.m6763g());
    }

    /* renamed from: d */
    public static C7576kx m3748d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return m3748d(declaringClass).m32097d(C12352o41.m32908e(cls.getSimpleName()));
        }
        String canonicalName = cls.getCanonicalName();
        AbstractC10379bz0.m10864p(canonicalName, "getCanonicalName(...)");
        C9576Rc0 c9576Rc0 = new C9576Rc0(canonicalName);
        return new C7576kx(c9576Rc0.m6439b(), c9576Rc0.f13237a.m6762f());
    }

    /* renamed from: e */
    public static boolean m3749e(C9630Sc0 c9630Sc0, String str) {
        Integer m1736w0;
        String str2 = c9630Sc0.f14001a;
        if (E12.m1735v0(str2, str, false)) {
            String substring = str2.substring(str.length());
            AbstractC10379bz0.m10864p(substring, "substring(...)");
            if (!AbstractC13814x12.m35615a1(substring, '0') && (m1736w0 = E12.m1736w0(substring)) != null && m1736w0.intValue() >= 23) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static C7576kx m3750f(C9630Sc0 c9630Sc0) {
        AbstractC10379bz0.m10865q(c9630Sc0, "kotlinFqName");
        return (m3749e(c9630Sc0, f6870a) || m3749e(c9630Sc0, f6872c)) ? f6874e : (m3749e(c9630Sc0, f6871b) || m3749e(c9630Sc0, f6873d)) ? f6876g : (C7576kx) f6878i.get(c9630Sc0);
    }
}
