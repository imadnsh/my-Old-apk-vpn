package p000;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* renamed from: so2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C13123so2 implements InterfaceC12960ro2 {

    /* renamed from: a */
    public static C13123so2 f57231a;

    @Override // p000.InterfaceC12960ro2
    public AbstractC12305no2 create(Class cls) {
        AbstractC10379bz0.m10865q(cls, "modelClass");
        return H02.m2944s(cls);
    }

    @Override // p000.InterfaceC12960ro2
    public AbstractC12305no2 create(Class cls, AbstractC8161tH abstractC8161tH) {
        AbstractC10379bz0.m10865q(abstractC8161tH, HandleInvocationsFromAdViewer.KEY_EXTRAS);
        return create(cls);
    }

    @Override // p000.InterfaceC12960ro2
    public final AbstractC12305no2 create(XD0 xd0, AbstractC8161tH abstractC8161tH) {
        AbstractC10379bz0.m10865q(xd0, "modelClass");
        return create(AbstractC13019s81.m34065H(xd0), abstractC8161tH);
    }
}
