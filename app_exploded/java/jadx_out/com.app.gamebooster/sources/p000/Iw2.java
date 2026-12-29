package p000;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.text.format.Formatter;
import com.ironsource.C5047i4;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Iw2 extends Thread {

    /* renamed from: b */
    public final String f6724b;

    /* renamed from: c */
    public final int f6725c;

    /* renamed from: d */
    public int f6726d;

    /* renamed from: e */
    public int f6727e;

    /* renamed from: f */
    public double f6728f;

    /* renamed from: g */
    public final boolean f6729g;

    /* renamed from: h */
    public TreeMap f6730h;

    /* renamed from: i */
    public Thread f6731i;

    /* renamed from: a */
    public boolean f6723a = true;

    /* renamed from: j */
    public final AtomicInteger f6732j = new AtomicInteger(0);

    public Iw2(Context context, Bundle bundle) {
        this.f6724b = Formatter.formatIpAddress(((WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b)).getDhcpInfo().gateway);
        this.f6725c = bundle.getInt("pingCount", 370);
        this.f6726d = bundle.getInt("pingTimeout", 5000);
        this.f6727e = bundle.getInt("pingDeadline", 370000);
        this.f6728f = bundle.getInt("pingSleep", 1000);
        this.f6729g = bundle.getBoolean("routerPing", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x013d  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Iw2.run():void");
    }
}
