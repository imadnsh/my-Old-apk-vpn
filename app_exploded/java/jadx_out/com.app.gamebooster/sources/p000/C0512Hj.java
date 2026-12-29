package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.AudioAttributes;

/* renamed from: Hj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0512Hj extends ContentObserver {

    /* renamed from: a */
    public final ContentResolver f5945a;

    /* renamed from: b */
    public final Uri f5946b;

    /* renamed from: c */
    public final /* synthetic */ C0575Ij f5947c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0512Hj(C0575Ij c0575Ij, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.f5947c = c0575Ij;
        this.f5945a = contentResolver;
        this.f5946b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        C0575Ij c0575Ij = this.f5947c;
        c0575Ij.m3656a(C0310Ej.m1952c((Context) c0575Ij.f6550b, (AudioAttributes) c0575Ij.f6558j, (C0650Jj) c0575Ij.f6557i));
    }
}
