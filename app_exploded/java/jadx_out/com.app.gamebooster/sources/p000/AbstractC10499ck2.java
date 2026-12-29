package p000;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: ck2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10499ck2 {

    /* renamed from: a */
    public final Unsafe f22754a;

    public AbstractC10499ck2(Unsafe unsafe) {
        this.f22754a = unsafe;
    }

    /* renamed from: a */
    public final int m11137a(Class cls) {
        return this.f22754a.arrayBaseOffset(cls);
    }

    /* renamed from: b */
    public final int m11138b(Class cls) {
        return this.f22754a.arrayIndexScale(cls);
    }

    /* renamed from: c */
    public abstract boolean mo8240c(long j, Object obj);

    /* renamed from: d */
    public abstract double mo8241d(long j, Object obj);

    /* renamed from: e */
    public abstract float mo8242e(long j, Object obj);

    /* renamed from: f */
    public final int m11139f(long j, Object obj) {
        return this.f22754a.getInt(obj, j);
    }

    /* renamed from: g */
    public final long m11140g(long j, Object obj) {
        return this.f22754a.getLong(obj, j);
    }

    /* renamed from: h */
    public final Object m11141h(long j, Object obj) {
        return this.f22754a.getObject(obj, j);
    }

    /* renamed from: i */
    public final long m11142i(Field field) {
        return this.f22754a.objectFieldOffset(field);
    }

    /* renamed from: j */
    public abstract void mo8243j(Object obj, long j, boolean z);

    /* renamed from: k */
    public abstract void mo8244k(Object obj, long j, byte b);

    /* renamed from: l */
    public abstract void mo8245l(Object obj, long j, double d);

    /* renamed from: m */
    public abstract void mo8246m(Object obj, long j, float f);

    /* renamed from: n */
    public final void m11143n(int i, long j, Object obj) {
        this.f22754a.putInt(obj, j, i);
    }

    /* renamed from: o */
    public final void m11144o(Object obj, long j, long j2) {
        this.f22754a.putLong(obj, j, j2);
    }

    /* renamed from: p */
    public final void m11145p(Object obj, long j, Object obj2) {
        this.f22754a.putObject(obj, j, obj2);
    }

    /* renamed from: q */
    public boolean mo9043q() {
        Unsafe unsafe = this.f22754a;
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
            AbstractC10989fk2.m29604a(th);
            return false;
        }
    }

    /* renamed from: r */
    public abstract boolean mo8247r();
}
