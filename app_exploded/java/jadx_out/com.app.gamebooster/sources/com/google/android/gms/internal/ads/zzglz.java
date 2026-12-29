package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.MotionEvent;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzglz extends zzglw {
    private final Map zza;
    private final zzgko zzb;
    private final DisplayMetrics zzc;

    public zzglz(zzayj zzayjVar, zzgko zzgkoVar, Map map, DisplayMetrics displayMetrics, zzgsw zzgswVar) {
        super("c0TU4lHC6C/bYaxtEE8QAGFBQIOX7tyE0z3SjGdPT1bW1Qfj9M5EcfzuP8CVO/cl", "GjUHf8W4qgMpLi/PmWNPmz4KkSyD9W0awPw3Lg5XxT0=", zzayjVar, zzgkoVar, zzgswVar.zza(123));
        this.zzb = zzgkoVar;
        this.zza = map;
        this.zzc = displayMetrics;
    }

    private static long zzb(double d, DisplayMetrics displayMetrics) {
        return Math.round(d / displayMetrics.density);
    }

    private static boolean zzc(DisplayMetrics displayMetrics) {
        return (displayMetrics == null || displayMetrics.density == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        int i;
        char c;
        Map map = this.zza;
        MotionEvent motionEvent = (MotionEvent) map.get("nv");
        try {
            DisplayMetrics displayMetrics = this.zzc;
            Object[] objArr = (Object[]) method.invoke("", motionEvent, displayMetrics);
            if (objArr == null) {
                throw null;
            }
            zzazg zza = zzazh.zza();
            Object obj = objArr[0];
            if (obj != null && objArr[1] != null) {
                zza.zza(((Long) obj).longValue());
                zza.zzb(((Long) objArr[1]).longValue());
            }
            Object obj2 = objArr[2];
            if (obj2 != null) {
                zza.zzi(((Long) obj2).longValue());
            }
            Object obj3 = objArr[3];
            if (obj3 != null) {
                zza.zzf(((Long) obj3).longValue());
            }
            Object obj4 = objArr[4];
            if (obj4 != null) {
                zza.zzc(((Long) obj4).longValue());
            }
            Object obj5 = objArr[5];
            if (obj5 != null) {
                zza.zzh(((Long) obj5).longValue() != 0 ? zzazv.ENUM_TRUE : zzazv.ENUM_FALSE);
            }
            Object obj6 = objArr[6];
            if (obj6 != null) {
                i = 0;
                c = 2;
                zza.zzk(((Long) obj6).longValue());
            } else {
                i = 0;
                c = 2;
            }
            Object obj7 = objArr[7];
            if (obj7 != null) {
                zza.zzj(((Long) obj7).longValue());
            }
            Object obj8 = objArr[8];
            if (obj8 != null) {
                zza.zzl(((Long) obj8).longValue() != 0 ? zzazv.ENUM_TRUE : zzazv.ENUM_FALSE);
            }
            synchronized (zzayjVar) {
                try {
                    Method zzc = this.zzb.zzc("pDhnvyaBDukinBXEI62QosMjGrhZA5oC5BLbshq7BPBaZdUQ+Zk6vmntKPHVJRvU", "qKXwzXGF9Ij9Y7Vc/UEAIoTV3WJcIgBae3Cihs9xPIc=");
                    if (zzc == null) {
                        throw null;
                    }
                    Object[] objArr2 = (Object[]) zzc.invoke("", (MotionEvent) map.get("nv"), displayMetrics);
                    if (objArr2 == null) {
                        throw null;
                    }
                    Object obj9 = objArr2[i];
                    if (obj9 != null) {
                        zzayjVar.zzh(((Long) obj9).longValue());
                    }
                    Object obj10 = objArr2[1];
                    if (obj10 != null) {
                        zzayjVar.zzi(((Long) obj10).longValue());
                    }
                    Object obj11 = objArr2[c];
                    if (obj11 != null) {
                        zzayjVar.zzj(((Long) obj11).longValue());
                    }
                    Object obj12 = objArr2[3];
                    if (obj12 != null) {
                        zzayjVar.zzv(((Long) obj12).longValue());
                    }
                    Object obj13 = objArr2[4];
                    if (obj13 != null) {
                        zzayjVar.zzw(((Long) obj13).longValue());
                    }
                    zzgjg zzgjgVar = (zzgjg) map.get("oe");
                    if (zzgjgVar != null) {
                        long j = zzgjgVar.zza;
                        if (j > 0) {
                            zzayjVar.zzz(j);
                        }
                        long j2 = zzgjgVar.zzb;
                        if (j2 > 0) {
                            zzayjVar.zzy(j2);
                        }
                        long j3 = zzgjgVar.zzc;
                        if (j3 > 0) {
                            zzayjVar.zzx(j3);
                        }
                        long j4 = zzgjgVar.zzd;
                        if (j4 > 0) {
                            zzayjVar.zzA(j4);
                        }
                    }
                    zzgjg zzgjgVar2 = (zzgjg) map.get("oe");
                    if (zzgjgVar2 != null && zzgjgVar2.zza != 0 && zzc(displayMetrics)) {
                        double d = zzgjgVar2.zze;
                        if (displayMetrics == null) {
                            throw null;
                        }
                        zza.zzn(zzb(d, displayMetrics));
                        zza.zzo(zzb(zzgjgVar2.zzh - zzgjgVar2.zzf, displayMetrics));
                        zza.zzp(zzb(zzgjgVar2.zzi - zzgjgVar2.zzg, displayMetrics));
                        zza.zzs(zzb(zzgjgVar2.zzf, displayMetrics));
                        zza.zzt(zzb(zzgjgVar2.zzg, displayMetrics));
                        if (((MotionEvent) map.get("nv")) != null) {
                            long zzb = zzb(((zzgjgVar2.zzf - zzgjgVar2.zzh) + r8.getRawX()) - r8.getX(), displayMetrics);
                            if (zzb != 0) {
                                zza.zzq(zzb);
                            }
                            long zzb2 = zzb(((zzgjgVar2.zzg - zzgjgVar2.zzi) + r8.getRawY()) - r8.getY(), displayMetrics);
                            if (zzb2 != 0) {
                                zza.zzr(zzb2);
                            }
                        }
                    }
                    zzayjVar.zzM(zza);
                    zzgjh[] zzgjhVarArr = (zzgjh[]) map.get("ro");
                    if (zzgjhVarArr != null && zzc(displayMetrics)) {
                        for (int i2 = i; i2 <= zzgjhVarArr.length - 2; i2++) {
                            zzgjh zzgjhVar = zzgjhVarArr[i2];
                            zzazg zza2 = zzazh.zza();
                            double d2 = zzgjhVar.zza;
                            if (displayMetrics == null) {
                                throw null;
                            }
                            zza2.zza(zzb(d2, displayMetrics));
                            zza2.zzb(zzb(zzgjhVar.zzb, displayMetrics));
                            zzayjVar.zzN((zzazh) zza2.zzbu());
                        }
                    }
                } finally {
                }
            }
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        } catch (Throwable th) {
            if (motionEvent != null) {
                motionEvent.recycle();
            }
            throw th;
        }
    }
}
