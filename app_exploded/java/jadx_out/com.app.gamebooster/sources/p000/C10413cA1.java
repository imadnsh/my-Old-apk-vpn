package p000;

import android.graphics.drawable.Animatable;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: cA1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10413cA1 extends C8874Ec0 implements InterfaceC0545IF {

    /* renamed from: d */
    public final /* synthetic */ EventDispatcher f22302d;

    /* renamed from: e */
    public final /* synthetic */ C10577dA1 f22303e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10413cA1(EventDispatcher eventDispatcher, C10577dA1 c10577dA1) {
        super(new C10001Yz1());
        this.f22302d = eventDispatcher;
        this.f22303e = c10577dA1;
    }

    @Override // p000.InterfaceC0545IF
    /* renamed from: a */
    public final void mo695a(Object obj, String str) {
        AbstractC10379bz0.m10865q(str, "id");
    }

    @Override // p000.InterfaceC0545IF
    /* renamed from: c */
    public final void mo697c(String str, Throwable th) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(th, "throwable");
        EventDispatcher eventDispatcher = this.f22302d;
        if (eventDispatcher == null) {
            return;
        }
        C10577dA1 c10577dA1 = this.f22303e;
        eventDispatcher.mo85g(new C12804qr0(LV1.m4350F(c10577dA1), c10577dA1.getId(), 1, th.getMessage(), null, 0, 0, 0, 0));
    }

    @Override // p000.InterfaceC0545IF
    /* renamed from: d */
    public final void mo698d(String str) {
        AbstractC10379bz0.m10865q(str, "id");
    }

    @Override // p000.InterfaceC0545IF
    /* renamed from: j */
    public final void mo700j(String str, Object obj, Animatable animatable) {
        EventDispatcher eventDispatcher;
        InterfaceC11497ir0 interfaceC11497ir0 = (InterfaceC11497ir0) obj;
        AbstractC10379bz0.m10865q(str, "id");
        if (interfaceC11497ir0 != null) {
            C10577dA1 c10577dA1 = this.f22303e;
            if (c10577dA1.getImageSource$ReactAndroid_release() == null || (eventDispatcher = this.f22302d) == null) {
                return;
            }
            int m4350F = LV1.m4350F(c10577dA1);
            int id = c10577dA1.getId();
            C9336Mr0 imageSource$ReactAndroid_release = c10577dA1.getImageSource$ReactAndroid_release();
            eventDispatcher.mo85g(new C12804qr0(m4350F, id, 2, null, imageSource$ReactAndroid_release != null ? imageSource$ReactAndroid_release.f9690a : null, interfaceC11497ir0.getWidth(), interfaceC11497ir0.getHeight(), 0, 0));
            eventDispatcher.mo85g(new C12804qr0(LV1.m4350F(c10577dA1), c10577dA1.getId(), 3));
        }
    }

    @Override // p000.InterfaceC0545IF
    /* renamed from: l */
    public final void mo701l(Object obj, String str) {
        AbstractC10379bz0.m10865q(str, "id");
        EventDispatcher eventDispatcher = this.f22302d;
        if (eventDispatcher == null) {
            return;
        }
        C10577dA1 c10577dA1 = this.f22303e;
        eventDispatcher.mo85g(new C12804qr0(LV1.m4350F(c10577dA1), c10577dA1.getId(), 4));
    }

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        int i2;
        EventDispatcher eventDispatcher = this.f22302d;
        if (eventDispatcher != null) {
            C10577dA1 c10577dA1 = this.f22303e;
            if (c10577dA1.getImageSource$ReactAndroid_release() != null) {
                int m4350F = LV1.m4350F(c10577dA1);
                int id = c10577dA1.getId();
                C9336Mr0 imageSource$ReactAndroid_release = c10577dA1.getImageSource$ReactAndroid_release();
                i2 = i;
                eventDispatcher.mo85g(new C12804qr0(m4350F, id, 5, null, imageSource$ReactAndroid_release != null ? imageSource$ReactAndroid_release.f9690a : null, 0, 0, i2, 10000));
                return super.onLevelChange(i2);
            }
        }
        i2 = i;
        return super.onLevelChange(i2);
    }

    @Override // p000.InterfaceC0545IF
    /* renamed from: p */
    public final void mo702p(String str, Throwable th) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(th, "throwable");
    }
}
