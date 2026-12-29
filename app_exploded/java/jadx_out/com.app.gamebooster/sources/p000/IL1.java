package p000;

import android.app.Application;
import android.os.Bundle;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.reflect.Constructor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IL1 implements InterfaceC12960ro2 {

    /* renamed from: a */
    public final Application f6325a;

    /* renamed from: b */
    public final C12797qo2 f6326b;

    /* renamed from: c */
    public final Bundle f6327c;

    /* renamed from: d */
    public final HN0 f6328d;

    /* renamed from: e */
    public final EL1 f6329e;

    public IL1(Application application, HL1 hl1, Bundle bundle) {
        C12797qo2 c12797qo2;
        this.f6329e = hl1.getSavedStateRegistry();
        this.f6328d = hl1.getLifecycle();
        this.f6327c = bundle;
        this.f6325a = application;
        if (application != null) {
            if (C12797qo2.f55780c == null) {
                C12797qo2.f55780c = new C12797qo2(application);
            }
            c12797qo2 = C12797qo2.f55780c;
            AbstractC10379bz0.m10862n(c12797qo2);
        } else {
            c12797qo2 = new C12797qo2(null);
        }
        this.f6326b = c12797qo2;
    }

    /* renamed from: a */
    public final AbstractC12305no2 m3529a(Class cls, String str) {
        AbstractC10379bz0.m10865q(cls, "modelClass");
        HN0 hn0 = this.f6328d;
        if (hn0 == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = AbstractC8580zb.class.isAssignableFrom(cls);
        Application application = this.f6325a;
        Constructor m3788a = (!isAssignableFrom || application == null) ? JL1.m3788a(cls, JL1.f7062b) : JL1.m3788a(cls, JL1.f7061a);
        if (m3788a == null) {
            if (application != null) {
                return this.f6326b.create(cls);
            }
            if (C13123so2.f57231a == null) {
                C13123so2.f57231a = new C13123so2();
            }
            AbstractC10379bz0.m10862n(C13123so2.f57231a);
            return H02.m2944s(cls);
        }
        EL1 el1 = this.f6329e;
        AbstractC10379bz0.m10862n(el1);
        C13865xL1 m2719v = AbstractC8978Ga2.m2719v(el1.m1857a(str), this.f6327c);
        C14027yL1 c14027yL1 = new C14027yL1(str, m2719v);
        c14027yL1.m36066c(hn0, el1);
        FN0 fn0 = ((ZN0) hn0).f19234d;
        if (fn0 == FN0.f4189b || fn0.compareTo(FN0.f4191d) >= 0) {
            el1.m1860d();
        } else {
            hn0.mo3078a(new C1289TO(hn0, el1));
        }
        AbstractC12305no2 m3789b = (!isAssignableFrom || application == null) ? JL1.m3789b(cls, m3788a, m2719v) : JL1.m3789b(cls, m3788a, application, m2719v);
        m3789b.addCloseable("androidx.lifecycle.savedstate.vm.tag", c14027yL1);
        return m3789b;
    }

    @Override // p000.InterfaceC12960ro2
    public final AbstractC12305no2 create(XD0 xd0, AbstractC8161tH abstractC8161tH) {
        AbstractC10379bz0.m10865q(xd0, "modelClass");
        return create(AbstractC13019s81.m34065H(xd0), abstractC8161tH);
    }

    @Override // p000.InterfaceC12960ro2
    public final AbstractC12305no2 create(Class cls, AbstractC8161tH abstractC8161tH) {
        AbstractC10379bz0.m10865q(abstractC8161tH, HandleInvocationsFromAdViewer.KEY_EXTRAS);
        String str = (String) abstractC8161tH.mo31836a(AbstractC10216az0.f21598e);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (abstractC8161tH.mo31836a(AbstractC12937rh0.f56334j) == null || abstractC8161tH.mo31836a(AbstractC12937rh0.f56335k) == null) {
            if (this.f6328d != null) {
                return m3529a(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) abstractC8161tH.mo31836a(C12797qo2.f55781d);
        boolean isAssignableFrom = AbstractC8580zb.class.isAssignableFrom(cls);
        Constructor m3788a = (!isAssignableFrom || application == null) ? JL1.m3788a(cls, JL1.f7062b) : JL1.m3788a(cls, JL1.f7061a);
        return m3788a == null ? this.f6326b.create(cls, abstractC8161tH) : (!isAssignableFrom || application == null) ? JL1.m3789b(cls, m3788a, AbstractC12937rh0.m33924r(abstractC8161tH)) : JL1.m3789b(cls, m3788a, application, AbstractC12937rh0.m33924r(abstractC8161tH));
    }

    @Override // p000.InterfaceC12960ro2
    public final AbstractC12305no2 create(Class cls) {
        AbstractC10379bz0.m10865q(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return m3529a(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
