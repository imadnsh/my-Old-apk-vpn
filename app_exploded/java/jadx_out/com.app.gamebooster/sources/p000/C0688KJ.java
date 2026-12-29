package p000;

import java.util.HashMap;
import java.util.Map;

/* renamed from: KJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0688KJ {

    /* renamed from: b */
    public static final C6524es f7846b = new C6524es(1);

    /* renamed from: a */
    public final HashMap f7847a;

    public C0688KJ(int i) {
        switch (i) {
            case 1:
                this.f7847a = new HashMap();
                break;
            default:
                this.f7847a = new HashMap();
                break;
        }
    }

    /* renamed from: a */
    public C8093sJ m4099a() {
        C8093sJ c8093sJ = new C8093sJ(this.f7847a);
        C8093sJ.m34212e(c8093sJ);
        return c8093sJ;
    }

    /* renamed from: b */
    public void m4100b(Object obj, String str) {
        HashMap hashMap = this.f7847a;
        if (obj == null) {
            hashMap.put(str, null);
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
            hashMap.put(str, obj);
            return;
        }
        int i = 0;
        if (cls == boolean[].class) {
            boolean[] zArr = (boolean[]) obj;
            String str2 = C8093sJ.f56877b;
            Boolean[] boolArr = new Boolean[zArr.length];
            while (i < zArr.length) {
                boolArr[i] = Boolean.valueOf(zArr[i]);
                i++;
            }
            hashMap.put(str, boolArr);
            return;
        }
        if (cls == byte[].class) {
            byte[] bArr = (byte[]) obj;
            String str3 = C8093sJ.f56877b;
            Byte[] bArr2 = new Byte[bArr.length];
            while (i < bArr.length) {
                bArr2[i] = Byte.valueOf(bArr[i]);
                i++;
            }
            hashMap.put(str, bArr2);
            return;
        }
        if (cls == int[].class) {
            int[] iArr = (int[]) obj;
            String str4 = C8093sJ.f56877b;
            Integer[] numArr = new Integer[iArr.length];
            while (i < iArr.length) {
                numArr[i] = Integer.valueOf(iArr[i]);
                i++;
            }
            hashMap.put(str, numArr);
            return;
        }
        if (cls == long[].class) {
            long[] jArr = (long[]) obj;
            String str5 = C8093sJ.f56877b;
            Long[] lArr = new Long[jArr.length];
            while (i < jArr.length) {
                lArr[i] = Long.valueOf(jArr[i]);
                i++;
            }
            hashMap.put(str, lArr);
            return;
        }
        if (cls == float[].class) {
            float[] fArr = (float[]) obj;
            String str6 = C8093sJ.f56877b;
            Float[] fArr2 = new Float[fArr.length];
            while (i < fArr.length) {
                fArr2[i] = Float.valueOf(fArr[i]);
                i++;
            }
            hashMap.put(str, fArr2);
            return;
        }
        if (cls != double[].class) {
            throw new IllegalArgumentException("Key " + str + " has invalid type " + cls);
        }
        double[] dArr = (double[]) obj;
        String str7 = C8093sJ.f56877b;
        Double[] dArr2 = new Double[dArr.length];
        while (i < dArr.length) {
            dArr2[i] = Double.valueOf(dArr[i]);
            i++;
        }
        hashMap.put(str, dArr2);
    }

    /* renamed from: c */
    public void m4101c(HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            m4100b(entry.getValue(), (String) entry.getKey());
        }
    }
}
