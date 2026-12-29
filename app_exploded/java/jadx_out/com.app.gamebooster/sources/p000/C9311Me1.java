package p000;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* renamed from: Me1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9311Me1 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ C9149Je1 f9467f;

    /* renamed from: g */
    public final /* synthetic */ Context f9468g;

    /* renamed from: h */
    public final /* synthetic */ String f9469h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9311Me1(C9149Je1 c9149Je1, Context context, String str, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f9467f = c9149Je1;
        this.f9468g = context;
        this.f9469h = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9311Me1(this.f9467f, this.f9468g, this.f9469h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C9311Me1 c9311Me1 = (C9311Me1) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        c9311Me1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C9149Je1.m3854b(this.f9467f, this.f9468g, this.f9469h);
        return Ti2.f14964a;
    }
}
