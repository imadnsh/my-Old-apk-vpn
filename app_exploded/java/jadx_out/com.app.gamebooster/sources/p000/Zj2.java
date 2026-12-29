package p000;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Zj2 extends AbstractC10499ck2 {
    @Override // p000.AbstractC10499ck2
    /* renamed from: c */
    public final boolean mo8240c(long j, Object obj) {
        return this.f22754a.getBoolean(obj, j);
    }

    @Override // p000.AbstractC10499ck2
    /* renamed from: d */
    public final double mo8241d(long j, Object obj) {
        return this.f22754a.getDouble(obj, j);
    }

    @Override // p000.AbstractC10499ck2
    /* renamed from: e */
    public final float mo8242e(long j, Object obj) {
        return this.f22754a.getFloat(obj, j);
    }

    @Override // p000.AbstractC10499ck2
    /* renamed from: j */
    public final void mo8243j(Object obj, long j, boolean z) {
        this.f22754a.putBoolean(obj, j, z);
    }

    @Override // p000.AbstractC10499ck2
    /* renamed from: k */
    public final void mo8244k(Object obj, long j, byte b) {
        this.f22754a.putByte(obj, j, b);
    }

    @Override // p000.AbstractC10499ck2
    /* renamed from: l */
    public final void mo8245l(Object obj, long j, double d) {
        this.f22754a.putDouble(obj, j, d);
    }

    @Override // p000.AbstractC10499ck2
    /* renamed from: m */
    public final void mo8246m(Object obj, long j, float f) {
        this.f22754a.putFloat(obj, j, f);
    }

    @Override // p000.AbstractC10499ck2
    /* renamed from: q */
    public final boolean mo9043q() {
        if (!super.mo9043q()) {
            return false;
        }
        try {
            Class<?> cls = this.f22754a.getClass();
            Class cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            AbstractC10989fk2.m29604a(th);
            return false;
        }
    }

    @Override // p000.AbstractC10499ck2
    /* renamed from: r */
    public final boolean mo8247r() {
        Unsafe unsafe = this.f22754a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (AbstractC10989fk2.m29610g() != null) {
                    try {
                        Class<?> cls3 = this.f22754a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        AbstractC10989fk2.m29604a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                AbstractC10989fk2.m29604a(th2);
            }
        }
        return false;
    }
}
