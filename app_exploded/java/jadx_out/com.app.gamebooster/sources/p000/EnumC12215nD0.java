package p000;

import com.adjust.sdk.Constants;
import com.safedk.android.analytics.brandsafety.C5626m;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: nD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public enum EnumC12215nD0 {
    BOOLEAN(EnumC9931Xr1.f18025f, "boolean", "Z", "java.lang.Boolean"),
    CHAR(EnumC9931Xr1.f18026g, "char", "C", "java.lang.Character"),
    BYTE(EnumC9931Xr1.f18027h, "byte", "B", "java.lang.Byte"),
    SHORT(EnumC9931Xr1.f18028i, "short", "S", "java.lang.Short"),
    INT(EnumC9931Xr1.f18029j, C5626m.f40487w, "I", "java.lang.Integer"),
    FLOAT(EnumC9931Xr1.f18030k, "float", "F", "java.lang.Float"),
    LONG(EnumC9931Xr1.f18031l, Constants.LONG, "J", "java.lang.Long"),
    DOUBLE(EnumC9931Xr1.f18032m, "double", "D", "java.lang.Double");


    /* renamed from: m */
    public static final HashMap f53037m = new HashMap();

    /* renamed from: n */
    public static final EnumMap f53038n = new EnumMap(EnumC9931Xr1.class);

    /* renamed from: o */
    public static final HashMap f53039o = new HashMap();

    /* renamed from: p */
    public static final HashSet f53040p = new HashSet();

    /* renamed from: q */
    public static final HashMap f53041q = new HashMap();

    /* renamed from: a */
    public final EnumC9931Xr1 f53043a;

    /* renamed from: b */
    public final String f53044b;

    /* renamed from: c */
    public final String f53045c;

    /* renamed from: d */
    public final C9576Rc0 f53046d;

    static {
        for (EnumC12215nD0 enumC12215nD0 : values()) {
            f53037m.put(enumC12215nD0.f53044b, enumC12215nD0);
            f53038n.put((EnumMap) enumC12215nD0.m32651d(), (EnumC9931Xr1) enumC12215nD0);
            f53039o.put(enumC12215nD0.m32650c(), enumC12215nD0);
            String replace = enumC12215nD0.f53046d.f13237a.f14001a.replace(FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX);
            f53040p.add(replace);
            f53041q.put(replace, AbstractC8432xM.m35722h(new StringBuilder("("), enumC12215nD0.f53045c, ")L", replace, ";"));
        }
    }

    EnumC12215nD0(EnumC9931Xr1 enumC9931Xr1, String str, String str2, String str3) {
        if (enumC9931Xr1 == null) {
            m32648a(8);
            throw null;
        }
        this.f53043a = enumC9931Xr1;
        this.f53044b = str;
        this.f53045c = str2;
        this.f53046d = new C9576Rc0(str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0047  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m32648a(int r8) {
        /*
            r0 = 6
            r1 = 4
            if (r8 == r1) goto Lc
            if (r8 == r0) goto Lc
            switch(r8) {
                case 12: goto Lc;
                case 13: goto Lc;
                case 14: goto Lc;
                case 15: goto Lc;
                default: goto L9;
            }
        L9:
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Le
        Lc:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Le:
            r3 = 2
            if (r8 == r1) goto L18
            if (r8 == r0) goto L18
            switch(r8) {
                case 12: goto L18;
                case 13: goto L18;
                case 14: goto L18;
                case 15: goto L18;
                default: goto L16;
            }
        L16:
            r4 = 3
            goto L19
        L18:
            r4 = r3
        L19:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType"
            r6 = 0
            switch(r8) {
                case 1: goto L47;
                case 2: goto L42;
                case 3: goto L3d;
                case 4: goto L3a;
                case 5: goto L35;
                case 6: goto L3a;
                case 7: goto L30;
                case 8: goto L2b;
                case 9: goto L3d;
                case 10: goto L30;
                case 11: goto L26;
                case 12: goto L3a;
                case 13: goto L3a;
                case 14: goto L3a;
                case 15: goto L3a;
                default: goto L21;
            }
        L21:
            java.lang.String r7 = "internalName"
            r4[r6] = r7
            goto L4b
        L26:
            java.lang.String r7 = "wrapperClassName"
            r4[r6] = r7
            goto L4b
        L2b:
            java.lang.String r7 = "primitiveType"
            r4[r6] = r7
            goto L4b
        L30:
            java.lang.String r7 = "desc"
            r4[r6] = r7
            goto L4b
        L35:
            java.lang.String r7 = "type"
            r4[r6] = r7
            goto L4b
        L3a:
            r4[r6] = r5
            goto L4b
        L3d:
            java.lang.String r7 = "name"
            r4[r6] = r7
            goto L4b
        L42:
            java.lang.String r7 = "methodDescriptor"
            r4[r6] = r7
            goto L4b
        L47:
            java.lang.String r7 = "owner"
            r4[r6] = r7
        L4b:
            java.lang.String r6 = "get"
            r7 = 1
            if (r8 == r1) goto L6c
            if (r8 == r0) goto L6c
            switch(r8) {
                case 12: goto L67;
                case 13: goto L62;
                case 14: goto L5d;
                case 15: goto L58;
                default: goto L55;
            }
        L55:
            r4[r7] = r5
            goto L6e
        L58:
            java.lang.String r5 = "getWrapperFqName"
            r4[r7] = r5
            goto L6e
        L5d:
            java.lang.String r5 = "getDesc"
            r4[r7] = r5
            goto L6e
        L62:
            java.lang.String r5 = "getJavaKeywordName"
            r4[r7] = r5
            goto L6e
        L67:
            java.lang.String r5 = "getPrimitiveType"
            r4[r7] = r5
            goto L6e
        L6c:
            r4[r7] = r6
        L6e:
            switch(r8) {
                case 1: goto L83;
                case 2: goto L83;
                case 3: goto L80;
                case 4: goto L87;
                case 5: goto L80;
                case 6: goto L87;
                case 7: goto L7b;
                case 8: goto L76;
                case 9: goto L76;
                case 10: goto L76;
                case 11: goto L76;
                case 12: goto L87;
                case 13: goto L87;
                case 14: goto L87;
                case 15: goto L87;
                default: goto L71;
            }
        L71:
            java.lang.String r5 = "isWrapperClassInternalName"
            r4[r3] = r5
            goto L87
        L76:
            java.lang.String r5 = "<init>"
            r4[r3] = r5
            goto L87
        L7b:
            java.lang.String r5 = "getByDesc"
            r4[r3] = r5
            goto L87
        L80:
            r4[r3] = r6
            goto L87
        L83:
            java.lang.String r5 = "isBoxingMethodDescriptor"
            r4[r3] = r5
        L87:
            java.lang.String r2 = java.lang.String.format(r2, r4)
            if (r8 == r1) goto L98
            if (r8 == r0) goto L98
            switch(r8) {
                case 12: goto L98;
                case 13: goto L98;
                case 14: goto L98;
                case 15: goto L98;
                default: goto L92;
            }
        L92:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r2)
            goto L9d
        L98:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r2)
        L9d:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.EnumC12215nD0.m32648a(int):void");
    }

    /* renamed from: b */
    public static EnumC12215nD0 m32649b(String str) {
        EnumC12215nD0 enumC12215nD0 = (EnumC12215nD0) f53037m.get(str);
        if (enumC12215nD0 != null) {
            return enumC12215nD0;
        }
        throw new AssertionError("Non-primitive type name passed: ".concat(str));
    }

    /* renamed from: c */
    public final String m32650c() {
        String str = this.f53045c;
        if (str != null) {
            return str;
        }
        m32648a(14);
        throw null;
    }

    /* renamed from: d */
    public final EnumC9931Xr1 m32651d() {
        EnumC9931Xr1 enumC9931Xr1 = this.f53043a;
        if (enumC9931Xr1 != null) {
            return enumC9931Xr1;
        }
        m32648a(12);
        throw null;
    }
}
