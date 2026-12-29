package p000;

import android.net.Uri;
import android.view.InputEvent;
import kotlin.jvm.functions.Function2;

/* renamed from: uX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13399uX0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f58510f;

    /* renamed from: g */
    public final /* synthetic */ C13725wX0 f58511g;

    /* renamed from: h */
    public final /* synthetic */ Uri f58512h;

    /* renamed from: i */
    public final /* synthetic */ InputEvent f58513i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13399uX0(C13725wX0 c13725wX0, Uri uri, InputEvent inputEvent, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f58511g = c13725wX0;
        this.f58512h = uri;
        this.f58513i = inputEvent;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13399uX0(this.f58511g, this.f58512h, this.f58513i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13399uX0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f58510f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            AX0 ax0 = this.f58511g.f59767a;
            this.f58510f = 1;
            if (ax0.m203f(this.f58512h, this.f58513i, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
