package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.JsonParseException;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class VF1 extends SF1 {

    /* renamed from: e */
    public static final HashMap f16163e;

    /* renamed from: b */
    public final Constructor f16164b;

    /* renamed from: c */
    public final Object[] f16165c;

    /* renamed from: d */
    public final HashMap f16166d;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Byte.TYPE, (byte) 0);
        hashMap.put(Short.TYPE, (short) 0);
        hashMap.put(Integer.TYPE, 0);
        hashMap.put(Long.TYPE, 0L);
        hashMap.put(Float.TYPE, Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        hashMap.put(Double.TYPE, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        hashMap.put(Character.TYPE, (char) 0);
        hashMap.put(Boolean.TYPE, Boolean.FALSE);
        f16163e = hashMap;
    }

    public VF1(Class cls, UF1 uf1) {
        super(uf1);
        this.f16166d = new HashMap();
        AbstractC6490eM abstractC6490eM = NF1.f10043a;
        Constructor mo4325H = abstractC6490eM.mo4325H(cls);
        this.f16164b = mo4325H;
        NF1.m4913f(mo4325H);
        String[] mo4326P = abstractC6490eM.mo4326P(cls);
        for (int i = 0; i < mo4326P.length; i++) {
            this.f16166d.put(mo4326P[i], Integer.valueOf(i));
        }
        Class<?>[] parameterTypes = this.f16164b.getParameterTypes();
        this.f16165c = new Object[parameterTypes.length];
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            this.f16165c[i2] = f16163e.get(parameterTypes[i2]);
        }
    }

    @Override // p000.SF1
    /* renamed from: a */
    public final Object mo6672a() {
        return (Object[]) this.f16165c.clone();
    }

    @Override // p000.SF1
    /* renamed from: b */
    public final Object mo6673b(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.f16164b;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e) {
            AbstractC6490eM abstractC6490eM = NF1.f10043a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw new RuntimeException("Failed to invoke constructor '" + NF1.m4909b(constructor) + "' with args " + Arrays.toString(objArr), e);
        } catch (InstantiationException e3) {
            e = e3;
            throw new RuntimeException("Failed to invoke constructor '" + NF1.m4909b(constructor) + "' with args " + Arrays.toString(objArr), e);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException("Failed to invoke constructor '" + NF1.m4909b(constructor) + "' with args " + Arrays.toString(objArr), e4.getCause());
        }
    }

    @Override // p000.SF1
    /* renamed from: c */
    public final void mo6674c(Object obj, C12541pC0 c12541pC0, RF1 rf1) {
        Object[] objArr = (Object[]) obj;
        String str = rf1.f12972c;
        Integer num = (Integer) this.f16166d.get(str);
        if (num == null) {
            throw new IllegalStateException("Could not find the index in the constructor '" + NF1.m4909b(this.f16164b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
        int intValue = num.intValue();
        Object read = rf1.f12975f.read(c12541pC0);
        if (read != null || !rf1.f12976g) {
            objArr[intValue] = read;
        } else {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("null is not allowed as value for record component '", str, "' of primitive type; at path ");
            m4597n.append(c12541pC0.getPath());
            throw new JsonParseException(m4597n.toString());
        }
    }
}
