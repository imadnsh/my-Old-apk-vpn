package com.ironsource.adqualitysdk.sdk.p016i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ย */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4285 {

    /* renamed from: ｋ */
    public ArrayList f32386;

    /* renamed from: ﾇ */
    public C4302 f32387;

    /* renamed from: ﾒ */
    public C4292 f32388;

    /* renamed from: ﾒ */
    public final Field m20726(Class cls, Class cls2) {
        Field m20725;
        synchronized (AbstractC3929.class) {
            try {
                if (this.f32387 == null) {
                    this.f32387 = new C4302();
                }
                C4302 c4302 = this.f32387;
                c4302.f32460 = cls2;
                m20725 = m20725(cls, c4302);
            } catch (Throwable th) {
                throw th;
            }
        }
        return m20725;
    }

    /* renamed from: ﾒ */
    public final Field m20725(Class cls, C4302 c4302) {
        synchronized (AbstractC3929.class) {
            try {
                if (this.f32386 == null) {
                    this.f32386 = new ArrayList();
                }
                this.f32386.clear();
                m20727(cls, c4302, this.f32386);
                if (this.f32386.isEmpty()) {
                    return null;
                }
                return (Field) this.f32386.get(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ﾒ */
    public final void m20727(Class cls, C4302 c4302, ArrayList arrayList) {
        synchronized (C4285.class) {
            try {
                if (this.f32388 == null) {
                    this.f32388 = new C4292();
                }
                C4292 c4292 = this.f32388;
                c4292.f32441 = c4302;
                c4292.f32440 = c4302.f32459;
                m20723(cls, c4292, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ﾒ */
    public static Field[] m20724(Class cls, boolean z, int i, List list) {
        while (cls != null && !AbstractC4492.m20865(cls, list)) {
            cls = cls.getSuperclass();
        }
        Field[] fieldArr = new Field[0];
        if (cls == null) {
            return fieldArr;
        }
        Field[] fieldArr2 = new Field[0];
        Field[] fieldArr3 = new Field[0];
        try {
            fieldArr2 = cls.getDeclaredFields();
        } catch (Error unused) {
        }
        try {
            fieldArr3 = cls.getFields();
        } catch (Error unused2) {
        }
        String str = AbstractC4492.f33021;
        int length = fieldArr2.length;
        int length2 = fieldArr3.length;
        Field[] fieldArr4 = new Field[length + length2];
        System.arraycopy(fieldArr2, 0, fieldArr4, 0, length);
        System.arraycopy(fieldArr3, 0, fieldArr4, length, length2);
        if (!z) {
            return fieldArr4;
        }
        Class superclass = cls.getSuperclass();
        for (int i2 = 0; superclass != null && i2 != i; i2++) {
            try {
                Field[] declaredFields = superclass.getDeclaredFields();
                int length3 = fieldArr4.length;
                int length4 = declaredFields.length;
                Field[] fieldArr5 = new Field[length3 + length4];
                System.arraycopy(fieldArr4, 0, fieldArr5, 0, length3);
                System.arraycopy(declaredFields, 0, fieldArr5, length3, length4);
                fieldArr4 = fieldArr5;
            } catch (Error unused3) {
            }
            try {
                Field[] fields = superclass.getFields();
                int length5 = fieldArr4.length;
                int length6 = fields.length;
                Field[] fieldArr6 = new Field[length5 + length6];
                System.arraycopy(fieldArr4, 0, fieldArr6, 0, length5);
                System.arraycopy(fields, 0, fieldArr6, length5, length6);
                fieldArr4 = fieldArr6;
            } catch (Error unused4) {
            }
            superclass = superclass.getSuperclass();
        }
        return fieldArr4;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b A[SYNTHETIC] */
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m20723(java.lang.Class r8, com.ironsource.adqualitysdk.sdk.p016i.C4292 r9, java.util.ArrayList r10) {
        /*
            com.ironsource.adqualitysdk.sdk.i.າ r0 = r9.f32441
            if (r0 == 0) goto L10
            boolean r1 = r0.f34465
            if (r1 == 0) goto L10
            int r0 = r0.f34464
            r2 = 0
            java.lang.reflect.Field[] r8 = m20724(r8, r1, r0, r2)
            goto L19
        L10:
            java.lang.reflect.Field[] r8 = r8.getDeclaredFields()     // Catch: java.lang.Error -> L15
            goto L19
        L15:
            java.lang.reflect.Field[] r8 = r8.getFields()
        L19:
            int r0 = r8.length
            r1 = 0
            r2 = r1
        L1c:
            if (r2 >= r0) goto L7e
            r3 = r8[r2]
            com.ironsource.adqualitysdk.sdk.i.າ r4 = r9.f32441
            r5 = 1
            if (r4 == 0) goto L72
            int r4 = r3.getModifiers()
            com.ironsource.adqualitysdk.sdk.i.າ r6 = r9.f32441
            int r6 = r6.f34463
            r4 = r4 & r6
            if (r4 != r6) goto L72
            int r4 = r3.getModifiers()
            com.ironsource.adqualitysdk.sdk.i.າ r6 = r9.f32441
            int r7 = r6.f34462
            r4 = r4 & r7
            if (r4 == 0) goto L3c
            goto L72
        L3c:
            java.util.ArrayList r4 = r6.f32457
            java.lang.Class r6 = r3.getType()
            boolean r4 = r4.contains(r6)
            if (r4 == 0) goto L49
            goto L72
        L49:
            com.ironsource.adqualitysdk.sdk.i.າ r4 = r9.f32441
            boolean r6 = r4.f32458
            if (r6 == 0) goto L5c
            java.lang.Class r4 = r3.getType()
            com.ironsource.adqualitysdk.sdk.i.າ r6 = r9.f32441
            java.lang.Class r6 = r6.f32460
            boolean r4 = r4.equals(r6)
            goto L66
        L5c:
            java.lang.Class r4 = r4.f32460
            java.lang.Class r6 = r3.getType()
            boolean r4 = r4.isAssignableFrom(r6)
        L66:
            if (r4 == 0) goto L72
            int r4 = r9.f32440
            if (r4 != 0) goto L6e
            r4 = r5
            goto L73
        L6e:
            int r4 = r4 + (-1)
            r9.f32440 = r4
        L72:
            r4 = r1
        L73:
            if (r4 == 0) goto L7b
            r3.setAccessible(r5)
            r10.add(r3)
        L7b:
            int r2 = r2 + 1
            goto L1c
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C4285.m20723(java.lang.Class, com.ironsource.adqualitysdk.sdk.i.ะ, java.util.ArrayList):void");
    }
}
