package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.content.pm.PackageManager;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｆ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4845 implements InterfaceC4300 {

    /* renamed from: ﾒ */
    public final Context f34356;

    /* renamed from: ﾇ */
    public static final String[] f34355 = {StringFog.decrypt("yfvkiV0jovza5ubfSWS3/87m5s5U\n", "qpSJpzBK1pE=\n"), StringFog.decrypt("KxJgVd+LMY4nC2wV3p47hToQIwvZjS6OLRBiD98=\n", "SH0Ne7rsXvw=\n"), StringFog.decrypt("nzo1IefrsPCJLCBg/v0=\n", "8EhSD5eZ34g=\n"), StringFog.decrypt("WCfXPGJjXEJSPNtrIG5eT0s81X1ibUNP\n", "O0i6Eg4GKjs=\n"), StringFog.decrypt("U1snIUWJlBBORjAhQY2YB19IMm5U\n", "PClADzbo+nQ=\n")};

    /* renamed from: ｋ */
    public static final String[] f34354 = {StringFog.decrypt("5q1eOHJGZmnjphQ4ck10afq4Hzl4QD4u7LsEK3FIdTU=\n", "gshwSh0kEEc=\n"), StringFog.decrypt("Kox6vHGth6IzjCevdA==\n", "Q+NUyhCD4to=\n"), StringFog.decrypt("5kynp6RB6nD+B+yosQ==\n", "iymJ0MEomRg=\n"), StringFog.decrypt("eaQlJOHFWsRlsyYk4NdEynGzMA==\n", "FtZCCo22Kqs=\n"), StringFog.decrypt("JCAUxaSFibcuJFeYooaPsTUuDY4=\n", "R09569fk/MU=\n")};

    /* renamed from: ﻛ */
    public static final String[] f34353 = {StringFog.decrypt("V1FE1uI5c41bVkeP43huhlNXWpM=\n", "ND4p+JZWA+c=\n"), StringFog.decrypt("n8AyzAfsXiqc3G7KQf5CNJ/Hb9o=\n", "+rUcr2+NN0Q=\n"), StringFog.decrypt("keksa7Mahy+a7yohrQGGPdz1NDW9B4cvl/Q=\n", "8oZBRdh18lw=\n"), StringFog.decrypt("T8gC0VojhU1ZwQCKGi2YQV7IBpsaP4M=\n", "LKdv/zRM9iU=\n"), StringFog.decrypt("dDITSiuc2e9zLR8WK42e7mItGxYqh9Xv\n", "F11+ZF/0sJ0=\n"), StringFog.decrypt("dUvxTV7iiHl5U/kQCfSR\n", "FiScYyeH5BU=\n"), StringFog.decrypt("/im8NZBZnBzyL7U1h1KWCvQotjWTXpQC9Ci2NbhZuR7tBLh3nV6WCc4jo22YVJ1A3gmYVQ==\n", "nUbRG/E3+G4=\n"), StringFog.decrypt("Nsdlo0w1j48l3XujQzyJiCzYaflMNQ==\n", "VagIjS9d6uM=\n"), StringFog.decrypt("mVp/xigOpfadVH+NFASksA==\n", "+jUS6Etnzdg=\n"), StringFog.decrypt("0KDWid+LON7QvsKJy4gh1Nez0sw=\n", "v9Kxp6zpTLE=\n"), StringFog.decrypt("owRFzCcBe6ykRViJJw==\n", "wGso4kB0Gt4=\n")};

    public C4845(Context context) {
        this.f34356 = context;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4300
    public final String getName() {
        return StringFog.decrypt("4FT0OndezpHgVPYAZlDOkuBI\n", "hTqCUwUxoPw=\n");
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4300
    /* renamed from: ﾒ */
    public final C4612 mo20699() {
        String decrypt;
        ArrayList arrayList = new ArrayList();
        ArrayList m21037 = m21037(f34355);
        if (!m21037.isEmpty()) {
            arrayList.add(40);
        }
        ArrayList m210372 = m21037(f34354);
        if (!m210372.isEmpty()) {
            arrayList.add(41);
        }
        ArrayList m210373 = m21037(f34353);
        if (!m210373.isEmpty()) {
            arrayList.add(42);
        }
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit.put(StringFog.decrypt("Hy+G7rw5qQ4DLg==\n", "b13plsVtxmE=\n"), new JSONArray((Collection) m21037));
            jsonObjectInit.put(StringFog.decrypt("OkyNIUoNkKIcRpEoWA==\n", "SCn+RCt/88o=\n"), new JSONArray((Collection) m210372));
            jsonObjectInit.put(StringFog.decrypt("SyHIXC64zq5EOg==\n", "KEmtPVrsocE=\n"), new JSONArray((Collection) m210373));
            decrypt = jsonObjectInit.toString();
        } catch (Exception unused) {
            decrypt = StringFog.decrypt("1Jk=\n", "r+Taos3haGc=\n");
        }
        return new C4612(arrayList.isEmpty(), arrayList, decrypt, null);
    }

    /* renamed from: ﾒ */
    public final ArrayList m21037(String[] strArr) {
        PackageManager packageManager = this.f34356.getPackageManager();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            try {
                packageManager.getPackageInfo(str, 0);
                arrayList.add(str);
            } catch (PackageManager.NameNotFoundException | SecurityException unused) {
            }
        }
        return arrayList;
    }
}
