package p000;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: bk2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC10336bk2 {

    /* renamed from: a */
    public final Unsafe f22018a;

    public AbstractC10336bk2(Unsafe unsafe) {
        this.f22018a = unsafe;
    }

    /* renamed from: a */
    public final int m10718a(Class cls) {
        return this.f22018a.arrayBaseOffset(cls);
    }

    /* renamed from: b */
    public final int m10719b(Class cls) {
        return this.f22018a.arrayIndexScale(cls);
    }

    /* renamed from: c */
    public abstract void mo8003c(long j, long j2, byte[] bArr);

    /* renamed from: d */
    public abstract boolean mo8004d(long j, Object obj);

    /* renamed from: e */
    public abstract byte mo8005e(long j);

    /* renamed from: f */
    public abstract double mo8006f(long j, Object obj);

    /* renamed from: g */
    public abstract float mo8007g(long j, Object obj);

    /* renamed from: h */
    public final int m10720h(long j, Object obj) {
        return this.f22018a.getInt(obj, j);
    }

    /* renamed from: i */
    public final long m10721i(long j, Object obj) {
        return this.f22018a.getLong(obj, j);
    }

    /* renamed from: j */
    public final Object m10722j(long j, Object obj) {
        return this.f22018a.getObject(obj, j);
    }

    /* renamed from: k */
    public final long m10723k(Field field) {
        return this.f22018a.objectFieldOffset(field);
    }

    /* renamed from: l */
    public abstract void mo8008l(Object obj, long j, boolean z);

    /* renamed from: m */
    public abstract void mo8009m(Object obj, long j, byte b);

    /* renamed from: n */
    public abstract void mo8010n(Object obj, long j, double d);

    /* renamed from: o */
    public abstract void mo8011o(Object obj, long j, float f);

    /* renamed from: p */
    public final void m10724p(int i, long j, Object obj) {
        this.f22018a.putInt(obj, j, i);
    }

    /* renamed from: q */
    public final void m10725q(Object obj, long j, long j2) {
        this.f22018a.putLong(obj, j, j2);
    }

    /* renamed from: r */
    public final void m10726r(Object obj, long j, Object obj2) {
        this.f22018a.putObject(obj, j, obj2);
    }

    /* renamed from: s */
    public abstract boolean mo8012s();
}
