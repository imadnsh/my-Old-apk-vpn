package p000;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Looper;
import android.text.format.Formatter;
import com.ironsource.C5047i4;
import com.speedchecker.android.sdk.Models.Passive.PCellInfo;
import com.speedchecker.android.sdk.Public.EDebug;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.apache.commons.net.ftp.FTPReply;

/* renamed from: ky2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC11846ky2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f51289a;

    /* renamed from: b */
    public final /* synthetic */ RunnableC13153sy2 f51290b;

    public /* synthetic */ RunnableC11846ky2(RunnableC13153sy2 runnableC13153sy2, int i) {
        this.f51289a = i;
        this.f51290b = runnableC13153sy2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f51289a) {
            case 0:
                RunnableC13153sy2 runnableC13153sy2 = this.f51290b;
                runnableC13153sy2.f57417O = true;
                int uploadTimeMs = ((runnableC13153sy2.f57427a.getUploadTimeMs() + runnableC13153sy2.f57427a.getDownloadTimeMs()) + 2000) / 1000;
                try {
                    try {
                        String str = "ping -i 1 -n -s 32 -t 128 -w " + uploadTimeMs + " -W 10 -v " + Formatter.formatIpAddress(((WifiManager) runnableC13153sy2.f57434h.getApplicationContext().getSystemService(C5047i4.f35225b)).getDhcpInfo().gateway);
                        EDebug.m27039l("SpeedTest:startPingThread: %s", str);
                        Process exec = Runtime.getRuntime().exec(str);
                        EDebug.m27038l("Ping process after exec() | " + exec.toString());
                        long currentTimeMillis = System.currentTimeMillis() + ((long) (uploadTimeMs * 1000));
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()));
                        EDebug.m27038l("Ping process after process.getInputStream()");
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null && System.currentTimeMillis() < currentTimeMillis && runnableC13153sy2.f57417O) {
                                try {
                                    if (!readLine.isEmpty() && !readLine.contains("statistics") && !readLine.contains("min/avg/max/mdev") && !readLine.contains("bytes of data.") && !readLine.contains(" packets transmitted, ") && readLine.contains("time=")) {
                                        int lastIndexOf = readLine.lastIndexOf("time=");
                                        int lastIndexOf2 = readLine.lastIndexOf("ms");
                                        if (lastIndexOf >= 0 && lastIndexOf2 >= 0) {
                                            runnableC13153sy2.f57450x.add(Double.valueOf(readLine.substring(lastIndexOf + 5, lastIndexOf2)));
                                        }
                                    }
                                } catch (Exception e) {
                                    EDebug.m27040l(e);
                                }
                            }
                        }
                    } finally {
                        runnableC13153sy2.f57417O = false;
                    }
                } catch (Exception e2) {
                    EDebug.m27040l(e2);
                }
                return;
            case 1:
                Looper.prepare();
                RunnableC13153sy2 runnableC13153sy22 = this.f51290b;
                runnableC13153sy22.f57413K[0] = Looper.myLooper();
                C9645Sj1 c9645Sj1 = new C9645Sj1(this, 5);
                runnableC13153sy22.f57408F = c9645Sj1;
                runnableC13153sy22.f57423U.listen(c9645Sj1, FTPReply.PATHNAME_CREATED);
                Looper.loop();
                return;
            case 2:
                RunnableC13153sy2 runnableC13153sy23 = this.f51290b;
                while (!Thread.interrupted()) {
                    try {
                        Rw2.m6505d(PCellInfo.getCellListSupportBGAndroid10(runnableC13153sy23.f57434h, runnableC13153sy23.f57423U), runnableC13153sy23.f57404B);
                        Thread.sleep(1000L);
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                RunnableC13153sy2 runnableC13153sy24 = this.f51290b;
                try {
                    runnableC13153sy24.f57418P = true;
                    WifiInfo connectionInfo = ((WifiManager) runnableC13153sy24.f57434h.getApplicationContext().getSystemService(C5047i4.f35225b)).getConnectionInfo();
                    while (runnableC13153sy24.f57418P) {
                        Integer m6521M = Rx2.m6521M(runnableC13153sy24.f57434h);
                        if (m6521M != null) {
                            runnableC13153sy24.f57449w.add(Double.valueOf(m6521M.doubleValue()));
                        }
                        runnableC13153sy24.f57451y.add(Integer.valueOf(connectionInfo.getRssi()));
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
