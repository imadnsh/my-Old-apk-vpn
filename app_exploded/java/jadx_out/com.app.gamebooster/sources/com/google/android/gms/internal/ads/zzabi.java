package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import com.ironsource.C5125m3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzabi extends zzabo implements zznj {
    public static final /* synthetic */ int zzb = 0;
    private static final zzhav zzc = zzhav.zzc(zzaar.zza);
    public final Context zza;
    private zzaaw zzd;
    private zzaaw zze;
    private volatile Thread zzf;
    private zzacx zzg;
    private zzd zzh;
    private Boolean zzi;
    private final zzaad zzj;

    public zzabi(Context context) {
        zzaad zzaadVar = new zzaad(10000, C5125m3.f35732g, C5125m3.f35732g, 0.7f);
        zzaaw zzaawVar = zzaaw.zzJ;
        byte[] bArr = null;
        this.zza = context != null ? context.getApplicationContext() : null;
        this.zzj = zzaadVar;
        if (zzaawVar == null) {
            zzaav zzaavVar = new zzaav(zzaawVar, bArr);
            zzaavVar.zzx((zzbl) zzaawVar);
            zzaawVar = new zzaaw(zzaavVar, bArr);
        }
        this.zzd = zzaawVar;
        this.zze = zzaawVar;
        this.zzh = zzd.zza;
        if (zzaawVar.zzU && context == null) {
            zzeh.zzc("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    private static void zzA(zzabn zzabnVar, zzaaw zzaawVar, zzabj[] zzabjVarArr) {
        for (int i = 0; i < 2; i++) {
            int zza = zzabnVar.zza(i);
            if (zzaawVar.zza(i) || zzaawVar.zzI.contains(Integer.valueOf(zza))) {
                zzabjVarArr[i] = null;
            }
        }
    }

    private static Pair zzB(zzabj[] zzabjVarArr, int i) {
        for (int i2 = 0; i2 < 2; i2++) {
            zzabj zzabjVar = zzabjVarArr[i2];
            if (zzabjVar != null && zzabjVar.zza.zzc == i) {
                return Pair.create(zzabjVar, Integer.valueOf(i2));
            }
        }
        return null;
    }

    private static final Pair zzC(int i, zzabn zzabnVar, int[][][] iArr, zzaaz zzaazVar, Comparator comparator) {
        RandomAccess randomAccess;
        zzabn zzabnVar2 = zzabnVar;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < 2) {
            if (i == zzabnVar2.zza(i2)) {
                zzzx zzb2 = zzabnVar2.zzb(i2);
                for (int i3 = 0; i3 < zzb2.zzb; i3++) {
                    zzbg zza = zzb2.zza(i3);
                    List zza2 = zzaazVar.zza(i2, zza, iArr[i2][i3]);
                    int i4 = zza.zza;
                    boolean[] zArr = new boolean[i4];
                    int i5 = 0;
                    while (i5 < i4) {
                        int i6 = i5 + 1;
                        zzaba zzabaVar = (zzaba) zza2.get(i5);
                        int zza3 = zzabaVar.zza();
                        if (!zArr[i5] && zza3 != 0) {
                            if (zza3 == 1) {
                                randomAccess = zzgzb.zzj(zzabaVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(zzabaVar);
                                for (int i7 = i6; i7 < i4; i7++) {
                                    zzaba zzabaVar2 = (zzaba) zza2.get(i7);
                                    if (zzabaVar2.zza() == 2 && zzabaVar.zzc(zzabaVar2)) {
                                        arrayList2.add(zzabaVar2);
                                        zArr[i7] = true;
                                    }
                                }
                                randomAccess = arrayList2;
                            }
                            arrayList.add(randomAccess);
                        }
                        i5 = i6;
                    }
                }
            }
            i2++;
            zzabnVar2 = zzabnVar;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i8 = 0; i8 < list.size(); i8++) {
            iArr2[i8] = ((zzaba) list.get(i8)).zzc;
        }
        zzaba zzabaVar3 = (zzaba) list.get(0);
        return Pair.create(new zzabj(zzabaVar3.zzb, iArr2, 0), Integer.valueOf(zzabaVar3.zza));
    }

    public static String zzk(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C1848C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    public static int zzl(zzv zzvVar, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(zzvVar.zzd)) {
            return 4;
        }
        String zzk = zzk(str);
        String zzk2 = zzk(zzvVar.zzd);
        if (zzk2 == null || zzk == null) {
            return (z && zzk2 == null) ? 1 : 0;
        }
        if (zzk2.startsWith(zzk) || zzk.startsWith(zzk2)) {
            return 3;
        }
        String str2 = zzfq.zza;
        return zzk2.split("-", 2)[0].equals(zzk.split("-", 2)[0]) ? 2 : 0;
    }

    public static /* synthetic */ int zzo(int i, int i2) {
        if (i == 0 || i != i2) {
            return Integer.bitCount(i & i2);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        r1 = r1 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ int zzp(com.google.android.gms.internal.ads.zzv r5, com.google.android.gms.internal.ads.zzgzb r6) {
        /*
            r0 = 0
            r1 = r0
        L2:
            int r2 = r6.size()
            if (r1 >= r2) goto L2a
            r2 = r0
        L9:
            java.util.List r3 = r5.zzc
            int r4 = r3.size()
            if (r2 >= r4) goto L27
            java.lang.Object r3 = r3.get(r2)
            com.google.android.gms.internal.ads.zzx r3 = (com.google.android.gms.internal.ads.zzx) r3
            java.lang.String r3 = r3.zzb
            java.lang.Object r4 = r6.get(r1)
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L24
            return r1
        L24:
            int r2 = r2 + 1
            goto L9
        L27:
            int r1 = r1 + 1
            goto L2
        L2a:
            r5 = 2147483647(0x7fffffff, float:NaN)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzabi.zzp(com.google.android.gms.internal.ads.zzv, com.google.android.gms.internal.ads.zzgzb):int");
    }

    public static final zzabj zzr(int i, zzzx zzzxVar, int[][] iArr, zzaaw zzaawVar) throws zzjr {
        int i2 = zzaawVar.zzw.zzb;
        int i3 = 0;
        zzbg zzbgVar = null;
        zzaau zzaauVar = null;
        for (int i4 = 0; i4 < zzzxVar.zzb; i4++) {
            zzbg zza = zzzxVar.zza(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < zza.zza; i5++) {
                if (zznk.zzad(iArr2[i5], zzaawVar.zzV)) {
                    zzaau zzaauVar2 = new zzaau(zza.zza(i5), iArr2[i5]);
                    if (zzaauVar == null || zzaauVar2.compareTo(zzaauVar) > 0) {
                        zzbgVar = zza;
                        i3 = i5;
                        zzaauVar = zzaauVar2;
                    }
                }
            }
        }
        if (zzbgVar == null) {
            return null;
        }
        return new zzabj(zzbgVar, new int[]{i3}, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzw, reason: merged with bridge method [inline-methods] */
    public final void zzm() {
        zzacx zzacxVar;
        if (!this.zze.zzU || Build.VERSION.SDK_INT < 32 || (zzacxVar = this.zzg) == null || !zzacxVar.zzb()) {
            return;
        }
        zzu(null);
    }

    private static void zzx(zzabn zzabnVar, zzbl zzblVar, zzabj[] zzabjVarArr) {
        HashMap hashMap = new HashMap();
        for (int i = 0; i < 2; i++) {
            zzy(zzabnVar.zzb(i), zzblVar, hashMap);
        }
        zzy(zzabnVar.zze(), zzblVar, hashMap);
        for (int i2 = 0; i2 < 2; i2++) {
            if (((zzbh) hashMap.get(Integer.valueOf(zzabnVar.zza(i2)))) != null) {
                throw null;
            }
        }
    }

    private static void zzy(zzzx zzzxVar, zzbl zzblVar, Map map) {
        for (int i = 0; i < zzzxVar.zzb; i++) {
            if (((zzbh) zzblVar.zzH.get(zzzxVar.zza(i))) != null) {
                throw null;
            }
        }
    }

    private static void zzz(zzabn zzabnVar, zzaaw zzaawVar, zzabj[] zzabjVarArr) {
        for (int i = 0; i < 2; i++) {
            zzzx zzb2 = zzabnVar.zzb(i);
            if (zzaawVar.zzb(i, zzb2)) {
                if (zzaawVar.zzc(i, zzb2) != null) {
                    throw null;
                }
                zzabjVarArr[i] = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zznj
    public final void zza(zzni zzniVar) {
        boolean z = this.zze.zzY;
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final void zzb(zzabq zzabqVar, zzaca zzacaVar) {
        super.zzb(zzabqVar, zzacaVar);
        this.zze = this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final void zzc(zzbl zzblVar) {
        if (zzblVar == null) {
            return;
        }
        if (zzblVar instanceof zzaaw) {
            this.zze = (zzaaw) zzblVar;
            return;
        }
        byte[] bArr = null;
        zzaav zzaavVar = new zzaav(this.zze, bArr);
        zzaavVar.zzx(zzblVar);
        this.zze = new zzaaw(zzaavVar, bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final void zzd() {
        zzacx zzacxVar;
        if (this.zzf != null) {
            zzgvz.zzi(Thread.currentThread().equals(this.zzf), "DefaultTrackSelector is accessed on the wrong thread.");
        }
        if (Build.VERSION.SDK_INT >= 32 && (zzacxVar = this.zzg) != null) {
            zzacxVar.zzg();
            this.zzg = null;
        }
        super.zzd();
    }

    public final zzaaw zze() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final void zzg(zzd zzdVar) {
        if (this.zzh.equals(zzdVar)) {
            return;
        }
        this.zzh = zzdVar;
        zzm();
    }

    public final void zzh(zzaav zzaavVar) {
        zzaaw zzaawVar = new zzaaw(zzaavVar, null);
        boolean equals = this.zzd.equals(zzaawVar);
        this.zzd = zzaawVar;
        if (equals) {
            return;
        }
        if (zzaawVar.zzU && this.zza == null) {
            zzeh.zzc("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        zzu(zzaawVar);
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final zznj zzi() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzabo
    public final Pair zzj(zzabn zzabnVar, int[][][] iArr, final int[] iArr2, zzxt zzxtVar, zzbf zzbfVar) throws zzjr {
        final String str;
        int i;
        int[] iArr3;
        int length;
        int i2;
        final String str2;
        Context context;
        CaptioningManager captioningManager;
        Locale locale;
        final Point point;
        Pair pair;
        Context context2;
        final boolean z;
        Context context3;
        this.zzf = Thread.currentThread();
        if (this.zzi == null && (context3 = this.zza) != null) {
            this.zzi = Boolean.valueOf(zzfq.zzR(context3));
        }
        if (this.zze.zzU && Build.VERSION.SDK_INT >= 32 && this.zzg == null) {
            this.zzg = new zzacx(this.zza, new Runnable() { // from class: com.google.android.gms.internal.ads.zzaas
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzabi.this.zzm();
                }
            }, this.zzi);
        }
        zzabj[] zzabjVarArr = new zzabj[2];
        zzx(zzabnVar, this.zze, zzabjVarArr);
        zzz(zzabnVar, this.zze, zzabjVarArr);
        zzA(zzabnVar, this.zze, zzabjVarArr);
        final zzaaw zzaawVar = this.zze;
        Pair zzB = zzB(zzabjVarArr, 1);
        if (zzB == null) {
            int i3 = 0;
            while (true) {
                if (i3 >= 2) {
                    z = false;
                    break;
                }
                if (zzabnVar.zza(i3) == 2 && zzabnVar.zzb(i3).zzb > 0) {
                    z = true;
                    break;
                }
                i3++;
            }
            zzB = zzC(1, zzabnVar, iArr, new zzaaz() { // from class: com.google.android.gms.internal.ads.zzaan
                @Override // com.google.android.gms.internal.ads.zzaaz
                public final /* synthetic */ List zza(int i4, zzbg zzbgVar, int[] iArr4) {
                    final zzabi zzabiVar = zzabi.this;
                    final zzaaw zzaawVar2 = zzaawVar;
                    zzgwa zzgwaVar = new zzgwa() { // from class: com.google.android.gms.internal.ads.zzaaq
                        @Override // com.google.android.gms.internal.ads.zzgwa
                        public final /* synthetic */ boolean zza(Object obj) {
                            return zzabi.this.zzn(zzaawVar2, (zzv) obj);
                        }
                    };
                    int i5 = iArr2[i4];
                    int i6 = zzgzb.zzd;
                    zzgyy zzgyyVar = new zzgyy();
                    for (int i7 = 0; i7 < zzbgVar.zza; i7++) {
                        zzgyyVar.zzf(new zzaah(i4, zzbgVar, i7, zzaawVar2, iArr4[i7], z, zzgwaVar, i5));
                    }
                    return zzgyyVar.zzi();
                }
            }, zzaai.zza);
            if (zzB != null) {
                zzabjVarArr[((Integer) zzB.second).intValue()] = (zzabj) zzB.first;
            }
        }
        if (zzB == null) {
            str = null;
        } else {
            Object obj = zzB.first;
            str = ((zzabj) obj).zza.zza(((zzabj) obj).zzb[0]).zzd;
        }
        Pair zzB2 = zzB(zzabjVarArr, 2);
        Pair zzB3 = zzB(zzabjVarArr, 4);
        if (zzB2 == null && zzB3 == null) {
            int i4 = zzaawVar.zzw.zzb;
            if (!zzaawVar.zzk || (context2 = this.zza) == null) {
                i = 0;
                point = null;
            } else {
                String str3 = zzfq.zza;
                DisplayManager displayManager = (DisplayManager) context2.getSystemService("display");
                Display display = displayManager != null ? displayManager.getDisplay(0) : null;
                if (display == null) {
                    WindowManager windowManager = (WindowManager) context2.getSystemService("window");
                    windowManager.getClass();
                    display = windowManager.getDefaultDisplay();
                }
                if (display.getDisplayId() == 0 && zzfq.zzR(context2)) {
                    String zzW = Build.VERSION.SDK_INT < 28 ? zzfq.zzW("sys.display-size") : zzfq.zzW("vendor.display-size");
                    if (TextUtils.isEmpty(zzW)) {
                        i = 0;
                    } else {
                        try {
                            i = 0;
                            try {
                                String[] split = zzW.trim().split("x", -1);
                                if (split.length == 2) {
                                    int parseInt = Integer.parseInt(split[0]);
                                    int parseInt2 = Integer.parseInt(split[1]);
                                    if (parseInt > 0 && parseInt2 > 0) {
                                        point = new Point(parseInt, parseInt2);
                                    }
                                }
                            } catch (NumberFormatException unused) {
                            }
                        } catch (NumberFormatException unused2) {
                            i = 0;
                        }
                        zzeh.zze("Util", "Invalid display size: ".concat(String.valueOf(zzW)));
                    }
                    if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context2.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                        point = new Point(3840, 2160);
                    }
                } else {
                    i = 0;
                }
                point = new Point();
                Display.Mode mode = display.getMode();
                point.x = mode.getPhysicalWidth();
                point.y = mode.getPhysicalHeight();
            }
            Pair zzC = zzC(2, zzabnVar, iArr, new zzaaz() { // from class: com.google.android.gms.internal.ads.zzaam
                /* JADX WARN: Removed duplicated region for block: B:44:0x0057  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x0063  */
                @Override // com.google.android.gms.internal.ads.zzaaz
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final /* synthetic */ java.util.List zza(int r18, com.google.android.gms.internal.ads.zzbg r19, int[] r20) {
                    /*
                        Method dump skipped, instructions count: 207
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaam.zza(int, com.google.android.gms.internal.ads.zzbg, int[]):java.util.List");
                }
            }, zzaal.zza);
            if (zzC == null) {
                int i5 = zzaawVar.zzw.zzb;
                pair = zzC(4, zzabnVar, iArr, new zzaaz() { // from class: com.google.android.gms.internal.ads.zzaap
                    @Override // com.google.android.gms.internal.ads.zzaaz
                    public final /* synthetic */ List zza(int i6, zzbg zzbgVar, int[] iArr4) {
                        int i7 = zzabi.zzb;
                        int i8 = zzgzb.zzd;
                        zzgyy zzgyyVar = new zzgyy();
                        for (int i9 = 0; i9 < zzbgVar.zza; i9++) {
                            zzgyyVar.zzf(new zzaat(i6, zzbgVar, i9, zzaaw.this, iArr4[i9]));
                        }
                        return zzgyyVar.zzi();
                    }
                }, zzaaj.zza);
            } else {
                pair = null;
            }
            if (pair != null) {
                zzabjVarArr[((Integer) pair.second).intValue()] = (zzabj) pair.first;
            } else if (zzC != null) {
                zzabjVarArr[((Integer) zzC.second).intValue()] = (zzabj) zzC.first;
            }
        } else {
            i = 0;
        }
        if (zzB(zzabjVarArr, 3) == null) {
            int i6 = zzaawVar.zzw.zzb;
            if (!zzaawVar.zzB || (context = this.zza) == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                str2 = null;
            } else {
                String str4 = zzfq.zza;
                str2 = locale.toLanguageTag();
            }
            Pair zzC2 = zzC(3, zzabnVar, iArr, new zzaaz() { // from class: com.google.android.gms.internal.ads.zzaao
                @Override // com.google.android.gms.internal.ads.zzaaz
                public final /* synthetic */ List zza(int i7, zzbg zzbgVar, int[] iArr4) {
                    int i8 = zzabi.zzb;
                    int i9 = zzgzb.zzd;
                    zzgyy zzgyyVar = new zzgyy();
                    for (int i10 = 0; i10 < zzbgVar.zza; i10++) {
                        zzgyyVar.zzf(new zzaay(i7, zzbgVar, i10, zzaaw.this, iArr4[i10], str, str2));
                    }
                    return zzgyyVar.zzi();
                }
            }, zzaak.zza);
            if (zzC2 != null) {
                zzabjVarArr[((Integer) zzC2.second).intValue()] = (zzabj) zzC2.first;
            }
        }
        int i7 = zzaawVar.zzw.zzb;
        zzgzk zzgzkVar = new zzgzk();
        for (int i8 = i; i8 < 2; i8++) {
            zzabj zzabjVar = zzabjVarArr[i8];
            if (zzabjVar != null && !zzaawVar.zza(i8)) {
                zzgzl zzgzlVar = zzaawVar.zzI;
                zzbg zzbgVar = zzabjVar.zza;
                if (!zzgzlVar.contains(Integer.valueOf(zzbgVar.zzc))) {
                    zzgzkVar.zzf(zzbgVar.zzb);
                    int i9 = i;
                    while (true) {
                        int[] iArr4 = zzabjVar.zzb;
                        if (i9 < iArr4.length) {
                            String str5 = zzbgVar.zza(iArr4[i9]).zzn;
                            if (str5 != null) {
                                zzgzkVar.zzf(str5);
                            }
                            i9++;
                        }
                    }
                }
            }
        }
        zzgzl zzh = zzgzkVar.zzh();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = i; i10 < 2; i10++) {
            if (zzabnVar.zza(i10) == 5) {
                zzzx zzb2 = zzabnVar.zzb(i10);
                for (int i11 = i; i11 < zzb2.zzb; i11++) {
                    zzbg zza = zzb2.zza(i11);
                    arrayList.add(zza);
                    int[] iArr5 = (int[]) iArr[i10][i11].clone();
                    for (int i12 = i; i12 < iArr5.length; i12++) {
                        String str6 = zza.zza(i12).zzn;
                        if (str6 != null && !zzh.contains(str6)) {
                            iArr5[i12] = 128;
                        }
                    }
                    arrayList2.add(iArr5);
                }
            }
        }
        int i13 = 128;
        zzbg[] zzbgVarArr = new zzbg[arrayList.size()];
        zzfq.zzc(arrayList, zzbgVarArr);
        zzzx zzzxVar = new zzzx(zzbgVarArr);
        int[][] iArr6 = new int[arrayList2.size()][];
        zzfq.zzc(arrayList2, iArr6);
        int i14 = i;
        while (i14 < 2) {
            if (zzabnVar.zza(i14) == 5) {
                zzabj zzr = zzr(5, zzzxVar, iArr6, zzaawVar);
                zzabjVarArr[i14] = zzr;
                if (zzr == null) {
                    break;
                }
                i2 = i13;
                Arrays.fill(iArr6[zzzxVar.zzb(zzr.zza)], i2);
            } else {
                i2 = i13;
            }
            i14++;
            i13 = i2;
        }
        for (int i15 = i; i15 < 2; i15++) {
            int zza2 = zzabnVar.zza(i15);
            if (zza2 != 2 && zza2 != 1) {
                if (zza2 != 3 && zza2 != 4 && zza2 != 5 && zzabjVarArr[i15] == null) {
                    zzabjVarArr[i15] = zzr(zza2, zzabnVar.zzb(i15), iArr[i15], zzaawVar);
                }
            }
        }
        zzx(zzabnVar, this.zze, zzabjVarArr);
        zzz(zzabnVar, this.zze, zzabjVarArr);
        zzA(zzabnVar, this.zze, zzabjVarArr);
        zzaad zzaadVar = this.zzj;
        zzaca zzv = zzv();
        zzgzb zzd = zzaae.zzd(zzabjVarArr);
        zzabk[] zzabkVarArr = new zzabk[2];
        for (int i16 = i; i16 < 2; i16++) {
            zzabj zzabjVar2 = zzabjVarArr[i16];
            if (zzabjVar2 != null && (length = (iArr3 = zzabjVar2.zzb).length) != 0) {
                zzabkVarArr[i16] = length == 1 ? new zzabl(zzabjVar2.zza, iArr3[i], 0, 0, null) : zzaadVar.zza(zzabjVar2.zza, iArr3, 0, zzv, (zzgzb) zzd.get(i16));
            }
        }
        zznl[] zznlVarArr = new zznl[2];
        for (int i17 = i; i17 < 2; i17++) {
            zznlVarArr[i17] = (this.zze.zza(i17) || this.zze.zzI.contains(Integer.valueOf(zzabnVar.zza(i17))) || (zzabnVar.zza(i17) != -2 && zzabkVarArr[i17] == null)) ? null : zznl.zza;
        }
        zzaaw zzaawVar2 = this.zze;
        boolean z2 = zzaawVar2.zzW;
        int i18 = zzaawVar2.zzw.zzb;
        return Pair.create(zznlVarArr, zzabkVarArr);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final /* synthetic */ boolean zzn(zzaaw zzaawVar, zzv zzvVar) {
        Boolean bool;
        zzacx zzacxVar;
        zzacx zzacxVar2;
        if (!zzaawVar.zzU || ((bool = this.zzi) != null && bool.booleanValue())) {
            return true;
        }
        int i = zzvVar.zzI;
        char c = 65535;
        if (i != -1 && i > 2) {
            String str = zzvVar.zzp;
            if (str != null) {
                switch (str.hashCode()) {
                    case -2123537834:
                        if (str.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                            c = 2;
                            break;
                        }
                        break;
                    case 187078296:
                        if (str.equals(MimeTypes.AUDIO_AC3)) {
                            c = 0;
                            break;
                        }
                        break;
                    case 187078297:
                        if (str.equals(MimeTypes.AUDIO_AC4)) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1504578661:
                        if (str.equals(MimeTypes.AUDIO_E_AC3)) {
                            c = 1;
                            break;
                        }
                        break;
                }
                if ((c == 0 || c == 1 || c == 2 || c == 3) && (Build.VERSION.SDK_INT < 32 || (zzacxVar2 = this.zzg) == null || !zzacxVar2.zzb())) {
                    return true;
                }
            }
            return Build.VERSION.SDK_INT >= 32 && (zzacxVar = this.zzg) != null && zzacxVar.zzb() && zzacxVar.zzc() && this.zzg.zzd() && this.zzg.zze(this.zzh, zzvVar);
        }
        return true;
    }
}
