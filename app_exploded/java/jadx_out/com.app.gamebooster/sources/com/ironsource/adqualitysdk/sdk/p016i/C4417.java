package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.os.Build;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᓽ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4417 implements InterfaceC4300 {

    /* renamed from: ﾒ */
    public final Context f32812;

    /* renamed from: ﾇ */
    public static final String[] f32811 = {StringFog.decrypt("yllK\n", "uT0h2JR/Zi8=\n"), StringFog.decrypt("mI5vi22vPdObig==\n", "/+EA7AHKYqA=\n"), StringFog.decrypt("3fgNz3u/3iHA+Q==\n", "rpxmkBzPtk4=\n")};

    /* renamed from: ｋ */
    public static final String[] f32810 = {StringFog.decrypt("6FpaJmQSfMM=\n", "rTcvSgVmE7E=\n"), StringFog.decrypt("49olYNNbABbx8Ao=\n", "orRBErwyZDY=\n")};

    public C4417(Context context) {
        this.f32812 = context;
    }

    /* renamed from: ﾇ */
    public static boolean m20766() {
        String lowerCase = Build.PRODUCT.toLowerCase();
        String str = Build.MODEL;
        for (String str2 : f32811) {
            if (lowerCase.contains(str2.toLowerCase())) {
                return true;
            }
        }
        for (String str3 : f32810) {
            if (str.toLowerCase().contains(str3.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4300
    public final String getName() {
        return StringFog.decrypt("0etRiGSGMyf4/1eEdok1K9rjV5U=\n", "uYoj7BPnQUI=\n");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:53|54|(1:56)|57|(4:58|59|60|61)|(16:88|89|90|91|65|(1:67)|68|69|70|(2:72|(6:77|78|80|81|82|83))|86|78|80|81|82|83)|63|64|65|(0)|68|69|70|(0)|86|78|80|81|82|83) */
    /* JADX WARN: Can't wrap try/catch for region: R(23:53|54|(1:56)|57|58|59|60|61|(16:88|89|90|91|65|(1:67)|68|69|70|(2:72|(6:77|78|80|81|82|83))|86|78|80|81|82|83)|63|64|65|(0)|68|69|70|(0)|86|78|80|81|82|83) */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0228, code lost:
    
        r2 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt("I5I=\n", "WO/nuZkEJfk=\n");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0096 A[Catch: Exception -> 0x0087, LOOP:2: B:106:0x0094->B:107:0x0096, LOOP_END, TryCatch #8 {Exception -> 0x0087, blocks: (B:24:0x0069, B:26:0x0076, B:28:0x0079, B:29:0x0086, B:107:0x0096, B:109:0x009f, B:111:0x00a7), top: B:23:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00a7 A[Catch: Exception -> 0x0087, TRY_LEAVE, TryCatch #8 {Exception -> 0x0087, blocks: (B:24:0x0069, B:26:0x0076, B:28:0x0079, B:29:0x0086, B:107:0x0096, B:109:0x009f, B:111:0x00a7), top: B:23:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ac A[Catch: Exception -> 0x01cf, TryCatch #0 {Exception -> 0x01cf, blocks: (B:70:0x019e, B:72:0x01ac, B:74:0x01bc, B:78:0x01cc), top: B:69:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017d A[Catch: Exception -> 0x017b, TRY_LEAVE, TryCatch #4 {Exception -> 0x017b, blocks: (B:61:0x016a, B:88:0x017d), top: B:60:0x016a }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014f A[Catch: Exception -> 0x0158, TRY_LEAVE, TryCatch #7 {Exception -> 0x0158, blocks: (B:51:0x013c, B:98:0x014f), top: B:50:0x013c }] */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4300
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ironsource.adqualitysdk.sdk.p016i.C4612 mo20699() {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C4417.mo20699():com.ironsource.adqualitysdk.sdk.i.Ị");
    }
}
