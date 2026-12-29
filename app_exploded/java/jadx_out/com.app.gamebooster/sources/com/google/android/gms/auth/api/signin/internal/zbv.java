package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;
import java.util.Objects;
import p000.AbstractC11426iQ0;
import p000.InterfaceC11589jQ0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zbv implements InterfaceC11589jQ0 {
    final /* synthetic */ SignInHubActivity zba;

    public /* synthetic */ zbv(SignInHubActivity signInHubActivity, byte[] bArr) {
        Objects.requireNonNull(signInHubActivity);
        this.zba = signInHubActivity;
    }

    @Override // p000.InterfaceC11589jQ0
    public final AbstractC11426iQ0 onCreateLoader(int i, Bundle bundle) {
        return new zbc(this.zba, GoogleApiClient.getAllClients());
    }

    @Override // p000.InterfaceC11589jQ0
    public final /* bridge */ /* synthetic */ void onLoadFinished(AbstractC11426iQ0 abstractC11426iQ0, Object obj) {
        SignInHubActivity signInHubActivity = this.zba;
        signInHubActivity.setResult(signInHubActivity.zba(), signInHubActivity.zbb());
        signInHubActivity.finish();
    }

    @Override // p000.InterfaceC11589jQ0
    public final void onLoaderReset(AbstractC11426iQ0 abstractC11426iQ0) {
    }
}
