package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ۃ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4220 {

    /* renamed from: ﾒ */
    public final String f32189 = StringFog.decrypt("D4vWC1xK008ujdkc\n", "QOm8bj8+lSY=\n");

    /* renamed from: ﾇ */
    public final HashMap f32188 = new HashMap();

    /* renamed from: ﾒ */
    public final InterfaceC4408 m20704(Object obj, C4291 c4291, int i, C4401 c4401) {
        Field[] fieldArr;
        if (i != c4291.f32439.f32455.f32515 && obj != null && !c4291.f32437.contains(obj) && (i <= 0 || !(obj instanceof Activity))) {
            c4291.f32437.add(obj);
            try {
                C3840e1 c3840e1 = c4291.f32439.f32453;
                if (c3840e1 != null) {
                    C4285 c4285 = C4432.m20778().f32840;
                    fieldArr = C4285.m20724(obj.getClass(), true, -1, c3840e1.f30770);
                } else {
                    Class<?> cls = obj.getClass();
                    C4299 c4299 = c4291.f32439;
                    int i2 = C4299.m20728(i, c4299.f32455.f32513) ? c4299.f32455.f32512 : 0;
                    Field[] declaredFields = cls.getDeclaredFields();
                    for (int i3 = 0; cls != null && i3 != i2; i3++) {
                        cls = cls.getSuperclass();
                        if (cls != null) {
                            Field[] declaredFields2 = cls.getDeclaredFields();
                            String str = AbstractC4492.f33021;
                            int length = declaredFields.length;
                            int length2 = declaredFields2.length;
                            Field[] fieldArr2 = new Field[length + length2];
                            System.arraycopy(declaredFields, 0, fieldArr2, 0, length);
                            System.arraycopy(declaredFields2, 0, fieldArr2, length, length2);
                            declaredFields = fieldArr2;
                        }
                    }
                    fieldArr = declaredFields;
                }
                C4280 c4280 = c4291.f32438;
                for (Field field : fieldArr) {
                    field.setAccessible(true);
                    ((List) c4280.f32381.get(c4280.f32380)).add(field);
                    InterfaceC4408 m20702 = m20702(new C4401(field, obj, c4401), c4291, i);
                    if (m20702 != null && !c4291.f32436) {
                        return m20702;
                    }
                    ((List) c4280.f32381.get(c4280.f32380)).remove(field);
                }
            } catch (Throwable th) {
                String str2 = this.f32189;
                AbstractC4050.m20627(str2, str2, StringFog.decrypt("IqzbU84qOnQTqsBS2yoScw27ykj6Yzh9Aw==\n", "Z96pPLwKXRE=\n"), th, null, false);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0091 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:35:0x004f, B:37:0x0053, B:14:0x0087, B:15:0x008b, B:17:0x0091, B:19:0x00a3, B:21:0x00b2, B:22:0x00ae, B:27:0x00bc, B:38:0x005c, B:40:0x0060, B:41:0x0069, B:43:0x0073), top: B:34:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0043 A[SYNTHETIC] */
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4408 m20703(com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4408 r12, com.ironsource.adqualitysdk.sdk.p016i.C4280 r13, int r14) {
        /*
            r11 = this;
            java.util.ArrayList r0 = r13.f32381
            int r0 = r0.size()
            if (r14 >= r0) goto Lc4
            java.util.ArrayList r0 = r13.f32381
            java.lang.Object r0 = r0.get(r14)
            java.util.List r0 = (java.util.List) r0
            com.ironsource.adqualitysdk.sdk.i.ᓭ r12 = (com.ironsource.adqualitysdk.sdk.p016i.C4401) r12
            java.lang.Object r1 = r12.m20763()
            r2 = 1
            java.util.ArrayList r3 = m20701(r1, r2, r2, r2)
            r4 = 0
            if (r3 != 0) goto L3f
            java.lang.String r12 = r11.f32189
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "R/VQiWpvrtIizk+AZX6owmviTsxmaev7Y/0MzHt+qNNr+0WIKQ==\n"
            java.lang.String r0 = "Ao0g7Akby7Y=\n"
            java.lang.String r14 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r14, r0)
            r13.append(r14)
            java.lang.Class r14 = r1.getClass()
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC4050.m20618(r12, r13)
            return r4
        L3f:
            java.util.Iterator r3 = r3.iterator()
        L43:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Lc3
            java.lang.Object r5 = r3.next()
            if (r1 == 0) goto L86
            boolean r6 = r1 instanceof java.util.Collection     // Catch: java.lang.Exception -> L43
            if (r6 == 0) goto L5c
            com.ironsource.adqualitysdk.sdk.i.ᓭ r6 = new com.ironsource.adqualitysdk.sdk.i.ᓭ     // Catch: java.lang.Exception -> L43
            r7 = r1
            java.util.Collection r7 = (java.util.Collection) r7     // Catch: java.lang.Exception -> L43
            r6.<init>(r7, r5, r12)     // Catch: java.lang.Exception -> L43
            goto L87
        L5c:
            boolean r6 = r1 instanceof java.util.Map     // Catch: java.lang.Exception -> L43
            if (r6 == 0) goto L69
            com.ironsource.adqualitysdk.sdk.i.ᓭ r6 = new com.ironsource.adqualitysdk.sdk.i.ᓭ     // Catch: java.lang.Exception -> L43
            r7 = r1
            java.util.Map r7 = (java.util.Map) r7     // Catch: java.lang.Exception -> L43
            r6.<init>(r7, r5, r12)     // Catch: java.lang.Exception -> L43
            goto L87
        L69:
            java.lang.Class r6 = r1.getClass()     // Catch: java.lang.Exception -> L43
            boolean r6 = r6.isArray()     // Catch: java.lang.Exception -> L43
            if (r6 == 0) goto L86
            com.ironsource.adqualitysdk.sdk.i.ᓭ r6 = new com.ironsource.adqualitysdk.sdk.i.ᓭ     // Catch: java.lang.Exception -> L43
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Exception -> L43
            java.lang.Object[] r8 = new java.lang.Object[]{r1}     // Catch: java.lang.Exception -> L43
            java.util.List r8 = java.util.Arrays.asList(r8)     // Catch: java.lang.Exception -> L43
            r7.<init>(r8)     // Catch: java.lang.Exception -> L43
            r6.<init>(r7, r5, r12)     // Catch: java.lang.Exception -> L43
            goto L87
        L86:
            r6 = r4
        L87:
            java.util.Iterator r7 = r0.iterator()     // Catch: java.lang.Exception -> L43
        L8b:
            boolean r8 = r7.hasNext()     // Catch: java.lang.Exception -> L43
            if (r8 == 0) goto Lba
            java.lang.Object r8 = r7.next()     // Catch: java.lang.Exception -> L43
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8     // Catch: java.lang.Exception -> L43
            java.lang.Class<java.lang.ref.WeakReference> r9 = java.lang.ref.WeakReference.class
            java.lang.Class r10 = r8.getType()     // Catch: java.lang.Exception -> L43
            boolean r9 = r9.isAssignableFrom(r10)     // Catch: java.lang.Exception -> L43
            if (r9 == 0) goto Lae
            java.lang.Object r9 = r8.get(r5)     // Catch: java.lang.Exception -> L43
            java.lang.ref.WeakReference r9 = (java.lang.ref.WeakReference) r9     // Catch: java.lang.Exception -> L43
            java.lang.Object r9 = r9.get()     // Catch: java.lang.Exception -> L43
            goto Lb2
        Lae:
            java.lang.Object r9 = r8.get(r5)     // Catch: java.lang.Exception -> L43
        Lb2:
            com.ironsource.adqualitysdk.sdk.i.ᓭ r10 = new com.ironsource.adqualitysdk.sdk.i.ᓭ     // Catch: java.lang.Exception -> L43
            r10.<init>(r8, r5, r6)     // Catch: java.lang.Exception -> L43
            r5 = r9
            r6 = r10
            goto L8b
        Lba:
            if (r6 == 0) goto L43
            int r5 = r14 + 1
            com.ironsource.adqualitysdk.sdk.i.ᓴ r12 = r11.m20703(r6, r13, r5)     // Catch: java.lang.Exception -> L43
            return r12
        Lc3:
            return r4
        Lc4:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C4220.m20703(com.ironsource.adqualitysdk.sdk.i.ᓴ, com.ironsource.adqualitysdk.sdk.i.บ, int):com.ironsource.adqualitysdk.sdk.i.ᓴ");
    }

    /* renamed from: ﾒ */
    public final InterfaceC4408 m20705(Object obj, C4299 c4299) {
        InterfaceC4408 interfaceC4408;
        boolean z;
        Object obj2;
        long currentTimeMillis = System.currentTimeMillis();
        Class<?> cls = obj.getClass();
        C4324 c4324 = c4299.f32455;
        c4324.f32519 = cls;
        C4280 c4280 = (C4280) this.f32188.get(c4324);
        if (c4280 != null) {
            try {
                Object obj3 = obj;
                C4401 c4401 = null;
                for (Field field : (List) c4280.f32381.get(0)) {
                    if (WeakReference.class.isAssignableFrom(field.getType())) {
                        obj2 = ((WeakReference) field.get(obj3)).get();
                    } else {
                        obj2 = field.get(obj3);
                    }
                    C4401 c44012 = new C4401(field, obj3, c4401);
                    obj3 = obj2;
                    c4401 = c44012;
                }
                interfaceC4408 = m20703(c4401, c4280, 1);
            } catch (Exception e) {
                String str = this.f32189;
                AbstractC4050.m20627(str, str, StringFog.decrypt("MIPK91mSFYEBhdH2TJI9hh+U2+xt2xeIEdHe6kTfUpQUhdA=\n", "dfG4mCuycuQ=\n"), e, null, false);
                interfaceC4408 = null;
            }
            if (interfaceC4408 != null) {
                try {
                    z = c4299.f32454.mo20497(interfaceC4408);
                } catch (Exception unused) {
                    z = false;
                }
                if (z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(StringFog.decrypt("8+a8jJYipOv65OmSk3aqufzn6Q==\n", "lYnJ4vICwpk=\n"));
                    sb.append(System.currentTimeMillis() - currentTimeMillis);
                    m20706(interfaceC4408, obj, AbstractC4697.m20998("Ebo=\n", "fMn2MGYNbPo=\n", sb));
                    return interfaceC4408;
                }
            }
            AbstractC4050.m20618(this.f32189, obj + StringFog.decrypt("t1zYuK55o/PkD9s=\n", "jXyo2doRg54=\n"));
            this.f32188.remove(c4324);
        }
        C4291 c4291 = new C4291(c4299);
        InterfaceC4408 m20704 = m20704(obj, c4291, 0, (C4401) null);
        if (m20704 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(StringFog.decrypt("VlxQldQeCcAQ\n", "MDMl+7A+YK4=\n"));
            sb2.append(System.currentTimeMillis() - currentTimeMillis);
            sb2.append(StringFog.decrypt("GfzG9Q==\n", "dI/q1eIqhZk=\n"));
            sb2.append(c4291.f32437.size());
            m20706(m20704, obj, AbstractC4697.m20998("jN26NadX6naM27Z/sVHq\n", "rLLYX8I0ngU=\n", sb2));
            this.f32188.put(c4324, c4291.f32438);
            return m20704;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(StringFog.decrypt("evZfBO+iralwuUJKqQ==\n", "FJkrJInN2Mc=\n"));
        sb3.append(System.currentTimeMillis() - currentTimeMillis);
        sb3.append(StringFog.decrypt("7fb+5g==\n", "gIXSxhzdQFc=\n"));
        sb3.append(c4291.f32437.size());
        m20706((InterfaceC4408) null, obj, AbstractC4697.m20998("2+slbVPySwTb7SknRfRL\n", "+4RHBzaRP3c=\n", sb3));
        return null;
    }

    /* renamed from: ﾒ */
    public final InterfaceC4408 m20702(C4401 c4401, C4291 c4291, int i) {
        C4401 c44012;
        boolean z;
        Object m20763 = c4401.m20763();
        if (c4291.f32437.contains(m20763) || c4291.f32435.contains(m20763)) {
            return null;
        }
        if (C4299.m20728(i, c4291.f32439.f32455.f32514)) {
            try {
                z = c4291.f32439.f32454.mo20497(c4401);
            } catch (Exception unused) {
                z = false;
            }
            if (z) {
                if (c4291.f32436) {
                    c4291.f32434.add(c4401);
                    c4291.f32435.add(m20763);
                }
                return c4401;
            }
        }
        if (m20763 instanceof WeakReference) {
            WeakReference weakReference = (WeakReference) m20763;
            if (weakReference.get() != null && C4299.m20728(i, c4291.f32439.f32455.f32511)) {
                Object obj = weakReference.get();
                if (obj != null ? AbstractC4492.m20865(obj.getClass(), c4291.f32439.f32455.f32516) : false) {
                    return m20704(weakReference.get(), c4291, i + 1, c4401);
                }
            }
        }
        if (m20763 != null ? AbstractC4492.m20865(m20763.getClass(), c4291.f32439.f32455.f32516) : false) {
            return m20704(m20763, c4291, i + 1, c4401);
        }
        if (c4291.f32439.f32455.f32507 && m20763 != null) {
            c4291.f32437.add(m20763);
        }
        C4299 c4299 = c4291.f32439;
        ArrayList m20701 = m20701(m20763, C4299.m20728(i, c4299.f32455.f32510), C4299.m20728(i, c4299.f32455.f32509), C4299.m20728(i, c4299.f32455.f32508));
        C4280 c4280 = c4291.f32438;
        if (m20701 == null) {
            return null;
        }
        InterfaceC4408 interfaceC4408 = null;
        for (Object obj2 : m20701) {
            if (m20763 != null) {
                if (m20763 instanceof Collection) {
                    c44012 = new C4401((Collection) m20763, obj2, c4401);
                } else if (m20763 instanceof Map) {
                    c44012 = new C4401((Map) m20763, obj2, c4401);
                } else if (m20763.getClass().isArray()) {
                    c44012 = new C4401(new ArrayList(Arrays.asList(m20763)), obj2, c4401);
                }
                int i2 = c4280.f32380 + 1;
                c4280.f32380 = i2;
                c4280.f32381.add(i2, new ArrayList());
                interfaceC4408 = m20702(c44012, c4291, i);
                if (interfaceC4408 == null && !c4291.f32436) {
                    return interfaceC4408;
                }
                c4280.f32381.remove(c4280.f32380);
                c4280.f32380--;
            }
            c44012 = null;
            int i22 = c4280.f32380 + 1;
            c4280.f32380 = i22;
            c4280.f32381.add(i22, new ArrayList());
            interfaceC4408 = m20702(c44012, c4291, i);
            if (interfaceC4408 == null) {
            }
            c4280.f32381.remove(c4280.f32380);
            c4280.f32380--;
        }
        return interfaceC4408;
    }

    /* renamed from: ﾒ */
    public static ArrayList m20701(Object obj, boolean z, boolean z2, boolean z3) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Collection) && z) {
            return new ArrayList((Collection) obj);
        }
        if (obj.getClass().isArray() && z3) {
            return new ArrayList(Arrays.asList(obj));
        }
        if (!(obj instanceof Map) || !z2) {
            return null;
        }
        Map map = (Map) obj;
        ArrayList arrayList = new ArrayList(map.values());
        arrayList.addAll(map.keySet());
        return arrayList;
    }

    /* renamed from: ﾒ */
    public static String m20700(Object obj, Class cls, String str) {
        if (cls == null || cls.equals(Object.class)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : cls.getDeclaredFields()) {
            if (field.getType().equals(String.class)) {
                arrayList.add(field);
            }
        }
        for (Field field2 : (Field[]) arrayList.toArray(new Field[0])) {
            field2.setAccessible(true);
            try {
                String str2 = (String) field2.get(obj);
                if (str2 != null && Pattern.compile(str).matcher(str2).matches()) {
                    return str2;
                }
            } catch (Exception unused) {
            }
        }
        return m20700(obj, cls.getSuperclass(), str);
    }

    /* renamed from: ﾒ */
    public final void m20706(InterfaceC4408 interfaceC4408, Object obj, String str) {
        if (interfaceC4408 != null) {
            String str2 = this.f32189;
            StringBuilder sb = new StringBuilder();
            sb.append(obj);
            StringBuilder m20707 = AbstractC4229.m20707("16A=\n", "7YCS180j1m4=\n", sb, str);
            m20707.append(StringFog.decrypt("ZVrHKK+xHC0=\n", "SXqxScPEeQ0=\n"));
            m20707.append(((C4401) interfaceC4408).m20763());
            AbstractC4050.m20619(str2, m20707.toString());
            return;
        }
        AbstractC4050.m20619(this.f32189, obj + StringFog.decrypt("B48=\n", "Pa+i6JpqHsY=\n") + str);
    }
}
