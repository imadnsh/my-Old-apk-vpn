package p000;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* renamed from: ro2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC12960ro2 {
    default AbstractC12305no2 create(Class cls) {
        AbstractC10379bz0.m10865q(cls, "modelClass");
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default AbstractC12305no2 create(Class cls, AbstractC8161tH abstractC8161tH) {
        AbstractC10379bz0.m10865q(cls, "modelClass");
        AbstractC10379bz0.m10865q(abstractC8161tH, HandleInvocationsFromAdViewer.KEY_EXTRAS);
        return create(cls);
    }

    default AbstractC12305no2 create(XD0 xd0, AbstractC8161tH abstractC8161tH) {
        AbstractC10379bz0.m10865q(xd0, "modelClass");
        AbstractC10379bz0.m10865q(abstractC8161tH, HandleInvocationsFromAdViewer.KEY_EXTRAS);
        return create(AbstractC13019s81.m34065H(xd0), abstractC8161tH);
    }
}
