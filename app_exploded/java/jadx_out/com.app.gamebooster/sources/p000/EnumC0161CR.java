package p000;

import java.util.ArrayList;
import java.util.Set;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: CR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC0161CR {

    /* renamed from: b */
    public static final Set f1872b;

    /* renamed from: c */
    public static final Set f1873c;

    /* renamed from: d */
    public static final EnumC0161CR f1874d;

    /* renamed from: e */
    public static final EnumC0161CR f1875e;

    /* renamed from: f */
    public static final EnumC0161CR f1876f;

    /* renamed from: g */
    public static final EnumC0161CR f1877g;

    /* renamed from: h */
    public static final EnumC0161CR f1878h;

    /* renamed from: i */
    public static final EnumC0161CR f1879i;

    /* renamed from: j */
    public static final EnumC0161CR f1880j;

    /* renamed from: k */
    public static final EnumC0161CR f1881k;

    /* renamed from: l */
    public static final EnumC0161CR f1882l;

    /* renamed from: m */
    public static final EnumC0161CR f1883m;

    /* renamed from: n */
    public static final EnumC0161CR f1884n;

    /* renamed from: o */
    public static final EnumC0161CR f1885o;

    /* renamed from: p */
    public static final EnumC0161CR f1886p;

    /* renamed from: q */
    public static final EnumC0161CR f1887q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC0161CR[] f1888r;

    /* renamed from: a */
    public final boolean f1889a;

    static {
        EnumC0161CR enumC0161CR = new EnumC0161CR("VISIBILITY", 0, true);
        f1874d = enumC0161CR;
        EnumC0161CR enumC0161CR2 = new EnumC0161CR("MODALITY", 1, true);
        f1875e = enumC0161CR2;
        EnumC0161CR enumC0161CR3 = new EnumC0161CR("OVERRIDE", 2, true);
        f1876f = enumC0161CR3;
        EnumC0161CR enumC0161CR4 = new EnumC0161CR("ANNOTATIONS", 3, false);
        f1877g = enumC0161CR4;
        EnumC0161CR enumC0161CR5 = new EnumC0161CR("INNER", 4, true);
        f1878h = enumC0161CR5;
        EnumC0161CR enumC0161CR6 = new EnumC0161CR("MEMBER_KIND", 5, true);
        f1879i = enumC0161CR6;
        EnumC0161CR enumC0161CR7 = new EnumC0161CR("DATA", 6, true);
        f1880j = enumC0161CR7;
        EnumC0161CR enumC0161CR8 = new EnumC0161CR("INLINE", 7, true);
        f1881k = enumC0161CR8;
        EnumC0161CR enumC0161CR9 = new EnumC0161CR("EXPECT", 8, true);
        f1882l = enumC0161CR9;
        EnumC0161CR enumC0161CR10 = new EnumC0161CR("ACTUAL", 9, true);
        f1883m = enumC0161CR10;
        EnumC0161CR enumC0161CR11 = new EnumC0161CR("CONST", 10, true);
        f1884n = enumC0161CR11;
        EnumC0161CR enumC0161CR12 = new EnumC0161CR("LATEINIT", 11, true);
        f1885o = enumC0161CR12;
        EnumC0161CR enumC0161CR13 = new EnumC0161CR("FUN", 12, true);
        f1886p = enumC0161CR13;
        EnumC0161CR enumC0161CR14 = new EnumC0161CR("VALUE", 13, true);
        f1887q = enumC0161CR14;
        EnumC0161CR[] enumC0161CRArr = {enumC0161CR, enumC0161CR2, enumC0161CR3, enumC0161CR4, enumC0161CR5, enumC0161CR6, enumC0161CR7, enumC0161CR8, enumC0161CR9, enumC0161CR10, enumC0161CR11, enumC0161CR12, enumC0161CR13, enumC0161CR14};
        f1888r = enumC0161CRArr;
        LV1.m4405s(enumC0161CRArr);
        EnumC0161CR[] values = values();
        ArrayList arrayList = new ArrayList();
        for (EnumC0161CR enumC0161CR15 : values) {
            if (enumC0161CR15.f1889a) {
                arrayList.add(enumC0161CR15);
            }
        }
        f1872b = AbstractC8207tz.m34829y1(arrayList);
        f1873c = AbstractC7626li.m32280R0(values());
    }

    public EnumC0161CR(String str, int i, boolean z) {
        this.f1889a = z;
    }

    public static EnumC0161CR valueOf(String str) {
        return (EnumC0161CR) Enum.valueOf(EnumC0161CR.class, str);
    }

    public static EnumC0161CR[] values() {
        return (EnumC0161CR[]) f1888r.clone();
    }
}
