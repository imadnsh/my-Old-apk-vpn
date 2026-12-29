package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ڽ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4217 implements InterfaceC4300 {

    /* renamed from: ﾒ */
    public final Context f32183;

    public C4217(Context context) {
        this.f32183 = context;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4300
    public final String getName() {
        return StringFog.decrypt("jqbI/WPAUxKNr/P5e9pTEg==\n", "7MOgnBWpPGA=\n");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0127 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b4 A[Catch: Exception -> 0x01e7, TryCatch #3 {Exception -> 0x01e7, blocks: (B:54:0x018c, B:56:0x01b4, B:57:0x01c5, B:59:0x01d2, B:60:0x01e2), top: B:53:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d2 A[Catch: Exception -> 0x01e7, TryCatch #3 {Exception -> 0x01e7, blocks: (B:54:0x018c, B:56:0x01b4, B:57:0x01c5, B:59:0x01d2, B:60:0x01e2), top: B:53:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0156 A[Catch: Exception -> 0x015f, TRY_LEAVE, TryCatch #0 {Exception -> 0x015f, blocks: (B:39:0x0140, B:67:0x0156), top: B:38:0x0140 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e9  */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4300
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ironsource.adqualitysdk.sdk.p016i.C4612 mo20699() {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C4217.mo20699():com.ironsource.adqualitysdk.sdk.i.Ị");
    }

    /* renamed from: ﾒ */
    public static double m20698(CopyOnWriteArrayList copyOnWriteArrayList) {
        if (copyOnWriteArrayList.size() < 2) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        double d = 0.0d;
        for (int i = 0; i <= 2; i++) {
            double d2 = 0.0d;
            while (copyOnWriteArrayList.iterator().hasNext()) {
                d2 += ((float[]) r6.next())[i];
            }
            double size = d2 / copyOnWriteArrayList.size();
            double d3 = 0.0d;
            while (copyOnWriteArrayList.iterator().hasNext()) {
                double d4 = ((float[]) r6.next())[i] - size;
                d3 += d4 * d4;
            }
            d += d3 / copyOnWriteArrayList.size();
        }
        return d / 3.0d;
    }
}
