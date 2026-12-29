package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.internal.playcore_hsdp.zzb;
import com.google.android.gms.internal.playcore_hsdp.zzc;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: mB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BinderC12048mB2 extends zzb {

    /* renamed from: a */
    public final /* synthetic */ int f52190a = 1;

    /* renamed from: b */
    public final /* synthetic */ C13029sB2 f52191b;

    /* renamed from: c */
    public final /* synthetic */ Object f52192c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC12048mB2(C13029sB2 c13029sB2) {
        super("com.google.android.play.core.hsdp.protocol.IHsdpServiceListener");
        this.f52192c = c13029sB2;
        this.f52191b = c13029sB2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.playcore_hsdp.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) {
        BinderC12048mB2 binderC12048mB2;
        switch (this.f52190a) {
            case 0:
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    zzc.zzb(parcel);
                    GB2 gb2 = this.f52191b.f56793b;
                    gb2.getClass();
                    gb2.m2507c(new DB2(gb2, 0));
                    return true;
                }
                Bundle bundle = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
                zzc.zzb(parcel);
                InterfaceC12949rl0 interfaceC12949rl0 = (InterfaceC12949rl0) this.f52192c;
                int i3 = bundle.getInt("hsdpPrewarmStatusCode", 1);
                if (!bundle.containsKey("hsdpPrewarmStatusCode")) {
                    AbstractC6925S.m30769z("HsdpClientImpl", "HsdpServicePrewarmListener.onStateChange: cannot find status code");
                }
                if (Log.isLoggable("HsdpClientImpl", 3)) {
                    Log.d("HsdpClientImpl", "HsdpServicePrewarmListener.onStateChange: " + i3);
                }
                String string = bundle.getString("errorMessage", "");
                if (i3 == 2) {
                    return true;
                }
                if (i3 == 6) {
                    interfaceC12949rl0.onCompleted(new Bundle());
                    return true;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("errorCode", i3);
                bundle2.putString("errorMessage", string);
                interfaceC12949rl0.onError(bundle2);
                return true;
            default:
                boolean z = true;
                if (i == 1) {
                    Bundle bundle3 = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
                    zzc.zzb(parcel);
                    C13029sB2 c13029sB2 = (C13029sB2) this.f52192c;
                    int i4 = bundle3.getInt("hsdpStatusCode", 1);
                    if (!bundle3.containsKey("hsdpStatusCode")) {
                        AbstractC6925S.m30769z("HsdpClientImpl", "HsdpServiceListener.onStateChange: cannot find status code");
                    }
                    final String string2 = bundle3.getString("targetPackage", "");
                    if (Log.isLoggable("HsdpClientImpl", 4)) {
                        Log.i("HsdpClientImpl", "HsdpServiceListener.onStateChange: " + i4 + " for target package: " + string2);
                    }
                    if (!string2.isEmpty()) {
                        switch (i4) {
                            case 1:
                                C13029sB2.m34137b(c13029sB2, string2, 4, new RunnableC12211nB2(this, string2, i4, bundle3.getString("errorMessage", "HSDP service unknown status"), 0));
                                return z;
                            case 2:
                                break;
                            case 3:
                                binderC12048mB2 = this;
                                C13029sB2.m34137b(c13029sB2, string2, 2, null);
                                return z;
                            case 4:
                                binderC12048mB2 = this;
                                C13029sB2.m34137b(c13029sB2, string2, 3, null);
                                return z;
                            case 5:
                                binderC12048mB2 = this;
                                final int i5 = 0;
                                C13029sB2.m34137b(c13029sB2, string2, 4, new Runnable(this) { // from class: pB2

                                    /* renamed from: b */
                                    public final /* synthetic */ BinderC12048mB2 f54633b;

                                    {
                                        this.f54633b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i5) {
                                            case 0:
                                                ((C13029sB2) this.f54633b.f52192c).f56794c.remove(string2);
                                                break;
                                            default:
                                                ((C13029sB2) this.f54633b.f52192c).f56794c.remove(string2);
                                                break;
                                        }
                                    }
                                });
                                return z;
                            case 6:
                                C13029sB2.m34137b(c13029sB2, string2, 4, new RunnableC12211nB2(this, string2, i4, bundle3.getString("errorMessage", "HSDP service error"), 0));
                                return z;
                            case 7:
                                final int i6 = 1;
                                C13029sB2.m34137b(c13029sB2, string2, 5, new Runnable(this) { // from class: pB2

                                    /* renamed from: b */
                                    public final /* synthetic */ BinderC12048mB2 f54633b;

                                    {
                                        this.f54633b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i6) {
                                            case 0:
                                                ((C13029sB2) this.f54633b.f52192c).f56794c.remove(string2);
                                                break;
                                            default:
                                                ((C13029sB2) this.f54633b.f52192c).f56794c.remove(string2);
                                                break;
                                        }
                                    }
                                });
                                return z;
                            case 8:
                                C13029sB2.m34137b(c13029sB2, string2, 4, new RunnableC12211nB2(this, string2, i4, bundle3.getString("errorMessage", "HSDP service cancelled"), 0));
                                return z;
                            default:
                                AbstractC6925S.m30769z("HsdpClientImpl", "Ignoring HSDP service unsupported status code: " + i4 + " for target package: " + string2);
                                break;
                        }
                    } else {
                        AbstractC6925S.m30751h("HsdpClientImpl", "HsdpServiceListener.onStateChange: cannot find target package");
                    }
                } else if (i != 2) {
                    z = false;
                } else {
                    zzc.zzb(parcel);
                    GB2 gb22 = this.f52191b.f56793b;
                    gb22.getClass();
                    gb22.m2507c(new DB2(gb22, 0));
                }
                return z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC12048mB2(C13029sB2 c13029sB2, InterfaceC12949rl0 interfaceC12949rl0) {
        super("com.google.android.play.core.hsdp.protocol.IHsdpServicePrewarmListener");
        this.f52192c = interfaceC12949rl0;
        this.f52191b = c13029sB2;
    }
}
