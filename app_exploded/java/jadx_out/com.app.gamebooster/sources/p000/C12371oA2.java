package p000;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.ironsource.C5047i4;
import com.speedchecker.android.sdk.Models.UPnPDevice;
import com.speedchecker.android.sdk.Public.EDebug;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: oA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12371oA2 extends Thread {

    /* renamed from: b */
    public final Context f53816b;

    /* renamed from: a */
    public final HashSet f53815a = new HashSet();

    /* renamed from: f */
    public String f53820f = "";

    /* renamed from: e */
    public final int f53819e = 1900;

    /* renamed from: d */
    public final String f53818d = "239.255.255.250";

    /* renamed from: c */
    public final String f53817c = "M-SEARCH * HTTP/1.1\r\nHOST: 239.255.255.250:1900\r\nMAN: \"ssdp:discover\"\r\nMX: 2\r\nST: ssdp:all\r\n\r\n";

    public C12371oA2(Context context) {
        this.f53816b = context;
    }

    /* renamed from: a */
    public final UPnPDevice m32951a(Context context) {
        String str;
        HashSet hashSet = this.f53815a;
        if (hashSet == null || hashSet.isEmpty()) {
            return null;
        }
        try {
            int i = ((WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b)).getDhcpInfo().gateway;
            Locale locale = Locale.US;
            str = (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
        } catch (Exception e) {
            EDebug.m27040l(e);
            str = null;
        }
        if (str == null) {
            return null;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            UPnPDevice uPnPDevice = (UPnPDevice) it.next();
            if (uPnPDevice.getHostAddress().contentEquals(str)) {
                return uPnPDevice;
            }
        }
        return null;
    }

    /* renamed from: b */
    public final String m32952b() {
        return this.f53820f;
    }

    /* renamed from: c */
    public final void m32953c(String str, UPnPDevice uPnPDevice) {
        HttpURLConnection httpURLConnection;
        StringBuilder sb = new StringBuilder();
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else {
                    sb.append(readLine);
                }
            }
            uPnPDevice.update(sb.toString());
            if (uPnPDevice.getFriendlyName() != null && uPnPDevice.getModelName() != null) {
                this.f53815a.add(uPnPDevice);
            }
            httpURLConnection.disconnect();
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = httpURLConnection;
            this.f53820f += "[UPnPT:1]" + e.getMessage() + ";";
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        String str = this.f53817c;
        Context context = this.f53816b;
        if (((WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b)) == null) {
            this.f53820f = AbstractC0804Lz.m4595l(this.f53820f, "[UPnPT]WifiManager is null;", new StringBuilder());
            return;
        }
        if (!Sw2.m6824I(context)) {
            this.f53820f = AbstractC0804Lz.m4595l(this.f53820f, "[UPnPT]No WiFi connection;", new StringBuilder());
            return;
        }
        DatagramSocket datagramSocket = null;
        try {
            InetAddress byName = InetAddress.getByName(this.f53818d);
            DatagramSocket datagramSocket2 = new DatagramSocket();
            try {
                datagramSocket2.setReuseAddress(true);
                datagramSocket2.send(new DatagramPacket(str.getBytes(), str.length(), byName, this.f53819e));
                datagramSocket2.setSoTimeout(2000);
                ArrayList arrayList = new ArrayList();
                long currentTimeMillis = System.currentTimeMillis() + 2000;
                while (System.currentTimeMillis() < currentTimeMillis) {
                    DatagramPacket datagramPacket = new DatagramPacket(new byte[1024], 1024);
                    try {
                        datagramSocket2.receive(datagramPacket);
                    } catch (SocketTimeoutException unused) {
                    }
                    String str2 = new String(datagramPacket.getData(), 0, datagramPacket.getLength());
                    if (str2.substring(0, 12).toUpperCase().equals("HTTP/1.1 200") && (str2.contains("urn:schemas-upnp-org:device:InternetGatewayDevice") || str2.contains("urn:schemas-upnp-org:service:WANIPConnection:1") || str2.contains("urn:schemas-upnp-org:service:WANCommonInterfaceConfig:1") || str2.contains("urn:schemas-upnp-org:service:WANPPPConnection:1") || str2.contains("upnp:rootdevice"))) {
                        arrayList.add(new UPnPDevice(datagramPacket.getAddress().getHostAddress(), str2));
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    UPnPDevice uPnPDevice = (UPnPDevice) it.next();
                    if (!hashSet.contains(uPnPDevice.getLocation())) {
                        hashSet.add(uPnPDevice.getLocation());
                        m32953c(uPnPDevice.getLocation(), uPnPDevice);
                    }
                }
                datagramSocket2.close();
            } catch (Throwable th) {
                th = th;
                datagramSocket = datagramSocket2;
                try {
                    this.f53820f += "[UPnPT:0]" + th.getMessage() + ";";
                } finally {
                    if (datagramSocket != null) {
                        datagramSocket.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
