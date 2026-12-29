package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfzh implements zzfyf {
    private static final zzfzh zza = new zzfzh();
    private static final Handler zzb = new Handler(Looper.getMainLooper());
    private static Handler zzc = null;
    private static final Runnable zzk = new zzfzd();
    private static final Runnable zzl = new zzfze();
    private int zze;
    private long zzj;
    private final List zzd = new ArrayList();
    private final List zzf = new ArrayList();
    private final zzfza zzh = new zzfza();
    private final zzfyh zzg = new zzfyh();
    private final zzfzb zzi = new zzfzb(new zzfzk());

    public static zzfzh zzb() {
        return zza;
    }

    private static final void zzk() {
        Handler handler = zzc;
        if (handler != null) {
            handler.removeCallbacks(zzl);
            zzc = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfyf
    public final void zza(View view, zzfyg zzfygVar, JSONObject jSONObject, boolean z) {
        zzfza zzfzaVar;
        int zzl2;
        boolean z2;
        int i;
        if (zzfyy.zza(view) != null || (zzl2 = (zzfzaVar = this.zzh).zzl(view)) == 3) {
            return;
        }
        JSONObject zza2 = zzfygVar.zza(view);
        zzfyt.zze(jSONObject, zza2);
        String zzg = zzfzaVar.zzg(view);
        if (zzg != null) {
            zzfyt.zzd(zza2, zzg);
            try {
                zza2.put("hasWindowFocus", Boolean.valueOf(this.zzh.zzj(view)));
            } catch (JSONException e) {
                zzfyu.zza("Error with setting has window focus", e);
            }
            boolean zzk2 = this.zzh.zzk(zzg);
            Object valueOf = Boolean.valueOf(zzk2);
            if (zzk2) {
                try {
                    zza2.put("isPipActive", valueOf);
                } catch (JSONException e2) {
                    zzfyu.zza("Error with setting is picture-in-picture active", e2);
                }
            }
            this.zzh.zzf();
        } else {
            zzfyz zzi = zzfzaVar.zzi(view);
            if (zzi != null) {
                zzfxu zzb2 = zzi.zzb();
                JSONArray jSONArray = new JSONArray();
                ArrayList zzc2 = zzi.zzc();
                int size = zzc2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    jSONArray.put((String) zzc2.get(i2));
                }
                try {
                    zza2.put("isFriendlyObstructionFor", jSONArray);
                    zza2.put("friendlyObstructionClass", zzb2.zzb());
                    zza2.put("friendlyObstructionPurpose", zzb2.zzc());
                    zza2.put("friendlyObstructionReason", zzb2.zzd());
                } catch (JSONException e3) {
                    zzfyu.zza("Error with setting friendly obstruction", e3);
                }
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z3 = z || z2;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (zzl2 == 1) {
                    HashMap hashMap = new HashMap();
                    for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                        View childAt = viewGroup.getChildAt(i3);
                        ArrayList arrayList = (ArrayList) hashMap.get(Float.valueOf(childAt.getZ()));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            hashMap.put(Float.valueOf(childAt.getZ()), arrayList);
                        }
                        arrayList.add(childAt);
                    }
                    ArrayList arrayList2 = new ArrayList(hashMap.keySet());
                    Collections.sort(arrayList2);
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        ArrayList arrayList3 = (ArrayList) hashMap.get((Float) arrayList2.get(i4));
                        int size3 = arrayList3.size();
                        int i5 = 0;
                        while (true) {
                            i = i4 + 1;
                            if (i5 < size3) {
                                zza((View) arrayList3.get(i5), zzfygVar, zza2, z3);
                                i5++;
                            }
                        }
                        i4 = i;
                    }
                } else {
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        zza(viewGroup.getChildAt(i6), zzfygVar, zza2, z3);
                    }
                }
            }
        }
        this.zze++;
    }

    public final void zzc() {
        if (zzc == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            zzc = handler;
            handler.post(zzk);
            zzc.postDelayed(zzl, 200L);
        }
    }

    public final void zzd() {
        zzk();
        this.zzd.clear();
        zzb.post(new zzfzc(this));
    }

    public final void zze() {
        zzk();
    }

    public final /* synthetic */ void zzf() {
        zzfzh zzfzhVar;
        this.zze = 0;
        this.zzf.clear();
        for (zzfwk zzfwkVar : zzfxr.zza().zzf()) {
        }
        this.zzj = System.nanoTime();
        zzfza zzfzaVar = this.zzh;
        zzfzaVar.zzd();
        zzfyh zzfyhVar = this.zzg;
        long nanoTime = System.nanoTime();
        zzfyg zza2 = zzfyhVar.zza();
        if (zzfzaVar.zzb().size() > 0) {
            Iterator it = zzfzaVar.zzb().iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                JSONObject zza3 = zza2.zza(null);
                View zzh = zzfzaVar.zzh(str);
                zzfyg zzb2 = zzfyhVar.zzb();
                String zzc2 = zzfzaVar.zzc(str);
                if (zzc2 != null) {
                    JSONObject zza4 = zzb2.zza(zzh);
                    zzfyt.zzd(zza4, str);
                    try {
                        zza4.put("notVisibleReason", zzc2);
                    } catch (JSONException e) {
                        zzfyu.zza("Error with setting not visible reason", e);
                    }
                    zzfyt.zze(zza3, zza4);
                }
                zzfyt.zzf(zza3);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                this.zzi.zzb(zza3, hashSet, nanoTime);
            }
        }
        zzfza zzfzaVar2 = this.zzh;
        if (zzfzaVar2.zza().size() > 0) {
            JSONObject zza5 = zza2.zza(null);
            zzfzhVar = this;
            zza2.zzb(null, zza5, zzfzhVar, true, false);
            zzfyt.zzf(zza5);
            zzfzhVar.zzi.zza(zza5, zzfzaVar2.zza(), nanoTime);
        } else {
            zzfzhVar = this;
            zzfzhVar.zzi.zzc();
        }
        zzfzaVar2.zze();
        long nanoTime2 = System.nanoTime() - zzfzhVar.zzj;
        List<zzfzg> list = zzfzhVar.zzd;
        if (list.size() > 0) {
            for (zzfzg zzfzgVar : list) {
                TimeUnit.NANOSECONDS.toMillis(nanoTime2);
                zzfzgVar.zzb();
                if (zzfzgVar instanceof zzfzf) {
                    ((zzfzf) zzfzgVar).zza();
                }
            }
        }
        zzfyb.zza().zzc();
    }

    public final /* synthetic */ zzfzb zzh() {
        return this.zzi;
    }
}
