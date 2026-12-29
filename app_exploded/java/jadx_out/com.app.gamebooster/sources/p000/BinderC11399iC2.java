package p000;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.media3.common.C1848C;
import com.google.android.gms.internal.playcore_hsdp.zzb;
import com.google.android.gms.internal.playcore_hsdp.zzc;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;
import java.util.Map;
import java.util.Objects;

/* renamed from: iC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class BinderC11399iC2 extends zzb {

    /* renamed from: a */
    public final /* synthetic */ String f46984a;

    /* renamed from: b */
    public final /* synthetic */ String f46985b;

    /* renamed from: c */
    public final /* synthetic */ IBinder f46986c;

    /* renamed from: d */
    public final /* synthetic */ int f46987d;

    /* renamed from: e */
    public final /* synthetic */ int f46988e;

    /* renamed from: f */
    public final /* synthetic */ InterfaceC12786ql0 f46989f;

    /* renamed from: g */
    public final /* synthetic */ Map f46990g;

    /* renamed from: h */
    public final /* synthetic */ C12214nC2 f46991h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC11399iC2(C12214nC2 c12214nC2, String str, String str2, IBinder iBinder, int i, int i2, InterfaceC12786ql0 interfaceC12786ql0, Map map) {
        super("com.google.android.play.core.hsdp.protocol.IHpoaServiceListener");
        this.f46984a = str;
        this.f46985b = str2;
        this.f46986c = iBinder;
        this.f46987d = i;
        this.f46988e = i2;
        this.f46989f = interfaceC12786ql0;
        this.f46990g = map;
        Objects.requireNonNull(c12214nC2);
        this.f46991h = c12214nC2;
    }

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m30257xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41169h);
        p0.startActivityForResult(p1, p2);
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41169h);
        p0.startActivity(p1);
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        Bundle bundle = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
        zzc.zzb(parcel);
        int i3 = bundle.getInt("statusCode", 9270);
        if (i3 == 9281) {
            Log.i("HpoaClientImpl", "onStateChange: HPOA_SERVICE_NO_OP");
            return true;
        }
        String str = this.f46985b;
        String str2 = this.f46984a;
        final C12214nC2 c12214nC2 = this.f46991h;
        if (i3 == 9282) {
            Activity activity = c12214nC2.f53027b;
            String packageName = activity.getPackageName();
            Map map = this.f46990g;
            Intent m8275d = Xo2.m8275d(str2, str, packageName, map);
            m8275d.addFlags(C1848C.BUFFER_FLAG_LAST_SAMPLE);
            if (activity.getPackageManager().resolveActivity(m8275d, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) != null) {
                m30257xcc933c3a(activity, m8275d, 0);
                return true;
            }
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, Xo2.m8274c(str2, str, map));
            return true;
        }
        InterfaceC12786ql0 interfaceC12786ql0 = this.f46989f;
        switch (i3) {
            case 9271:
                Log.i("HpoaClientImpl", "HPOA session started");
                GB2 gb2 = c12214nC2.f53026a;
                if (gb2 == null) {
                    AbstractC6925S.m30751h("HpoaClientImpl", "HPOA service is not available");
                    return true;
                }
                final Bundle bundle2 = new Bundle();
                bundle2.putString(RemoteConfigConstants.RequestFieldKey.APP_ID, str2);
                bundle2.putString("callerId", str);
                bundle2.putBinder("windowToken", this.f46986c);
                bundle2.putInt("clientWindowWidthPx", this.f46987d);
                bundle2.putInt("clientWindowHeightPx", this.f46988e);
                final int i4 = 0;
                gb2.m2505a(new Runnable() { // from class: eC2
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i4) {
                            case 0:
                                C12214nC2 c12214nC22 = c12214nC2;
                                Bundle bundle3 = bundle2;
                                try {
                                    GB2 gb22 = c12214nC22.f53026a;
                                    if (gb22 == null) {
                                        throw null;
                                    }
                                    IB2 ib2 = (IB2) gb22.f4834k;
                                    if (ib2 == null) {
                                        return;
                                    }
                                    C11233hB2 c11233hB2 = (C11233hB2) ib2;
                                    Parcel zza = c11233hB2.zza();
                                    zzc.zzc(zza, bundle3);
                                    c11233hB2.zzb(2, zza);
                                    return;
                                } catch (RemoteException e) {
                                    AbstractC6925S.m30752i("HpoaClientImpl", "Failed to call hpoaService.show", e);
                                    return;
                                }
                            default:
                                C12214nC2 c12214nC23 = c12214nC2;
                                Bundle bundle4 = bundle2;
                                try {
                                    GB2 gb23 = c12214nC23.f53026a;
                                    if (gb23 == null) {
                                        throw null;
                                    }
                                    IB2 ib22 = (IB2) gb23.f4834k;
                                    if (ib22 == null) {
                                        return;
                                    }
                                    C11233hB2 c11233hB22 = (C11233hB2) ib22;
                                    Parcel zza2 = c11233hB22.zza();
                                    zzc.zzc(zza2, bundle4);
                                    c11233hB22.zzb(3, zza2);
                                    return;
                                } catch (RemoteException e2) {
                                    AbstractC6925S.m30752i("HpoaClientImpl", "Failed to call hpoaService.endSession", e2);
                                    return;
                                }
                        }
                    }
                });
                return true;
            case 9272:
                Log.i("HpoaClientImpl", "HPOA session ended");
                GB2 gb22 = c12214nC2.f53026a;
                if (gb22 != null) {
                    gb22.m2507c(new DB2(gb22, 0));
                }
                return true;
            case 9273:
                Log.i("HpoaClientImpl", "HPOA UI to be added");
                return true;
            case 9274:
                Log.i("HpoaClientImpl", "HPOA UI attached");
                interfaceC12786ql0.onAffordanceStarted();
                return true;
            case 9275:
                Log.i("HpoaClientImpl", "HPOA UI to be removed");
                return true;
            case 9276:
                Log.i("HpoaClientImpl", "HPOA UI detached");
                interfaceC12786ql0.onAffordanceEnded();
                return true;
            case 9277:
                Log.i("HpoaClientImpl", "HPOA service requests to be disconnected");
                GB2 gb23 = c12214nC2.f53026a;
                if (gb23 == null) {
                    AbstractC6925S.m30751h("HpoaClientImpl", "HPOA service is not available");
                    return true;
                }
                final Bundle bundle3 = new Bundle();
                bundle3.putString(RemoteConfigConstants.RequestFieldKey.APP_ID, str2);
                bundle3.putString("callerId", str);
                final int i5 = 1;
                gb23.m2505a(new Runnable() { // from class: eC2
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i5) {
                            case 0:
                                C12214nC2 c12214nC22 = c12214nC2;
                                Bundle bundle32 = bundle3;
                                try {
                                    GB2 gb222 = c12214nC22.f53026a;
                                    if (gb222 == null) {
                                        throw null;
                                    }
                                    IB2 ib2 = (IB2) gb222.f4834k;
                                    if (ib2 == null) {
                                        return;
                                    }
                                    C11233hB2 c11233hB2 = (C11233hB2) ib2;
                                    Parcel zza = c11233hB2.zza();
                                    zzc.zzc(zza, bundle32);
                                    c11233hB2.zzb(2, zza);
                                    return;
                                } catch (RemoteException e) {
                                    AbstractC6925S.m30752i("HpoaClientImpl", "Failed to call hpoaService.show", e);
                                    return;
                                }
                            default:
                                C12214nC2 c12214nC23 = c12214nC2;
                                Bundle bundle4 = bundle3;
                                try {
                                    GB2 gb232 = c12214nC23.f53026a;
                                    if (gb232 == null) {
                                        throw null;
                                    }
                                    IB2 ib22 = (IB2) gb232.f4834k;
                                    if (ib22 == null) {
                                        return;
                                    }
                                    C11233hB2 c11233hB22 = (C11233hB2) ib22;
                                    Parcel zza2 = c11233hB22.zza();
                                    zzc.zzc(zza2, bundle4);
                                    c11233hB22.zzb(3, zza2);
                                    return;
                                } catch (RemoteException e2) {
                                    AbstractC6925S.m30752i("HpoaClientImpl", "Failed to call hpoaService.endSession", e2);
                                    return;
                                }
                        }
                    }
                });
                return true;
            default:
                AbstractC6925S.m30751h("HpoaClientImpl", "HPOA error: " + i3);
                Bundle bundle4 = new Bundle();
                if (i3 == 9278) {
                    bundle4.putString("errorMessage", "HPOA internal error");
                } else if (i3 == 9279) {
                    bundle4.putString("errorMessage", "HPOA authentication error");
                } else if (i3 == 9280) {
                    bundle4.putString("errorMessage", "HPOA invalid parameter");
                } else {
                    bundle4.putString("errorMessage", "HPOA unknown error");
                }
                interfaceC12786ql0.onError(bundle4);
                GB2 gb24 = c12214nC2.f53026a;
                if (gb24 != null) {
                    gb24.m2507c(new DB2(gb24, 0));
                    return true;
                }
                return true;
        }
    }
}
