package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.hardware.fingerprint.FingerprintManager;
import com.google.android.gms.internal.playcore_hsdp.zzg;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import java.io.InputStream;

/* renamed from: B9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0077B9 implements W01, InterfaceC1687ZT, zzg {

    /* renamed from: a */
    public final /* synthetic */ int f885a;

    /* renamed from: b */
    public final Context f886b;

    public /* synthetic */ C0077B9(Context context, int i) {
        this.f885a = i;
        this.f886b = context;
    }

    /* renamed from: d */
    public static FingerprintManager m453d(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }
        return null;
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        switch (this.f885a) {
            case 1:
                return new C8587zi(this.f886b, this);
            default:
                return new C8587zi(this.f886b, c1320Ts.m7115Q(Integer.class, InputStream.class));
        }
    }

    @Override // p000.InterfaceC1687ZT
    /* renamed from: a */
    public Class mo454a() {
        return Drawable.class;
    }

    @Override // p000.InterfaceC1687ZT
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo455b(Object obj) {
    }

    @Override // p000.InterfaceC1687ZT
    /* renamed from: c */
    public Object mo456c(int i, Resources.Theme theme, Resources resources) {
        Context context = this.f886b;
        return AbstractC9028Gz0.m2855M(context, context, i, theme);
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzg
    public Object zza() {
        InterfaceC12706qC2 m34180d0;
        m34180d0 = AbstractC13032sC2.m34180d0(this.f886b, HsdpDeepLinkServiceFactory.createHsdpServiceIntent());
        return m34180d0;
    }

    public C0077B9(Context context) {
        this.f885a = 0;
        this.f886b = context.getApplicationContext();
    }
}
