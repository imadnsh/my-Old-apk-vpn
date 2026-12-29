package p000;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: rE0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC12872rE0 implements InterfaceC1387Uw {

    /* renamed from: a */
    public static final C10428cG1 f56022a = new C10428cG1("<v#(\\d+)>");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /* renamed from: k */
    public static void m33781k(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        Class cls;
        cls = DefaultConstructorMarker.class;
        boolean m10859k = AbstractC10379bz0.m10859k(AbstractC8207tz.m34806b1(arrayList2), cls);
        ArrayList arrayList3 = arrayList2;
        if (m10859k) {
            arrayList3 = arrayList2.subList(0, arrayList2.size() - 1);
        }
        arrayList.addAll(arrayList3);
        int size = (arrayList3.size() + 31) / 32;
        for (int i = 0; i < size; i++) {
            Class cls2 = Integer.TYPE;
            AbstractC10379bz0.m10864p(cls2, "TYPE");
            arrayList.add(cls2);
        }
        arrayList.add(z ? DefaultConstructorMarker.class : Object.class);
    }

    /* renamed from: u */
    public static Method m33782u(Class cls, String str, Class[] clsArr, Class cls2, boolean z) {
        Method m33782u;
        if (z) {
            clsArr[0] = cls;
        }
        Method m33784y = m33784y(cls, str, clsArr, cls2);
        if (m33784y != null) {
            return m33784y;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (m33782u = m33782u(superclass, str, clsArr, cls2, z)) != null) {
            return m33782u;
        }
        C6732i1 m33297y = AbstractC12586pY0.m33297y(cls.getInterfaces());
        while (m33297y.hasNext()) {
            Class cls3 = (Class) m33297y.next();
            AbstractC10379bz0.m10862n(cls3);
            Method m33782u2 = m33782u(cls3, str, clsArr, cls2, z);
            if (m33782u2 != null) {
                return m33782u2;
            }
            if (z) {
                Class m34170X = AbstractC13032sC2.m34170X(cls3.getName().concat("$DefaultImpls"), AbstractC10426cF1.m11014d(cls3));
                if (m34170X != null) {
                    clsArr[0] = cls3;
                    Method m33784y2 = m33784y(m34170X, str, clsArr, cls2);
                    if (m33784y2 != null) {
                        return m33784y2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    /* renamed from: x */
    public static Constructor m33783x(Class cls, ArrayList arrayList) {
        try {
            Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: y */
    public static Method m33784y(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (AbstractC10379bz0.m10859k(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            AbstractC10379bz0.m10864p(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (AbstractC10379bz0.m10859k(method.getName(), str) && AbstractC10379bz0.m10859k(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: m */
    public final Method m33785m(String str, String str2, boolean z) {
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, "desc");
        if (str.equals("<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(mo6978a());
        }
        C11197gz2 m33788v = m33788v(str2, true);
        m33781k(arrayList, (ArrayList) m33788v.f45979b, false);
        Class mo6982s = mo6982s();
        String concat = str.concat("$default");
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class cls = (Class) m33788v.f45980c;
        AbstractC10379bz0.m10862n(cls);
        return m33782u(mo6982s, concat, clsArr, cls, z);
    }

    /* renamed from: n */
    public final Method m33786n(String str, String str2) {
        Method m33782u;
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, "desc");
        if (str.equals("<init>")) {
            return null;
        }
        C11197gz2 m33788v = m33788v(str2, true);
        Class[] clsArr = (Class[]) ((ArrayList) m33788v.f45979b).toArray(new Class[0]);
        Class cls = (Class) m33788v.f45980c;
        AbstractC10379bz0.m10862n(cls);
        Method m33782u2 = m33782u(mo6982s(), str, clsArr, cls, false);
        if (m33782u2 != null) {
            return m33782u2;
        }
        if (!mo6982s().isInterface() || (m33782u = m33782u(Object.class, str, clsArr, cls, false)) == null) {
            return null;
        }
        return m33782u;
    }

    /* renamed from: o */
    public abstract Collection mo6979o();

    /* renamed from: p */
    public abstract Collection mo6980p(C12352o41 c12352o41);

    /* renamed from: q */
    public abstract InterfaceC14276zt1 mo6981q(int i);

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x001d A[SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Collection m33787r(p000.InterfaceC10139aZ0 r9, p000.EnumC12546pE0 r10) {
        /*
            r8 = this;
            java.lang.String r0 = "scope"
            p000.AbstractC10379bz0.m10865q(r9, r0)
            qE0 r0 = new qE0
            r1 = 11
            r0.<init>(r8, r1)
            r1 = 3
            r2 = 0
            java.util.Collection r9 = p000.AbstractC12937rh0.m33930x(r9, r2, r1)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r9 = r9.iterator()
        L1d:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L60
            java.lang.Object r3 = r9.next()
            lM r3 = (p000.InterfaceC7602lM) r3
            boolean r4 = r3 instanceof p000.InterfaceC7703mt
            if (r4 == 0) goto L59
            r4 = r3
            mt r4 = (p000.InterfaceC7703mt) r4
            JR r5 = r4.getVisibility()
            JR r6 = p000.AbstractC0696KR.f7913h
            boolean r5 = p000.AbstractC10379bz0.m10859k(r5, r6)
            if (r5 != 0) goto L59
            int r4 = r4.mo908b()
            r5 = 2
            r6 = 1
            r7 = 0
            if (r4 == r5) goto L47
            r4 = r6
            goto L48
        L47:
            r4 = r7
        L48:
            pE0 r5 = p000.EnumC12546pE0.f54655a
            if (r10 != r5) goto L4d
            goto L4e
        L4d:
            r6 = r7
        L4e:
            if (r4 != r6) goto L59
            Ti2 r4 = p000.Ti2.f14964a
            java.lang.Object r3 = r3.mo520c0(r0, r4)
            WD0 r3 = (p000.WD0) r3
            goto L5a
        L59:
            r3 = r2
        L5a:
            if (r3 == 0) goto L1d
            r1.add(r3)
            goto L1d
        L60:
            java.util.List r9 = p000.AbstractC8207tz.m34825u1(r1)
            java.util.Collection r9 = (java.util.Collection) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC12872rE0.m33787r(aZ0, pE0):java.util.Collection");
    }

    /* renamed from: s */
    public Class mo6982s() {
        Class mo6978a = mo6978a();
        List list = AbstractC10426cF1.f22345a;
        AbstractC10379bz0.m10865q(mo6978a, "<this>");
        Class cls = (Class) AbstractC10426cF1.f22347c.get(mo6978a);
        return cls == null ? mo6978a() : cls;
    }

    /* renamed from: t */
    public abstract Collection mo6983t(C12352o41 c12352o41);

    /* renamed from: v */
    public final C11197gz2 m33788v(String str, boolean z) {
        int m35596H0;
        ArrayList arrayList = new ArrayList();
        int i = 1;
        while (str.charAt(i) != ')') {
            int i2 = i;
            while (str.charAt(i2) == '[') {
                i2++;
            }
            char charAt = str.charAt(i2);
            if (AbstractC13814x12.m35632z0("VZCBSIFJD", charAt)) {
                m35596H0 = i2 + 1;
            } else {
                if (charAt != 'L') {
                    throw new C12554pI0("Unknown type prefix in the method signature: ".concat(str));
                }
                m35596H0 = AbstractC13814x12.m35596H0(str, ';', i, 4) + 1;
            }
            arrayList.add(m33789w(i, m35596H0, str));
            i = m35596H0;
        }
        return new C11197gz2(19, arrayList, z ? m33789w(i + 1, str.length(), str) : null);
    }

    /* renamed from: w */
    public final Class m33789w(int i, int i2, String str) {
        char charAt = str.charAt(i);
        if (charAt == 'F') {
            return Float.TYPE;
        }
        if (charAt == 'L') {
            ClassLoader m11014d = AbstractC10426cF1.m11014d(mo6978a());
            String substring = str.substring(i + 1, i2 - 1);
            AbstractC10379bz0.m10864p(substring, "substring(...)");
            Class<?> loadClass = m11014d.loadClass(E12.m1731r0(substring, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR));
            AbstractC10379bz0.m10864p(loadClass, "loadClass(...)");
            return loadClass;
        }
        if (charAt == 'S') {
            return Short.TYPE;
        }
        if (charAt == 'V') {
            Class cls = Void.TYPE;
            AbstractC10379bz0.m10864p(cls, "TYPE");
            return cls;
        }
        if (charAt == 'I') {
            return Integer.TYPE;
        }
        if (charAt == 'J') {
            return Long.TYPE;
        }
        if (charAt == 'Z') {
            return Boolean.TYPE;
        }
        if (charAt == '[') {
            Class m33789w = m33789w(i + 1, i2, str);
            C9576Rc0 c9576Rc0 = AbstractC11481il2.f47301a;
            AbstractC10379bz0.m10865q(m33789w, "<this>");
            return Array.newInstance((Class<?>) m33789w, 0).getClass();
        }
        switch (charAt) {
            case BLACK_SCREEN_IS_DETECTED_VALUE:
                return Byte.TYPE;
            case NATIVE_PLAY_ASSET_TYPE_VALUE:
                return Character.TYPE;
            case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                return Double.TYPE;
            default:
                throw new C12554pI0("Unknown type prefix in the method signature: ".concat(str));
        }
    }
}
