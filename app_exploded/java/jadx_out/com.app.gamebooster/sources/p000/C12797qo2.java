package p000;

import android.app.Application;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.reflect.InvocationTargetException;

/* renamed from: qo2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12797qo2 extends C13123so2 {

    /* renamed from: c */
    public static C12797qo2 f55780c;

    /* renamed from: d */
    public static final C9523Qc1 f55781d = new C9523Qc1(10);

    /* renamed from: b */
    public final Application f55782b;

    public C12797qo2(Application application) {
        this.f55782b = application;
    }

    /* renamed from: a */
    public final AbstractC12305no2 m33691a(Class cls, Application application) {
        if (!AbstractC8580zb.class.isAssignableFrom(cls)) {
            return super.create(cls);
        }
        try {
            AbstractC12305no2 abstractC12305no2 = (AbstractC12305no2) cls.getConstructor(Application.class).newInstance(application);
            AbstractC10379bz0.m10862n(abstractC12305no2);
            return abstractC12305no2;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(AbstractC9327Mm1.m4809p(cls, "Cannot create an instance of "), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(AbstractC9327Mm1.m4809p(cls, "Cannot create an instance of "), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(AbstractC9327Mm1.m4809p(cls, "Cannot create an instance of "), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(AbstractC9327Mm1.m4809p(cls, "Cannot create an instance of "), e4);
        }
    }

    @Override // p000.C13123so2, p000.InterfaceC12960ro2
    public final AbstractC12305no2 create(Class cls, AbstractC8161tH abstractC8161tH) {
        AbstractC10379bz0.m10865q(abstractC8161tH, HandleInvocationsFromAdViewer.KEY_EXTRAS);
        if (this.f55782b != null) {
            return create(cls);
        }
        Application application = (Application) abstractC8161tH.mo31836a(f55781d);
        if (application != null) {
            return m33691a(cls, application);
        }
        if (AbstractC8580zb.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return H02.m2944s(cls);
    }

    @Override // p000.C13123so2, p000.InterfaceC12960ro2
    public final AbstractC12305no2 create(Class cls) {
        AbstractC10379bz0.m10865q(cls, "modelClass");
        Application application = this.f55782b;
        if (application != null) {
            return m33691a(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }
}
