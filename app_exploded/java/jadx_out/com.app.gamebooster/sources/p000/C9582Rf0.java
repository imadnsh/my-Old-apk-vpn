package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: Rf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9582Rf0 {

    /* renamed from: a */
    public final AbstractC0200D1 f13272a;

    /* renamed from: b */
    public final Object f13273b;

    /* renamed from: c */
    public final AbstractC0200D1 f13274c;

    /* renamed from: d */
    public final C9474Pf0 f13275d;

    /* renamed from: e */
    public final Method f13276e;

    public C9582Rf0(AbstractC0200D1 abstractC0200D1, Object obj, AbstractC0200D1 abstractC0200D12, C9474Pf0 c9474Pf0, Class cls) {
        if (abstractC0200D1 == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
        if (c9474Pf0.f11740b == Bu2.f1407f && abstractC0200D12 == null) {
            throw new IllegalArgumentException("Null messageDefaultInstance");
        }
        this.f13272a = abstractC0200D1;
        this.f13273b = obj;
        this.f13274c = abstractC0200D12;
        this.f13275d = c9474Pf0;
        if (!InterfaceC10213ay0.class.isAssignableFrom(cls)) {
            this.f13276e = null;
            return;
        }
        try {
            this.f13276e = cls.getMethod("valueOf", Integer.TYPE);
        } catch (NoSuchMethodException e) {
            String name = cls.getName();
            throw new RuntimeException(GD0.m2530l("Generated message class \"", name, new StringBuilder(name.length() + 52), "\" missing method \"valueOf\"."), e);
        }
    }

    /* renamed from: a */
    public final Object m6455a(Object obj) {
        if (this.f13275d.f11740b.f1410a != Eu2.ENUM) {
            return obj;
        }
        try {
            return this.f13276e.invoke(null, (Integer) obj);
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

    /* renamed from: b */
    public final Object m6456b(Object obj) {
        return this.f13275d.f11740b.f1410a == Eu2.ENUM ? Integer.valueOf(((InterfaceC10213ay0) obj).getNumber()) : obj;
    }
}
