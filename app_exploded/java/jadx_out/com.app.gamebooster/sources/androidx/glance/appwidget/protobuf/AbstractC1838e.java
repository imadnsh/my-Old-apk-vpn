package androidx.glance.appwidget.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC10663dk2;
import p000.AbstractC9327Mm1;
import p000.C9937Xu1;
import p000.InterfaceC12234nM1;

/* renamed from: androidx.glance.appwidget.protobuf.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1838e extends AbstractC1834a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC1838e> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C1844k unknownFields;

    public AbstractC1838e() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C1844k.f21139f;
    }

    /* renamed from: c */
    public static AbstractC1838e m9953c(Class cls) {
        AbstractC1838e abstractC1838e = defaultInstanceMap.get(cls);
        if (abstractC1838e == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1838e = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC1838e != null) {
            return abstractC1838e;
        }
        AbstractC1838e abstractC1838e2 = (AbstractC1838e) ((AbstractC1838e) AbstractC10663dk2.m28868b(cls)).mo4926b(6);
        if (abstractC1838e2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC1838e2);
        return abstractC1838e2;
    }

    /* renamed from: d */
    public static Object m9954d(Method method, AbstractC1838e abstractC1838e, Object... objArr) {
        try {
            return method.invoke(abstractC1838e, objArr);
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

    /* renamed from: e */
    public static final boolean m9955e(AbstractC1838e abstractC1838e, boolean z) {
        byte byteValue = ((Byte) abstractC1838e.mo4926b(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        C9937Xu1 c9937Xu1 = C9937Xu1.f18102c;
        c9937Xu1.getClass();
        boolean mo9987d = c9937Xu1.m8303a(abstractC1838e.getClass()).mo9987d(abstractC1838e);
        if (z) {
            abstractC1838e.mo4926b(2);
        }
        return mo9987d;
    }

    /* renamed from: i */
    public static void m9956i(Class cls, AbstractC1838e abstractC1838e) {
        abstractC1838e.m9958g();
        defaultInstanceMap.put(cls, abstractC1838e);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC1834a
    /* renamed from: a */
    public final int mo9909a(InterfaceC12234nM1 interfaceC12234nM1) {
        int mo9989f;
        int mo9989f2;
        if (m9957f()) {
            if (interfaceC12234nM1 == null) {
                C9937Xu1 c9937Xu1 = C9937Xu1.f18102c;
                c9937Xu1.getClass();
                mo9989f2 = c9937Xu1.m8303a(getClass()).mo9989f(this);
            } else {
                mo9989f2 = interfaceC12234nM1.mo9989f(this);
            }
            if (mo9989f2 >= 0) {
                return mo9989f2;
            }
            throw new IllegalStateException(AbstractC9327Mm1.m4805l(mo9989f2, "serialized size must be non-negative, was "));
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (interfaceC12234nM1 == null) {
            C9937Xu1 c9937Xu12 = C9937Xu1.f18102c;
            c9937Xu12.getClass();
            mo9989f = c9937Xu12.m8303a(getClass()).mo9989f(this);
        } else {
            mo9989f = interfaceC12234nM1.mo9989f(this);
        }
        m9960j(mo9989f);
        return mo9989f;
    }

    /* renamed from: b */
    public abstract Object mo4926b(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C9937Xu1 c9937Xu1 = C9937Xu1.f18102c;
        c9937Xu1.getClass();
        return c9937Xu1.m8303a(getClass()).mo9992i(this, (AbstractC1838e) obj);
    }

    /* renamed from: f */
    public final boolean m9957f() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    /* renamed from: g */
    public final void m9958g() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    /* renamed from: h */
    public final AbstractC1838e m9959h() {
        return (AbstractC1838e) mo4926b(4);
    }

    public final int hashCode() {
        if (m9957f()) {
            C9937Xu1 c9937Xu1 = C9937Xu1.f18102c;
            c9937Xu1.getClass();
            return c9937Xu1.m8303a(getClass()).mo9988e(this);
        }
        if (this.memoizedHashCode == 0) {
            C9937Xu1 c9937Xu12 = C9937Xu1.f18102c;
            c9937Xu12.getClass();
            this.memoizedHashCode = c9937Xu12.m8303a(getClass()).mo9988e(this);
        }
        return this.memoizedHashCode;
    }

    /* renamed from: j */
    public final void m9960j(int i) {
        if (i < 0) {
            throw new IllegalStateException(AbstractC9327Mm1.m4805l(i, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC1839f.f21115a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        AbstractC1839f.m9963c(this, sb, 0);
        return sb.toString();
    }
}
