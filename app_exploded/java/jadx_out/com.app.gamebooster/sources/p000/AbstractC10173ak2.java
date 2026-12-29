package p000;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: ak2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10173ak2 {

    /* renamed from: a */
    public final Unsafe f20307a;

    public AbstractC10173ak2(Unsafe unsafe) {
        this.f20307a = unsafe;
    }

    /* renamed from: a */
    public final int m9356a(Class cls) {
        return this.f20307a.arrayBaseOffset(cls);
    }

    /* renamed from: b */
    public final int m9357b(Class cls) {
        return this.f20307a.arrayIndexScale(cls);
    }

    /* renamed from: c */
    public abstract boolean mo7733c(long j, Object obj);

    /* renamed from: d */
    public abstract byte mo7734d(long j, Object obj);

    /* renamed from: e */
    public abstract double mo7735e(long j, Object obj);

    /* renamed from: f */
    public abstract float mo7736f(long j, Object obj);

    /* renamed from: g */
    public final int m9358g(long j, Object obj) {
        return this.f20307a.getInt(obj, j);
    }

    /* renamed from: h */
    public final long m9359h(long j, Object obj) {
        return this.f20307a.getLong(obj, j);
    }

    /* renamed from: i */
    public final Object m9360i(long j, Object obj) {
        return this.f20307a.getObject(obj, j);
    }

    /* renamed from: j */
    public final long m9361j(Field field) {
        return this.f20307a.objectFieldOffset(field);
    }

    /* renamed from: k */
    public abstract void mo7737k(Object obj, long j, boolean z);

    /* renamed from: l */
    public abstract void mo7738l(Object obj, long j, byte b);

    /* renamed from: m */
    public abstract void mo7739m(Object obj, long j, double d);

    /* renamed from: n */
    public abstract void mo7740n(Object obj, long j, float f);

    /* renamed from: o */
    public final void m9362o(int i, long j, Object obj) {
        this.f20307a.putInt(obj, j, i);
    }

    /* renamed from: p */
    public final void m9363p(Object obj, long j, long j2) {
        this.f20307a.putLong(obj, j, j2);
    }

    /* renamed from: q */
    public final void m9364q(Object obj, long j, Object obj2) {
        this.f20307a.putObject(obj, j, obj2);
    }

    /* renamed from: r */
    public boolean mo8671r() {
        Unsafe unsafe = this.f20307a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            AbstractC10663dk2.m28867a(th);
            return false;
        }
    }

    /* renamed from: s */
    public abstract boolean mo7741s();
}
