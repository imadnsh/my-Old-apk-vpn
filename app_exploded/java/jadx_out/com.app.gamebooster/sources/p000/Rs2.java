package p000;

import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.PingResult;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Rs2 {
    /* renamed from: a */
    public static final void m6481a(final String str, final long j, final float f, InterfaceC1537XB interfaceC1537XB, final int i, final int i2) {
        int i3;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1139563424);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = i | (c6548fC.m29349f(str) ? 4 : 2);
        }
        if (c6548fC.m29327O(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                str = null;
            }
            AbstractC13019s81.m34094f(AbstractC13032sC2.m34198v(C10652dh0.f43526a), 1, FB1.m2174x0(-1000056452, new InterfaceC9040He0() { // from class: Ps2
                @Override // p000.InterfaceC9040He0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    C11904lK1 c11904lK1 = (C11904lK1) obj;
                    InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj2;
                    ((Integer) obj3).getClass();
                    AbstractC10379bz0.m10865q(c11904lK1, "$this$Row");
                    String str2 = str;
                    if (str2 != null) {
                        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                        c6548fC2.m29337Y(1506408642);
                        AbstractC8978Ga2.m2692e(str2, null, new E92(new C13344u80(AbstractC11370i30.f46824g), new M92(j), new C12267nc0(700), null, 120), 1, c6548fC2, 3072, 2);
                        c6548fC2.m29367p(false);
                    } else {
                        C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                        c6548fC3.m29337Y(1505348070);
                        c6548fC3.m29367p(false);
                    }
                    AbstractC10379bz0.m10850d(c11904lK1.m32196a(), interfaceC1537XB2, 0);
                    AbstractC0492HP.m3122d(new C0171Ca(2131231124), AbstractC13032sC2.m34167U(f), 0, null, interfaceC1537XB2, 48, 24);
                    return Ti2.f14964a;
                }
            }, c6548fC), c6548fC, 3072, 2);
        } else {
            c6548fC.m29330R();
        }
        final String str2 = str;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(str2, j, f, i, i2) { // from class: Qs2

                /* renamed from: a */
                public final /* synthetic */ String f12749a;

                /* renamed from: b */
                public final /* synthetic */ long f12750b;

                /* renamed from: c */
                public final /* synthetic */ float f12751c;

                /* renamed from: d */
                public final /* synthetic */ int f12752d;

                {
                    this.f12752d = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(433);
                    Rs2.m6481a(this.f12749a, this.f12750b, this.f12751c, (InterfaceC1537XB) obj, m1345r0, this.f12752d);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: b */
    public static PingResult m6482b(String str, int i, int i2, int i3, double d) {
        EDebug.m27038l("ICMP ping start");
        PingResult m6485e = m6485e(str, i, i2, i3, d);
        float f = m6485e.min;
        return (f == -1.0f || f > 2000.0f) ? m6483c(str, Integer.valueOf(i), 50L) : m6485e;
    }

    /* renamed from: c */
    public static PingResult m6483c(String str, Integer num, long j) {
        EDebug.m27038l("TCP ping start");
        ArrayList arrayList = new ArrayList();
        long j2 = 10000;
        for (int i = 0; i < num.intValue(); i++) {
            Long m6484d = m6484d(str);
            arrayList.add(Float.valueOf(m6484d.floatValue()));
            if (m6484d.longValue() < j2 && m6484d.longValue() != -1) {
                j2 = m6484d.longValue();
            }
            try {
                Thread.sleep(j);
            } catch (Exception unused) {
            }
        }
        PingResult pingResult = new PingResult();
        pingResult.array = arrayList;
        pingResult.min = j2;
        if (j2 == 10000) {
            pingResult.min = -1.0f;
        }
        return pingResult;
    }

    /* renamed from: d */
    public static Long m6484d(String str) {
        long j = -1;
        try {
            InetSocketAddress inetSocketAddress = new InetSocketAddress(str, 80);
            Socket socket = new Socket();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                socket.connect(inetSocketAddress, 10000);
                j = System.currentTimeMillis();
                return Long.valueOf(j - currentTimeMillis);
            } finally {
                socket.close();
            }
        } catch (Exception unused) {
            return Long.valueOf(j);
        }
    }

    /* renamed from: e */
    public static PingResult m6485e(String str, int i, int i2, int i3, double d) {
        try {
            Process exec = Runtime.getRuntime().exec("ping -c " + i + " -i " + d + " -w " + i3 + " - W " + i2 + " " + str);
            long currentTimeMillis = (((long) i3) * 1000) + System.currentTimeMillis();
            while (System.currentTimeMillis() < currentTimeMillis) {
                try {
                    EDebug.m27038l("! PingUtils:ping():process exit value -> " + exec.exitValue());
                    break;
                } catch (Throwable unused) {
                    Sw2.m6848m(10L);
                }
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()));
            Pattern compile = Pattern.compile("([0-9\\.]+)\\/([0-9\\.]+)\\/([0-9\\.]+)\\/([0-9\\.]+)");
            PingResult pingResult = new PingResult();
            ArrayList arrayList = new ArrayList();
            for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                try {
                    if (readLine.contains("time=")) {
                        int indexOf = readLine.indexOf("time=");
                        pingResult.array.add(Float.valueOf(readLine.substring(indexOf + 5, readLine.indexOf("ms", indexOf)).trim()));
                    }
                    if (readLine.contains("icmp_seq=")) {
                        String substring = readLine.substring(readLine.indexOf("icmp_seq=") + 9);
                        arrayList.add(Integer.valueOf(Integer.parseInt(substring.substring(0, substring.indexOf(" ")))));
                    }
                } catch (Exception e) {
                    EDebug.m27040l(e);
                }
                try {
                    if (readLine.contains("packets transmitted") && readLine.contains("received")) {
                        pingResult.packetsTransmitted = Integer.parseInt(readLine.substring(0, readLine.indexOf("packets transmitted")).trim());
                    }
                } catch (Exception e2) {
                    EDebug.m27040l(e2);
                }
                try {
                    if (readLine.contains("packets transmitted") && readLine.contains("received")) {
                        int indexOf2 = readLine.indexOf("packets transmitted,");
                        pingResult.packetsReceived = Integer.parseInt(readLine.substring(indexOf2 + 20, readLine.indexOf("received", indexOf2)).trim());
                    }
                } catch (Exception e3) {
                    EDebug.m27040l(e3);
                }
                Iterator it = arrayList.iterator();
                int i4 = 0;
                int i5 = 1;
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    if (num.intValue() != i5) {
                        i4++;
                        i5 = num.intValue();
                    }
                    i5++;
                }
                if (pingResult.packetsTransmitted > i) {
                    pingResult.packetsTransmitted = i;
                }
                int abs = i4 - Math.abs(pingResult.packetsTransmitted - pingResult.packetsReceived);
                pingResult.packetsOutOfOrder = abs < 0 ? 0 : abs;
                if (readLine.contains("min/avg/max/mdev")) {
                    Matcher matcher = compile.matcher(readLine);
                    if (matcher.find()) {
                        if (matcher.group(1) != null) {
                            pingResult.min = Float.parseFloat(matcher.group(1));
                        }
                        if (matcher.group(2) != null) {
                            pingResult.avg = Float.parseFloat(matcher.group(2));
                        }
                        if (matcher.group(3) != null) {
                            pingResult.max = Float.parseFloat(matcher.group(3));
                        }
                        if (matcher.group(4) != null) {
                            pingResult.mdev = Float.parseFloat(matcher.group(4));
                        }
                    }
                }
            }
            bufferedReader.close();
            return pingResult;
        } catch (Exception e4) {
            EDebug.m27040l(e4);
            return new PingResult();
        }
    }

    /* renamed from: f */
    public static PingResult m6486f(String str, Integer num, long j) {
        Long l;
        ArrayList arrayList = new ArrayList();
        long j2 = 10000;
        for (int i = 0; i < num.intValue(); i++) {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(AbstractC8323vk.m35202m(AbstractC5606d.f39678u, str)).openConnection();
                httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                httpURLConnection.setRequestMethod("HEAD");
                httpURLConnection.connect();
                long currentTimeMillis = System.currentTimeMillis();
                httpURLConnection.getResponseCode();
                l = Long.valueOf(System.currentTimeMillis() - currentTimeMillis);
            } catch (Exception unused) {
                l = -1L;
            }
            arrayList.add(Float.valueOf(l.floatValue()));
            if (l.longValue() < j2 && l.longValue() != -1) {
                j2 = l.longValue();
            }
            try {
                Thread.sleep(j);
            } catch (Exception unused2) {
            }
        }
        PingResult pingResult = new PingResult();
        pingResult.array = arrayList;
        pingResult.min = j2;
        return pingResult;
    }
}
