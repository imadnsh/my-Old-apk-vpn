package p000;

import android.app.Activity;
import android.os.Bundle;
import java.util.Map;

/* renamed from: wB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13681wB2 extends AbstractC0000A {

    /* renamed from: c */
    public final /* synthetic */ Activity f59580c;

    /* renamed from: d */
    public final /* synthetic */ String f59581d;

    /* renamed from: e */
    public final /* synthetic */ String f59582e;

    /* renamed from: f */
    public final /* synthetic */ Map f59583f;

    /* renamed from: g */
    public final /* synthetic */ GL1 f59584g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13681wB2(GL1 gl1, InterfaceC12786ql0 interfaceC12786ql0, Activity activity, String str, String str2, Map map) {
        super(interfaceC12786ql0, 11);
        this.f59580c = activity;
        this.f59581d = str;
        this.f59582e = str2;
        this.f59583f = map;
        this.f59584g = gl1;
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
    public final void onDismissed(Bundle bundle) {
        this.f59580c.runOnUiThread(new RunnableC13518vB2(this, 1));
        super.onDismissed(bundle);
    }

    @Override // p000.AbstractC0000A, p000.InterfaceC12786ql0
    public final void onError(Bundle bundle) {
        String str = this.f59582e;
        Map map = this.f59583f;
        Activity activity = this.f59580c;
        activity.runOnUiThread(new Ru2(this, activity, this.f59581d, str, map));
        super.onError(bundle);
    }

    @Override // p000.AbstractC0000A, p000.InterfaceC12786ql0
    public final void onShown(Bundle bundle) {
        this.f59580c.runOnUiThread(new RunnableC13518vB2(this, 0));
        super.onShown(bundle);
    }
}
