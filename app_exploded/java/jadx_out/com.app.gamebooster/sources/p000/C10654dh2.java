package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: dh2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C10654dh2 extends AbstractC0000A {

    /* renamed from: j */
    public static Class f43528j;

    /* renamed from: k */
    public static Constructor f43529k;

    /* renamed from: l */
    public static Method f43530l;

    /* renamed from: m */
    public static Method f43531m;

    /* renamed from: n */
    public static boolean f43532n;

    /* renamed from: c */
    public final Class f43533c;

    /* renamed from: d */
    public final Constructor f43534d;

    /* renamed from: e */
    public final Method f43535e;

    /* renamed from: f */
    public final Method f43536f;

    /* renamed from: g */
    public final Method f43537g;

    /* renamed from: h */
    public final Method f43538h;

    /* renamed from: i */
    public final Method f43539i;

    public C10654dh2() {
        super(9);
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            method2 = m28861K0(cls2);
            Class cls3 = Integer.TYPE;
            method3 = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method4 = cls2.getMethod("freeze", null);
            method5 = cls2.getMethod("abortCreation", null);
            method = mo28865L0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            AbstractC6925S.m30752i("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f43533c = cls;
        this.f43534d = constructor;
        this.f43535e = method2;
        this.f43536f = method3;
        this.f43537g = method4;
        this.f43538h = method5;
        this.f43539i = method;
    }

    /* renamed from: G0 */
    public static boolean m28859G0(String str, boolean z, int i, Object obj) {
        m28860J0();
        try {
            return ((Boolean) f43530l.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: J0 */
    public static void m28860J0() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f43532n) {
            return;
        }
        f43532n = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            AbstractC6925S.m30752i("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        f43529k = constructor;
        f43528j = cls;
        f43530l = method2;
        f43531m = method;
    }

    /* renamed from: K0 */
    public static Method m28861K0(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    @Override // p000.AbstractC0000A
    /* renamed from: A0 */
    public Typeface mo3A0(Context context, Typeface typeface, int i, boolean z) {
        Typeface typeface2;
        Typeface typeface3;
        try {
            typeface2 = Fs2.m2435a(typeface, i, z);
        } catch (RuntimeException unused) {
            typeface2 = null;
        }
        if (typeface2 != null) {
            return typeface2;
        }
        try {
            typeface3 = Es2.m2020b(typeface, i, z);
        } catch (RuntimeException unused2) {
            typeface3 = null;
        }
        return typeface3 == null ? super.mo3A0(context, typeface, i, z) : typeface3;
    }

    /* renamed from: F0 */
    public final boolean m28862F0(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f43535e.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: H0 */
    public Typeface mo28863H0(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f43533c, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f43539i.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: I0 */
    public final boolean m28864I0(Object obj) {
        try {
            return ((Boolean) this.f43537g.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: L0 */
    public Method mo28865L0(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // p000.AbstractC0000A
    /* renamed from: w0 */
    public final Typeface mo14w0(Context context, C10310bc0 c10310bc0, Resources resources, int i) {
        Object obj;
        Method method = this.f43535e;
        if (method == null) {
            AbstractC6925S.m30769z("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method != null) {
            try {
                obj = this.f43534d.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                obj = null;
            }
            if (obj != null) {
                C10473cc0[] c10473cc0Arr = c10310bc0.f21881a;
                int length = c10473cc0Arr.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        C10473cc0 c10473cc0 = c10473cc0Arr[i2];
                        Context context2 = context;
                        if (m28862F0(context2, obj, c10473cc0.f22639a, c10473cc0.f22643e, c10473cc0.f22640b, c10473cc0.f22641c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c10473cc0.f22642d))) {
                            i2++;
                            context = context2;
                        } else {
                            try {
                                this.f43538h.invoke(obj, null);
                                break;
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                    } else if (m28864I0(obj)) {
                        return mo28863H0(obj);
                    }
                }
            }
            return null;
        }
        m28860J0();
        try {
            Object newInstance = f43529k.newInstance(null);
            for (C10473cc0 c10473cc02 : c10310bc0.f21881a) {
                File m34150D = AbstractC13032sC2.m34150D(context);
                if (m34150D == null) {
                    return null;
                }
                try {
                    if (AbstractC13032sC2.m34191o(m34150D, resources, c10473cc02.f22644f)) {
                        if (m28859G0(m34150D.getPath(), c10473cc02.f22641c, c10473cc02.f22640b, newInstance)) {
                            m34150D.delete();
                        }
                    }
                } catch (RuntimeException unused3) {
                } catch (Throwable th) {
                    m34150D.delete();
                    throw th;
                }
                m34150D.delete();
                return null;
            }
            m28860J0();
            try {
                Object newInstance2 = Array.newInstance((Class<?>) f43528j, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) f43531m.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // p000.AbstractC0000A
    /* renamed from: x0 */
    public final Typeface mo15x0(Context context, C12922rc0[] c12922rc0Arr, int i) {
        Object obj;
        Typeface mo28863H0;
        boolean z;
        if (c12922rc0Arr.length >= 1) {
            Method method = this.f43535e;
            if (method == null) {
                AbstractC6925S.m30769z("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap hashMap = new HashMap();
                    for (C12922rc0 c12922rc0 : c12922rc0Arr) {
                        if (c12922rc0.f56253f == 0) {
                            Uri uri = c12922rc0.f56248a;
                            if (!hashMap.containsKey(uri)) {
                                hashMap.put(uri, AbstractC13032sC2.m34155I(context, uri));
                            }
                        }
                    }
                    Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                    try {
                        obj = this.f43534d.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        obj = null;
                    }
                    if (obj != null) {
                        int length = c12922rc0Arr.length;
                        int i2 = 0;
                        boolean z2 = false;
                        while (true) {
                            Method method2 = this.f43538h;
                            if (i2 < length) {
                                C12922rc0 c12922rc02 = c12922rc0Arr[i2];
                                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(c12922rc02.f56248a);
                                if (byteBuffer != null) {
                                    try {
                                        z = ((Boolean) this.f43536f.invoke(obj, byteBuffer, Integer.valueOf(c12922rc02.f56249b), null, Integer.valueOf(c12922rc02.f56250c), Integer.valueOf(c12922rc02.f56251d ? 1 : 0))).booleanValue();
                                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                                        z = false;
                                    }
                                    if (!z) {
                                        method2.invoke(obj, null);
                                        break;
                                    }
                                    z2 = true;
                                }
                                i2++;
                                z2 = z2;
                            } else if (!z2) {
                                method2.invoke(obj, null);
                            } else if (m28864I0(obj) && (mo28863H0 = mo28863H0(obj)) != null) {
                                return Typeface.create(mo28863H0, i);
                            }
                        }
                    }
                } else {
                    C12922rc0 mo4B0 = mo4B0(c12922rc0Arr, i);
                    ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(mo4B0.f56248a, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, null);
                    if (openFileDescriptor != null) {
                        try {
                            Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(mo4B0.f56250c).setItalic(mo4B0.f56251d).build();
                            openFileDescriptor.close();
                            return build;
                        } finally {
                        }
                    }
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // p000.AbstractC0000A
    /* renamed from: z0 */
    public final Typeface mo17z0(Context context, Resources resources, int i, String str, int i2) {
        Object obj;
        Method method = this.f43535e;
        if (method == null) {
            AbstractC6925S.m30769z("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.mo17z0(context, resources, i, str, i2);
        }
        try {
            obj = this.f43534d.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            if (!m28862F0(context, obj, str, 0, -1, -1, null)) {
                try {
                    this.f43538h.invoke(obj, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (m28864I0(obj)) {
                return mo28863H0(obj);
            }
        }
        return null;
    }
}
