package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.BaseAdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeez extends com.google.android.gms.ads.internal.client.zzds {
    final Map zza = new HashMap();
    private final Context zzb;
    private final WeakReference zzc;
    private final zzeen zzd;
    private final zzher zze;
    private zzeec zzf;

    public zzeez(Context context, WeakReference weakReference, zzeen zzeenVar, zzefb zzefbVar, zzher zzherVar) {
        this.zzb = context;
        this.zzc = weakReference;
        this.zzd = zzeenVar;
        this.zze = zzherVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public final synchronized void zzf(String str) {
        try {
            zzheh.zzs(this.zzf.zzn(str), new zzeeu(this), this.zze);
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "OutOfContextTester.setAdAsOutOfContext");
            this.zzd.zzn();
        }
    }

    private final synchronized void zzj(String str) {
        try {
            zzheh.zzs(this.zzf.zzn(str), new zzeev(this), this.zze);
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "OutOfContextTester.setAdAsShown");
            this.zzd.zzn();
        }
    }

    private final Context zzk() {
        Context context = (Context) this.zzc.get();
        return context == null ? this.zzb : context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzl(Object obj) {
        ResponseInfo responseInfo;
        com.google.android.gms.ads.internal.client.zzdx zzd;
        if (obj instanceof LoadAdError) {
            responseInfo = ((LoadAdError) obj).getResponseInfo();
        } else if (obj instanceof AppOpenAd) {
            responseInfo = ((AppOpenAd) obj).getResponseInfo();
        } else if (obj instanceof InterstitialAd) {
            responseInfo = ((InterstitialAd) obj).getResponseInfo();
        } else if (obj instanceof RewardedAd) {
            responseInfo = ((RewardedAd) obj).getResponseInfo();
        } else if (obj instanceof RewardedInterstitialAd) {
            responseInfo = ((RewardedInterstitialAd) obj).getResponseInfo();
        } else if (obj instanceof AdView) {
            responseInfo = ((AdView) obj).getResponseInfo();
        } else {
            if (!(obj instanceof NativeAd)) {
                return "";
            }
            responseInfo = ((NativeAd) obj).getResponseInfo();
        }
        if (responseInfo == null || (zzd = responseInfo.zzd()) == null) {
            return "";
        }
        try {
            return zzd.zzj();
        } catch (RemoteException unused) {
            return "";
        }
    }

    public final void zza(zzeec zzeecVar) {
        this.zzf = zzeecVar;
    }

    public final synchronized void zzb(zzefa zzefaVar) {
        char c;
        try {
            String zzb = zzefaVar.zzb();
            switch (zzb.hashCode()) {
                case -1999289321:
                    if (zzb.equals("NATIVE")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1372958932:
                    if (zzb.equals("INTERSTITIAL")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -428325382:
                    if (zzb.equals("APP_OPEN_AD")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 543046670:
                    if (zzb.equals(BrandSafetyUtils.f38777k)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1854800829:
                    if (zzb.equals("REWARDED_INTERSTITIAL")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1951953708:
                    if (zzb.equals("BANNER")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                String zza = zzefaVar.zza();
                AppOpenAd.load(zzk(), zza, zzefaVar.zzc(), new zzeeo(this, zza));
                return;
            }
            if (c == 1) {
                String zza2 = zzefaVar.zza();
                zzbji zzbjiVar = zzbjr.zzlc;
                BaseAdView adManagerAdView = (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue() && zzefaVar.zzg()) ? new AdManagerAdView(zzk()) : new AdView(zzk());
                adManagerAdView.setAdSize(zzefaVar.zzd());
                adManagerAdView.setAdUnitId(zza2);
                adManagerAdView.setAdListener(new zzeep(this, zza2, adManagerAdView));
                VideoOptions zzf = zzefaVar.zzf();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue() && zzefaVar.zzg() && zzf != null) {
                    ((AdManagerAdView) adManagerAdView).setVideoOptions(zzf);
                }
                adManagerAdView.loadAd(zzefaVar.zzc());
                return;
            }
            if (c == 2) {
                String zza3 = zzefaVar.zza();
                InterstitialAd.load(zzk(), zza3, zzefaVar.zzc(), new zzeeq(this, zza3));
                return;
            }
            if (c != 3) {
                if (c == 4) {
                    String zza4 = zzefaVar.zza();
                    RewardedAd.load(zzk(), zza4, zzefaVar.zzc(), new zzeer(this, zza4));
                    return;
                } else {
                    if (c != 5) {
                        return;
                    }
                    String zza5 = zzefaVar.zza();
                    RewardedInterstitialAd.load(zzk(), zza5, zzefaVar.zzc(), new zzees(this, zza5));
                    return;
                }
            }
            final String zza6 = zzefaVar.zza();
            AdLoader.Builder builder = new AdLoader.Builder(zzk(), zza6);
            builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() { // from class: com.google.android.gms.internal.ads.zzeex
                @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
                public final /* synthetic */ void onNativeAdLoaded(NativeAd nativeAd) {
                    zzeez.this.zzd(zza6, nativeAd);
                }
            });
            builder.withAdListener(new zzeet(this));
            NativeAdOptions zze = zzefaVar.zze();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlc)).booleanValue() && zze != null) {
                builder.withNativeAdOptions(zze);
            }
            builder.build().loadAd(zzefaVar.zzc());
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:9:0x000b, B:11:0x0013, B:13:0x0025, B:15:0x0029, B:17:0x002d, B:19:0x0031, B:22:0x003b, B:24:0x0046, B:27:0x004d, B:29:0x0051, B:32:0x0058, B:34:0x005c, B:37:0x0065, B:39:0x0069, B:42:0x0072, B:44:0x0082, B:46:0x0086, B:48:0x008a, B:51:0x0038), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:9:0x000b, B:11:0x0013, B:13:0x0025, B:15:0x0029, B:17:0x002d, B:19:0x0031, B:22:0x003b, B:24:0x0046, B:27:0x004d, B:29:0x0051, B:32:0x0058, B:34:0x005c, B:37:0x0065, B:39:0x0069, B:42:0x0072, B:44:0x0082, B:46:0x0086, B:48:0x008a, B:51:0x0038), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void zzc(java.lang.String r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            com.google.android.gms.internal.ads.zzeen r0 = r5.zzd     // Catch: java.lang.Throwable -> L36
            android.app.Activity r0 = r0.zzo()     // Catch: java.lang.Throwable -> L36
            if (r0 != 0) goto Lb
            goto La5
        Lb:
            java.util.Map r1 = r5.zza     // Catch: java.lang.Throwable -> L36
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L36
            if (r2 == 0) goto La5
            com.google.android.gms.internal.ads.zzbji r3 = com.google.android.gms.internal.ads.zzbjr.zzlb     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.internal.ads.zzbjp r4 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch: java.lang.Throwable -> L36
            java.lang.Object r4 = r4.zzd(r3)     // Catch: java.lang.Throwable -> L36
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L36
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> L36
            if (r4 == 0) goto L38
            boolean r4 = r2 instanceof com.google.android.gms.ads.appopen.AppOpenAd     // Catch: java.lang.Throwable -> L36
            if (r4 != 0) goto L38
            boolean r4 = r2 instanceof com.google.android.gms.ads.interstitial.InterstitialAd     // Catch: java.lang.Throwable -> L36
            if (r4 != 0) goto L38
            boolean r4 = r2 instanceof com.google.android.gms.ads.rewarded.RewardedAd     // Catch: java.lang.Throwable -> L36
            if (r4 != 0) goto L38
            boolean r4 = r2 instanceof com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd     // Catch: java.lang.Throwable -> L36
            if (r4 == 0) goto L3b
            goto L38
        L36:
            r6 = move-exception
            goto La7
        L38:
            r1.remove(r6)     // Catch: java.lang.Throwable -> L36
        L3b:
            java.lang.String r1 = zzl(r2)     // Catch: java.lang.Throwable -> L36
            r5.zzj(r1)     // Catch: java.lang.Throwable -> L36
            boolean r1 = r2 instanceof com.google.android.gms.ads.appopen.AppOpenAd     // Catch: java.lang.Throwable -> L36
            if (r1 == 0) goto L4d
            com.google.android.gms.ads.appopen.AppOpenAd r2 = (com.google.android.gms.ads.appopen.AppOpenAd) r2     // Catch: java.lang.Throwable -> L36
            r2.show(r0)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r5)
            return
        L4d:
            boolean r1 = r2 instanceof com.google.android.gms.ads.interstitial.InterstitialAd     // Catch: java.lang.Throwable -> L36
            if (r1 == 0) goto L58
            com.google.android.gms.ads.interstitial.InterstitialAd r2 = (com.google.android.gms.ads.interstitial.InterstitialAd) r2     // Catch: java.lang.Throwable -> L36
            r2.show(r0)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r5)
            return
        L58:
            boolean r1 = r2 instanceof com.google.android.gms.ads.rewarded.RewardedAd     // Catch: java.lang.Throwable -> L36
            if (r1 == 0) goto L65
            com.google.android.gms.ads.rewarded.RewardedAd r2 = (com.google.android.gms.ads.rewarded.RewardedAd) r2     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.internal.ads.zzeey r6 = com.google.android.gms.internal.ads.zzeey.zza     // Catch: java.lang.Throwable -> L36
            r2.show(r0, r6)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r5)
            return
        L65:
            boolean r1 = r2 instanceof com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd     // Catch: java.lang.Throwable -> L36
            if (r1 == 0) goto L72
            com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd r2 = (com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd) r2     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.internal.ads.zzeew r6 = com.google.android.gms.internal.ads.zzeew.zza     // Catch: java.lang.Throwable -> L36
            r2.show(r0, r6)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r5)
            return
        L72:
            com.google.android.gms.internal.ads.zzbjp r0 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch: java.lang.Throwable -> L36
            java.lang.Object r0 = r0.zzd(r3)     // Catch: java.lang.Throwable -> L36
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L36
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto La5
            boolean r0 = r2 instanceof com.google.android.gms.ads.AdView     // Catch: java.lang.Throwable -> L36
            if (r0 != 0) goto L8a
            boolean r0 = r2 instanceof com.google.android.gms.ads.nativead.NativeAd     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto La5
        L8a:
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Throwable -> L36
            r0.<init>()     // Catch: java.lang.Throwable -> L36
            android.content.Context r1 = r5.zzk()     // Catch: java.lang.Throwable -> L36
            java.lang.String r2 = "com.google.android.gms.ads.OutOfContextTestingActivity"
            r0.setClassName(r1, r2)     // Catch: java.lang.Throwable -> L36
            java.lang.String r2 = "adUnit"
            r0.putExtra(r2, r6)     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.ads.internal.zzt.zzc()     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.ads.internal.util.zzs.zzY(r1, r0)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r5)
            return
        La5:
            monitor-exit(r5)
            return
        La7:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L36
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeez.zzc(java.lang.String):void");
    }

    public final synchronized void zzd(String str, Object obj) {
        this.zza.put(str, obj);
        zzf(zzl(obj));
    }

    @Override // com.google.android.gms.ads.internal.client.zzdt
    public final void zze(String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        ViewGroup viewGroup = (ViewGroup) ObjectWrapper.unwrap(iObjectWrapper2);
        if (context == null || viewGroup == null) {
            return;
        }
        Map map = this.zza;
        Object obj = map.get(str);
        if (obj != null) {
            map.remove(str);
        }
        if (obj instanceof AdView) {
            zzefb.zza(context, viewGroup, (AdView) obj);
        } else if (obj instanceof NativeAd) {
            zzefb.zzb(context, viewGroup, (NativeAd) obj);
        }
    }

    public final /* synthetic */ zzeen zzh() {
        return this.zzd;
    }
}
