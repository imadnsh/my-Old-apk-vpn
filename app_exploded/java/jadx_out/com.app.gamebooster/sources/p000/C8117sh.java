package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;

/* renamed from: sh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8117sh extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f57135f;

    /* renamed from: g */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC5477a f57136g;

    /* renamed from: h */
    public int f57137h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8117sh(ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f57136g = viewTreeObserverOnGlobalLayoutListenerC5477a;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f57135f = obj;
        this.f57137h |= Integer.MIN_VALUE;
        return this.f57136g.m25000j(this);
    }
}
