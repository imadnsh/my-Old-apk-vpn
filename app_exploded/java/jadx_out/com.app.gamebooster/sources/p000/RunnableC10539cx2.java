package p000;

import android.net.wifi.WifiManager;
import android.text.format.Formatter;
import com.ironsource.C5047i4;
import com.speedchecker.android.sdk.Public.EDebug;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* renamed from: cx2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC10539cx2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f42952a;

    /* renamed from: b */
    public final /* synthetic */ RunnableC12987rx2 f42953b;

    public /* synthetic */ RunnableC10539cx2(RunnableC12987rx2 runnableC12987rx2, int i) {
        this.f42952a = i;
        this.f42953b = runnableC12987rx2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42952a) {
            case 0:
                RunnableC12987rx2 runnableC12987rx2 = this.f42953b;
                runnableC12987rx2.f56586o = true;
                int i = (runnableC12987rx2.f56590s + 2000) / 1000;
                try {
                    try {
                        String str = "ping -i 1 -n -s 32 -t 128 -w " + i + " -W 10 -v " + Formatter.formatIpAddress(((WifiManager) runnableC12987rx2.f56572a.getApplicationContext().getSystemService(C5047i4.f35225b)).getDhcpInfo().gateway);
                        EDebug.m27039l("WifiSpeedTest:startPingThread: %s", str);
                        Process exec = Runtime.getRuntime().exec(str);
                        EDebug.m27038l("Ping process after exec() | " + exec.toString());
                        long currentTimeMillis = System.currentTimeMillis() + ((long) (i * 1000));
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()));
                        EDebug.m27038l("Ping process after process.getInputStream()");
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null && System.currentTimeMillis() < currentTimeMillis && runnableC12987rx2.f56586o) {
                                try {
                                    if (!readLine.isEmpty() && !readLine.contains("statistics") && !readLine.contains("min/avg/max/mdev") && !readLine.contains("bytes of data.") && !readLine.contains(" packets transmitted, ") && readLine.contains("time=")) {
                                        int lastIndexOf = readLine.lastIndexOf("time=");
                                        int lastIndexOf2 = readLine.lastIndexOf("ms");
                                        if (lastIndexOf >= 0 && lastIndexOf2 >= 0) {
                                            runnableC12987rx2.f56579h.add(Double.valueOf(readLine.substring(lastIndexOf + 5, lastIndexOf2)));
                                        }
                                    }
                                } catch (Exception e) {
                                    EDebug.m27040l(e);
                                }
                            }
                        }
                    } finally {
                        runnableC12987rx2.f56586o = false;
                    }
                } catch (Exception e2) {
                    EDebug.m27040l(e2);
                }
                return;
            default:
                RunnableC12987rx2 runnableC12987rx22 = this.f42953b;
                try {
                    runnableC12987rx22.f56587p = true;
                    WifiManager wifiManager = (WifiManager) runnableC12987rx22.f56572a.getApplicationContext().getSystemService(C5047i4.f35225b);
                    while (runnableC12987rx22.f56587p) {
                        Integer m6521M = Rx2.m6521M(runnableC12987rx22.f56572a);
                        if (m6521M != null) {
                            runnableC12987rx22.f56578g.add(Double.valueOf(m6521M.doubleValue()));
                        }
                        runnableC12987rx22.f56580i.add(Integer.valueOf(wifiManager.getConnectionInfo().getRssi()));
                        Thread.sleep(1000L);
                    }
                    return;
                } catch (Exception e3) {
                    EDebug.m27040l(e3);
                    return;
                }
        }
    }
}
