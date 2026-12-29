package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class T81 implements InterfaceC10945fU0 {

    /* renamed from: a */
    public static final T81 f14491a;

    /* renamed from: b */
    public static final T81 f14492b;

    /* renamed from: c */
    public static final T81 f14493c;

    /* renamed from: d */
    public static final T81 f14494d;

    /* renamed from: e */
    public static final T81 f14495e;

    /* renamed from: f */
    public static final T81 f14496f;

    /* renamed from: g */
    public static final T81 f14497g;

    /* renamed from: h */
    public static final T81 f14498h;

    /* renamed from: i */
    public static final /* synthetic */ T81[] f14499i;

    static {
        T81 t81 = new T81("FROM_IDE", 0);
        T81 t812 = new T81("FROM_BACKEND", 1);
        T81 t813 = new T81("FROM_TEST", 2);
        T81 t814 = new T81("FROM_BUILTINS", 3);
        f14491a = t814;
        T81 t815 = new T81("WHEN_CHECK_DECLARATION_CONFLICTS", 4);
        T81 t816 = new T81("WHEN_CHECK_OVERRIDES", 5);
        T81 t817 = new T81("FOR_SCRIPT", 6);
        T81 t818 = new T81("FROM_REFLECTION", 7);
        f14492b = t818;
        T81 t819 = new T81("WHEN_RESOLVE_DECLARATION", 8);
        T81 t8110 = new T81("WHEN_GET_DECLARATION_SCOPE", 9);
        T81 t8111 = new T81("WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS", 10);
        T81 t8112 = new T81("FOR_ALREADY_TRACKED", 11);
        f14493c = t8112;
        T81 t8113 = new T81("WHEN_GET_ALL_DESCRIPTORS", 12);
        f14494d = t8113;
        T81 t8114 = new T81("WHEN_TYPING", 13);
        T81 t8115 = new T81("WHEN_GET_SUPER_MEMBERS", 14);
        f14495e = t8115;
        T81 t8116 = new T81("FOR_NON_TRACKED_SCOPE", 15);
        f14496f = t8116;
        T81 t8117 = new T81("FROM_SYNTHETIC_SCOPE", 16);
        T81 t8118 = new T81("FROM_DESERIALIZATION", 17);
        f14497g = t8118;
        T81 t8119 = new T81("FROM_JAVA_LOADER", 18);
        f14498h = t8119;
        T81[] t81Arr = {t81, t812, t813, t814, t815, t816, t817, t818, t819, t8110, t8111, t8112, t8113, t8114, t8115, t8116, t8117, t8118, t8119, new T81("WHEN_GET_LOCAL_VARIABLE", 19), new T81("WHEN_FIND_BY_FQNAME", 20), new T81("WHEN_GET_COMPANION_OBJECT", 21), new T81("FOR_DEFAULT_IMPORTS", 22)};
        f14499i = t81Arr;
        LV1.m4405s(t81Arr);
    }

    public static T81 valueOf(String str) {
        return (T81) Enum.valueOf(T81.class, str);
    }

    public static T81[] values() {
        return (T81[]) f14499i.clone();
    }
}
