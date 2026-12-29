package p000;

import com.adjust.sdk.Constants;
import com.safedk.android.analytics.brandsafety.C5626m;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: cF1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC10426cF1 {

    /* renamed from: a */
    public static final List f22345a;

    /* renamed from: b */
    public static final Map f22346b;

    /* renamed from: c */
    public static final Map f22347c;

    /* renamed from: d */
    public static final Map f22348d;

    static {
        JF1 jf1 = IF1.f6249a;
        int i = 0;
        List m7484S = Uv2.m7484S(jf1.mo3768b(Boolean.TYPE), jf1.mo3768b(Byte.TYPE), jf1.mo3768b(Character.TYPE), jf1.mo3768b(Double.TYPE), jf1.mo3768b(Float.TYPE), jf1.mo3768b(Integer.TYPE), jf1.mo3768b(Long.TYPE), jf1.mo3768b(Short.TYPE));
        f22345a = m7484S;
        List<XD0> list = m7484S;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        for (XD0 xd0 : list) {
            arrayList.add(new Pair(AbstractC13019s81.m34066I(xd0), AbstractC13019s81.m34067J(xd0)));
        }
        f22346b = AbstractC10949fW0.m29447t0(arrayList);
        List<XD0> list2 = f22345a;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        for (XD0 xd02 : list2) {
            arrayList2.add(new Pair(AbstractC13019s81.m34067J(xd02), AbstractC13019s81.m34066I(xd02)));
        }
        f22347c = AbstractC10949fW0.m29447t0(arrayList2);
        List m7484S2 = Uv2.m7484S(InterfaceC13254te0.class, Function1.class, Function2.class, InterfaceC9040He0.class, InterfaceC9094Ie0.class, InterfaceC9148Je0.class, InterfaceC9202Ke0.class, InterfaceC9256Le0.class, InterfaceC9310Me0.class, InterfaceC9364Ne0.class, InterfaceC13417ue0.class, InterfaceC13580ve0.class, InterfaceC11624jf0.class, InterfaceC13743we0.class, InterfaceC13906xe0.class, InterfaceC14068ye0.class, InterfaceC14230ze0.class, InterfaceC8662Ae0.class, InterfaceC8716Be0.class, InterfaceC8770Ce0.class, InterfaceC8878Ee0.class, InterfaceC8932Fe0.class, InterfaceC11624jf0.class);
        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(m7484S2, 10));
        for (Object obj : m7484S2) {
            int i2 = i + 1;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            arrayList3.add(new Pair((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        f22348d = AbstractC10949fW0.m29447t0(arrayList3);
    }

    /* renamed from: a */
    public static final C7576kx m11011a(Class cls) {
        AbstractC10379bz0.m10865q(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4809p(cls, "Can't compute ClassId for primitive type: "));
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4809p(cls, "Can't compute ClassId for array type: "));
        }
        if (cls.getEnclosingMethod() != null || cls.getEnclosingConstructor() != null || cls.getSimpleName().length() == 0) {
            C9576Rc0 c9576Rc0 = new C9576Rc0(cls.getName());
            return new C7576kx(c9576Rc0.m6439b(), AbstractC10075a61.m9137F0(c9576Rc0.f13237a.m6762f()), true);
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return m11011a(declaringClass).m32097d(C12352o41.m32908e(cls.getSimpleName()));
        }
        C9576Rc0 c9576Rc02 = new C9576Rc0(cls.getName());
        return new C7576kx(c9576Rc02.m6439b(), c9576Rc02.f13237a.m6762f());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: b */
    public static final String m11012b(Class cls) {
        AbstractC10379bz0.m10865q(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                return E12.m1731r0(cls.getName(), FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX);
            }
            return "L" + E12.m1731r0(cls.getName(), FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX) + ';';
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name.equals(C5626m.f40487w)) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals(Constants.LONG)) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException(AbstractC9327Mm1.m4809p(cls, "Unsupported primitive type: "));
    }

    /* renamed from: c */
    public static final List m11013c(Type type) {
        AbstractC10379bz0.m10865q(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return C12994s00.f56619a;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return AbstractC13386uQ1.m34901r0(new U80(AbstractC13386uQ1.m34896m0(type, C10.f1508B), C10.f1509C, C13875xQ1.f60369b));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        AbstractC10379bz0.m10864p(actualTypeArguments, "getActualTypeArguments(...)");
        return AbstractC7626li.m32278P0(actualTypeArguments);
    }

    /* renamed from: d */
    public static final ClassLoader m11014d(Class cls) {
        AbstractC10379bz0.m10865q(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        AbstractC10379bz0.m10864p(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }
}
