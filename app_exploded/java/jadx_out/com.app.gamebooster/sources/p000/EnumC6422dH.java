package p000;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.jni.JavaScriptFunction;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import expo.modules.kotlin.types.ValueOrUndefined;
import java.util.List;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: dH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC6422dH {

    /* renamed from: c */
    public static final EnumC6422dH f43273c;

    /* renamed from: d */
    public static final EnumC6422dH f43274d;

    /* renamed from: e */
    public static final EnumC6422dH f43275e;

    /* renamed from: f */
    public static final EnumC6422dH f43276f;

    /* renamed from: g */
    public static final EnumC6422dH f43277g;

    /* renamed from: h */
    public static final EnumC6422dH f43278h;

    /* renamed from: i */
    public static final EnumC6422dH f43279i;

    /* renamed from: j */
    public static final EnumC6422dH f43280j;

    /* renamed from: k */
    public static final EnumC6422dH f43281k;

    /* renamed from: l */
    public static final EnumC6422dH f43282l;

    /* renamed from: m */
    public static final EnumC6422dH f43283m;

    /* renamed from: n */
    public static final EnumC6422dH f43284n;

    /* renamed from: o */
    public static final EnumC6422dH f43285o;

    /* renamed from: p */
    public static final EnumC6422dH f43286p;

    /* renamed from: q */
    public static final EnumC6422dH f43287q;

    /* renamed from: r */
    public static final EnumC6422dH f43288r;

    /* renamed from: s */
    public static final EnumC6422dH f43289s;

    /* renamed from: t */
    public static final EnumC6422dH f43290t;

    /* renamed from: u */
    public static final EnumC6422dH f43291u;

    /* renamed from: v */
    public static final EnumC6422dH f43292v;

    /* renamed from: w */
    public static final EnumC6422dH f43293w;

    /* renamed from: x */
    public static final EnumC6422dH f43294x;

    /* renamed from: y */
    public static final /* synthetic */ EnumC6422dH[] f43295y;

    /* renamed from: a */
    public final XD0 f43296a;

    /* renamed from: b */
    public final int f43297b;

    static {
        JF1 jf1 = IF1.f6249a;
        EnumC6422dH enumC6422dH = new EnumC6422dH("NONE", 0, jf1.mo3768b(Void.class), 0);
        EnumC6422dH enumC6422dH2 = new EnumC6422dH("DOUBLE", 1, jf1.mo3768b(Double.TYPE));
        f43273c = enumC6422dH2;
        Class cls = Integer.TYPE;
        EnumC6422dH enumC6422dH3 = new EnumC6422dH("INT", 2, jf1.mo3768b(cls));
        f43274d = enumC6422dH3;
        EnumC6422dH enumC6422dH4 = new EnumC6422dH("LONG", 3, jf1.mo3768b(Long.TYPE));
        f43275e = enumC6422dH4;
        EnumC6422dH enumC6422dH5 = new EnumC6422dH("FLOAT", 4, jf1.mo3768b(Float.TYPE));
        f43276f = enumC6422dH5;
        EnumC6422dH enumC6422dH6 = new EnumC6422dH("BOOLEAN", 5, jf1.mo3768b(Boolean.TYPE));
        f43277g = enumC6422dH6;
        EnumC6422dH enumC6422dH7 = new EnumC6422dH("STRING", 6, jf1.mo3768b(String.class));
        f43278h = enumC6422dH7;
        EnumC6422dH enumC6422dH8 = new EnumC6422dH("JS_OBJECT", 7, jf1.mo3768b(JavaScriptObject.class));
        f43279i = enumC6422dH8;
        EnumC6422dH enumC6422dH9 = new EnumC6422dH("JS_VALUE", 8, jf1.mo3768b(JavaScriptValue.class));
        f43280j = enumC6422dH9;
        EnumC6422dH enumC6422dH10 = new EnumC6422dH("READABLE_ARRAY", 9, jf1.mo3768b(ReadableArray.class));
        f43281k = enumC6422dH10;
        EnumC6422dH enumC6422dH11 = new EnumC6422dH("READABLE_MAP", 10, jf1.mo3768b(ReadableMap.class));
        f43282l = enumC6422dH11;
        EnumC6422dH enumC6422dH12 = new EnumC6422dH("UINT8_TYPED_ARRAY", 11, jf1.mo3768b(byte[].class));
        f43283m = enumC6422dH12;
        EnumC6422dH enumC6422dH13 = new EnumC6422dH("TYPED_ARRAY", 12, jf1.mo3768b(Yg2.class));
        f43284n = enumC6422dH13;
        EnumC6422dH enumC6422dH14 = new EnumC6422dH("PRIMITIVE_ARRAY", 13, jf1.mo3768b(Object[].class));
        f43285o = enumC6422dH14;
        EnumC6422dH enumC6422dH15 = new EnumC6422dH("ARRAY", 14, jf1.mo3768b(Object[].class));
        f43286p = enumC6422dH15;
        EnumC6422dH enumC6422dH16 = new EnumC6422dH("LIST", 15, jf1.mo3768b(List.class));
        f43287q = enumC6422dH16;
        EnumC6422dH enumC6422dH17 = new EnumC6422dH("MAP", 16, jf1.mo3768b(Map.class));
        f43288r = enumC6422dH17;
        EnumC6422dH enumC6422dH18 = new EnumC6422dH("VIEW_TAG", 17, jf1.mo3768b(cls));
        f43289s = enumC6422dH18;
        EnumC6422dH enumC6422dH19 = new EnumC6422dH("SHARED_OBJECT_ID", 18, jf1.mo3768b(cls));
        f43290t = enumC6422dH19;
        EnumC6422dH enumC6422dH20 = new EnumC6422dH("JS_FUNCTION", 19, jf1.mo3768b(JavaScriptFunction.class));
        f43291u = enumC6422dH20;
        EnumC6422dH enumC6422dH21 = new EnumC6422dH("ANY", 20, jf1.mo3768b(Object.class));
        f43292v = enumC6422dH21;
        EnumC6422dH enumC6422dH22 = new EnumC6422dH("NULLABLE", 21, jf1.mo3768b(Object.class));
        f43293w = enumC6422dH22;
        EnumC6422dH enumC6422dH23 = new EnumC6422dH("VALUE_OR_UNDEFINED", 22, jf1.mo3768b(ValueOrUndefined.class));
        f43294x = enumC6422dH23;
        EnumC6422dH[] enumC6422dHArr = {enumC6422dH, enumC6422dH2, enumC6422dH3, enumC6422dH4, enumC6422dH5, enumC6422dH6, enumC6422dH7, enumC6422dH8, enumC6422dH9, enumC6422dH10, enumC6422dH11, enumC6422dH12, enumC6422dH13, enumC6422dH14, enumC6422dH15, enumC6422dH16, enumC6422dH17, enumC6422dH18, enumC6422dH19, enumC6422dH20, enumC6422dH21, enumC6422dH22, enumC6422dH23};
        f43295y = enumC6422dHArr;
        LV1.m4405s(enumC6422dHArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EnumC6422dH(java.lang.String r4, int r5, p000.XD0 r6) {
        /*
            r3 = this;
            int r0 = p000.AbstractC6490eM.f44034j
            r1 = 1
            int r2 = r1 << r0
            int r0 = r0 + r1
            p000.AbstractC6490eM.f44034j = r0
            r3.<init>(r4, r5, r6, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.EnumC6422dH.<init>(java.lang.String, int, XD0):void");
    }

    public static EnumC6422dH valueOf(String str) {
        return (EnumC6422dH) Enum.valueOf(EnumC6422dH.class, str);
    }

    public static EnumC6422dH[] values() {
        return (EnumC6422dH[]) f43295y.clone();
    }

    public EnumC6422dH(String str, int i, XD0 xd0, int i2) {
        this.f43296a = xd0;
        this.f43297b = i2;
    }
}
