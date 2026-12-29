package com.google.android.gms.common.internal;

import android.content.Intent;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.safedk.android.utils.Logger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zah extends zaj {
    final /* synthetic */ Intent zaa;
    final /* synthetic */ AbstractComponentCallbacksC1822o zab;
    final /* synthetic */ int zac;

    public zah(Intent intent, AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, int i) {
        this.zaa = intent;
        this.zab = abstractComponentCallbacksC1822o;
        this.zac = i;
    }

    public static void safedk_o_startActivityForResult_aa9268bd83b65f322a05c1af917b5d3a(AbstractComponentCallbacksC1822o p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    @Override // com.google.android.gms.common.internal.zaj
    public final void zaa() {
        Intent intent = this.zaa;
        if (intent != null) {
            safedk_o_startActivityForResult_aa9268bd83b65f322a05c1af917b5d3a(this.zab, intent, this.zac);
        }
    }
}
