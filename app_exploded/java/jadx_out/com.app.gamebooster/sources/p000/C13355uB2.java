package p000;

import android.app.Activity;
import android.os.Bundle;
import java.util.Map;

/* renamed from: uB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13355uB2 extends AbstractC0000A {

    /* renamed from: c */
    public final /* synthetic */ Activity f58272c;

    /* renamed from: d */
    public final /* synthetic */ String f58273d;

    /* renamed from: e */
    public final /* synthetic */ String f58274e;

    /* renamed from: f */
    public final /* synthetic */ Map f58275f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13355uB2(GL1 gl1, InterfaceC12786ql0 interfaceC12786ql0, Activity activity, String str, String str2, Map map) {
        super(interfaceC12786ql0, 11);
        this.f58272c = activity;
        this.f58273d = str;
        this.f58274e = str2;
        this.f58275f = map;
    }

    @Override // p000.InterfaceC12786ql0
    public final void onAffordanceEnded() {
        throw new UnsupportedOperationException("HPOA service should not be called in service based HSDP.");
    }

    @Override // p000.InterfaceC12786ql0
    public final void onAffordanceStarted() {
        throw new UnsupportedOperationException("HPOA service should not be called in service based HSDP.");
    }

    @Override // p000.InterfaceC12786ql0
    public final void onDeepLinkStarted() {
        throw new UnsupportedOperationException("HSDP Activity should not be started in service based HSDP.");
    }

    @Override // p000.AbstractC0000A, p000.InterfaceC12786ql0
    public final void onError(Bundle bundle) {
        Activity activity = this.f58272c;
        activity.runOnUiThread(new RunnableC0863Mu(5, activity, this.f58273d, this.f58274e, this.f58275f, false));
        super.onError(bundle);
    }
}
