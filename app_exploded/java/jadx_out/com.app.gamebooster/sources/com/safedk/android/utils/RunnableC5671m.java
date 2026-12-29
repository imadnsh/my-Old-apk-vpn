package com.safedk.android.utils;

import android.content.Context;
import android.widget.Toast;
import com.safedk.android.SafeDK;

/* renamed from: com.safedk.android.utils.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class RunnableC5671m implements Runnable {

    /* renamed from: a */
    String f41214a;

    /* renamed from: b */
    String f41215b;

    public RunnableC5671m(String str) {
        this(str, null);
    }

    public RunnableC5671m(String str, String str2) {
        this.f41214a = str;
        this.f41215b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        Context m25140m = SafeDK.getInstance().m25140m();
        StringBuilder sb = new StringBuilder();
        sb.append("SDK '");
        sb.append(this.f41214a);
        sb.append("' ");
        if (this.f41215b == null) {
            str = "";
        } else {
            str = "Toggle '" + this.f41215b + "'";
        }
        sb.append(str);
        sb.append(" blocked by SafeDK");
        Toast.makeText(m25140m, sb.toString(), 0).show();
    }
}
