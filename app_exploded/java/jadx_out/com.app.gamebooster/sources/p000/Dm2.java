package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Dm2 {

    /* renamed from: a */
    public final C1969bi f2901a;

    /* renamed from: b */
    public final C1969bi f2902b;

    /* renamed from: c */
    public final C1969bi f2903c;

    public Dm2(C1969bi c1969bi, C1969bi c1969bi2, C1969bi c1969bi3) {
        this.f2901a = c1969bi;
        this.f2902b = c1969bi2;
        this.f2903c = c1969bi3;
    }

    /* renamed from: a */
    public abstract Em2 mo1596a();

    /* renamed from: b */
    public final Class m1597b(Class cls) {
        String name = cls.getName();
        C1969bi c1969bi = this.f2903c;
        Class cls2 = (Class) c1969bi.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(AbstractC13186t92.m34592j(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        c1969bi.put(cls.getName(), cls3);
        return cls3;
    }

    /* renamed from: c */
    public final Method m1598c(String str) {
        C1969bi c1969bi = this.f2901a;
        Method method = (Method) c1969bi.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, Dm2.class.getClassLoader()).getDeclaredMethod("read", Dm2.class);
        c1969bi.put(str, declaredMethod);
        return declaredMethod;
    }

    /* renamed from: d */
    public final Method m1599d(Class cls) {
        String name = cls.getName();
        C1969bi c1969bi = this.f2902b;
        Method method = (Method) c1969bi.get(name);
        if (method != null) {
            return method;
        }
        Class m1597b = m1597b(cls);
        System.currentTimeMillis();
        Method declaredMethod = m1597b.getDeclaredMethod("write", cls, Dm2.class);
        c1969bi.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: e */
    public abstract boolean mo1600e(int i);

    /* renamed from: f */
    public final int m1601f(int i, int i2) {
        return !mo1600e(i2) ? i : ((Em2) this).f3690e.readInt();
    }

    /* renamed from: g */
    public final Parcelable m1602g(Parcelable parcelable, int i) {
        if (!mo1600e(i)) {
            return parcelable;
        }
        return ((Em2) this).f3690e.readParcelable(Em2.class.getClassLoader());
    }

    /* renamed from: h */
    public final Fm2 m1603h() {
        String readString = ((Em2) this).f3690e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (Fm2) m1598c(readString).invoke(null, mo1596a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    /* renamed from: i */
    public abstract void mo1604i(int i);

    /* renamed from: j */
    public final void m1605j(int i, int i2) {
        mo1604i(i2);
        ((Em2) this).f3690e.writeInt(i);
    }

    /* renamed from: k */
    public final void m1606k(Parcelable parcelable, int i) {
        mo1604i(i);
        ((Em2) this).f3690e.writeParcelable(parcelable, 0);
    }

    /* renamed from: l */
    public final void m1607l(Fm2 fm2) {
        if (fm2 == null) {
            ((Em2) this).f3690e.writeString(null);
            return;
        }
        try {
            ((Em2) this).f3690e.writeString(m1597b(fm2.getClass()).getName());
            Em2 mo1596a = mo1596a();
            try {
                m1599d(fm2.getClass()).invoke(null, fm2, mo1596a);
                Parcel parcel = mo1596a.f3690e;
                int i = mo1596a.f3694i;
                if (i >= 0) {
                    int i2 = mo1596a.f3689d.get(i);
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(dataPosition - i2);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(fm2.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
