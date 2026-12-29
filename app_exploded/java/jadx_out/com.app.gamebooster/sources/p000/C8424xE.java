package p000;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.internal.playcore_hsdp.zzg;
import com.google.gson.JsonIOException;

/* renamed from: xE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8424xE implements InterfaceC9469Pc1, zzg {

    /* renamed from: a */
    public final /* synthetic */ String f60235a;

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        throw new JsonIOException(this.f60235a);
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzg
    public Object zza() {
        HandlerThread handlerThread = new HandlerThread(this.f60235a, 10);
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }
}
