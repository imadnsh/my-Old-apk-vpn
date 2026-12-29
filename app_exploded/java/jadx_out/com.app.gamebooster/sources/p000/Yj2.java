package p000;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Yj2 extends AbstractC10173ak2 {
    @Override // p000.AbstractC10173ak2
    /* renamed from: c */
    public final boolean mo7733c(long j, Object obj) {
        return this.f20307a.getBoolean(obj, j);
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: d */
    public final byte mo7734d(long j, Object obj) {
        return this.f20307a.getByte(obj, j);
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: e */
    public final double mo7735e(long j, Object obj) {
        return this.f20307a.getDouble(obj, j);
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: f */
    public final float mo7736f(long j, Object obj) {
        return this.f20307a.getFloat(obj, j);
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: k */
    public final void mo7737k(Object obj, long j, boolean z) {
        this.f20307a.putBoolean(obj, j, z);
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: l */
    public final void mo7738l(Object obj, long j, byte b) {
        this.f20307a.putByte(obj, j, b);
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: m */
    public final void mo7739m(Object obj, long j, double d) {
        this.f20307a.putDouble(obj, j, d);
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: n */
    public final void mo7740n(Object obj, long j, float f) {
        this.f20307a.putFloat(obj, j, f);
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: r */
    public final boolean mo8671r() {
        if (!super.mo8671r()) {
            return false;
        }
        try {
            Class<?> cls = this.f20307a.getClass();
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
            AbstractC10663dk2.m28867a(th);
            return false;
        }
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: s */
    public final boolean mo7741s() {
        Unsafe unsafe = this.f20307a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (AbstractC10663dk2.m28871e() != null) {
                    try {
                        Class<?> cls3 = this.f20307a.getClass();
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
                        AbstractC10663dk2.m28867a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                AbstractC10663dk2.m28867a(th2);
            }
        }
        return false;
    }
}
