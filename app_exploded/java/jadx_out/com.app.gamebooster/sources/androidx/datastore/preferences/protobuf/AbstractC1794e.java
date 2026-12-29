package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC10989fk2;
import p000.AbstractC9327Mm1;
import p000.C10045Zu1;
import p000.C13893xZ1;
import p000.C7440iz;
import p000.InterfaceC12563pM1;

/* renamed from: androidx.datastore.preferences.protobuf.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1794e extends AbstractC1790a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC1794e> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C1800k unknownFields;

    public AbstractC1794e() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C1800k.f20925f;
    }

    /* renamed from: d */
    public static AbstractC1794e m9684d(Class cls) {
        AbstractC1794e abstractC1794e = defaultInstanceMap.get(cls);
        if (abstractC1794e == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1794e = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC1794e != null) {
            return abstractC1794e;
        }
        AbstractC1794e abstractC1794e2 = (AbstractC1794e) ((AbstractC1794e) AbstractC10989fk2.m29607d(cls)).mo9688c(6);
        if (abstractC1794e2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC1794e2);
        return abstractC1794e2;
    }

    /* renamed from: e */
    public static Object m9685e(Method method, AbstractC1794e abstractC1794e, Object... objArr) {
        try {
            return method.invoke(abstractC1794e, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* renamed from: f */
    public static final boolean m9686f(AbstractC1794e abstractC1794e, boolean z) {
        byte byteValue = ((Byte) abstractC1794e.mo9688c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        C10045Zu1 c10045Zu1 = C10045Zu1.f19683c;
        c10045Zu1.getClass();
        boolean mo9717d = c10045Zu1.m9091a(abstractC1794e.getClass()).mo9717d(abstractC1794e);
        if (z) {
            abstractC1794e.mo9688c(2);
        }
        return mo9717d;
    }

    /* renamed from: j */
    public static void m9687j(Class cls, AbstractC1794e abstractC1794e) {
        abstractC1794e.m9690h();
        defaultInstanceMap.put(cls, abstractC1794e);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1790a
    /* renamed from: a */
    public final int mo9613a(InterfaceC12563pM1 interfaceC12563pM1) {
        int mo9719f;
        int mo9719f2;
        if (m9689g()) {
            if (interfaceC12563pM1 == null) {
                C10045Zu1 c10045Zu1 = C10045Zu1.f19683c;
                c10045Zu1.getClass();
                mo9719f2 = c10045Zu1.m9091a(getClass()).mo9719f(this);
            } else {
                mo9719f2 = interfaceC12563pM1.mo9719f(this);
            }
            if (mo9719f2 >= 0) {
                return mo9719f2;
            }
            throw new IllegalStateException(AbstractC9327Mm1.m4805l(mo9719f2, "serialized size must be non-negative, was "));
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (interfaceC12563pM1 == null) {
            C10045Zu1 c10045Zu12 = C10045Zu1.f19683c;
            c10045Zu12.getClass();
            mo9719f = c10045Zu12.m9091a(getClass()).mo9719f(this);
        } else {
            mo9719f = interfaceC12563pM1.mo9719f(this);
        }
        m9692k(mo9719f);
        return mo9719f;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1790a
    /* renamed from: b */
    public final void mo9614b(C7440iz c7440iz) {
        C10045Zu1 c10045Zu1 = C10045Zu1.f19683c;
        c10045Zu1.getClass();
        InterfaceC12563pM1 m9091a = c10045Zu1.m9091a(getClass());
        C13893xZ1 c13893xZ1 = c7440iz.f49667i;
        if (c13893xZ1 == null) {
            c13893xZ1 = new C13893xZ1(c7440iz);
        }
        m9091a.mo9720g(this, c13893xZ1);
    }

    /* renamed from: c */
    public abstract Object mo9688c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C10045Zu1 c10045Zu1 = C10045Zu1.f19683c;
        c10045Zu1.getClass();
        return c10045Zu1.m9091a(getClass()).mo9722i(this, (AbstractC1794e) obj);
    }

    /* renamed from: g */
    public final boolean m9689g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    /* renamed from: h */
    public final void m9690h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (m9689g()) {
            C10045Zu1 c10045Zu1 = C10045Zu1.f19683c;
            c10045Zu1.getClass();
            return c10045Zu1.m9091a(getClass()).mo9721h(this);
        }
        if (this.memoizedHashCode == 0) {
            C10045Zu1 c10045Zu12 = C10045Zu1.f19683c;
            c10045Zu12.getClass();
            this.memoizedHashCode = c10045Zu12.m9091a(getClass()).mo9721h(this);
        }
        return this.memoizedHashCode;
    }

    /* renamed from: i */
    public final AbstractC1794e m9691i() {
        return (AbstractC1794e) mo9688c(4);
    }

    /* renamed from: k */
    public final void m9692k(int i) {
        if (i < 0) {
            throw new IllegalStateException(AbstractC9327Mm1.m4805l(i, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC1795f.f20903a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        AbstractC1795f.m9695c(this, sb, 0);
        return sb.toString();
    }
}
