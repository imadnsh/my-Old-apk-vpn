package com.google.android.gms.ads.internal.client.hsdp;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.zzo;
import java.util.Objects;
import p000.InterfaceC12786ql0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzb implements InterfaceC12786ql0 {
    final /* synthetic */ IHsdpServiceCallback zza;

    public zzb(HsdpDeepLinkServiceWrapper hsdpDeepLinkServiceWrapper, IHsdpServiceCallback iHsdpServiceCallback) {
        this.zza = iHsdpServiceCallback;
        Objects.requireNonNull(hsdpDeepLinkServiceWrapper);
    }

    @Override // p000.InterfaceC12786ql0
    public final void onAffordanceEnded() {
    }

    @Override // p000.InterfaceC12786ql0
    public final void onAffordanceStarted() {
    }

    @Override // p000.InterfaceC12786ql0
    public final void onDeepLinkStarted() {
    }

    @Override // p000.InterfaceC12786ql0
    public final void onDismissed(Bundle bundle) {
        IHsdpServiceCallback iHsdpServiceCallback = this.zza;
        if (iHsdpServiceCallback != null) {
            try {
                iHsdpServiceCallback.onDismissed(bundle);
            } catch (RemoteException e) {
                zzo.zzg("RemoteException in onDismissed", e);
            }
        }
    }

    @Override // p000.InterfaceC12786ql0
    public final void onError(Bundle bundle) {
        IHsdpServiceCallback iHsdpServiceCallback = this.zza;
        if (iHsdpServiceCallback != null) {
            try {
                iHsdpServiceCallback.onError(bundle);
            } catch (RemoteException e) {
                zzo.zzg("RemoteException in onError", e);
            }
        }
    }

    @Override // p000.InterfaceC12786ql0
    public final void onShown(Bundle bundle) {
        IHsdpServiceCallback iHsdpServiceCallback = this.zza;
        if (iHsdpServiceCallback != null) {
            try {
                iHsdpServiceCallback.onShown(bundle);
            } catch (RemoteException e) {
                zzo.zzg("RemoteException in onShown", e);
            }
        }
    }
}
