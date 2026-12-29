package p000;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.UdpDataSource$UdpDataSourceException;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* renamed from: vi2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13594vi2 extends AbstractC7696mm {

    /* renamed from: e */
    public final int f59286e;

    /* renamed from: f */
    public final byte[] f59287f;

    /* renamed from: g */
    public final DatagramPacket f59288g;

    /* renamed from: h */
    public Uri f59289h;

    /* renamed from: i */
    public DatagramSocket f59290i;

    /* renamed from: j */
    public MulticastSocket f59291j;

    /* renamed from: k */
    public InetAddress f59292k;

    /* renamed from: l */
    public boolean f59293l;

    /* renamed from: m */
    public int f59294m;

    public C13594vi2() {
        super(true);
        this.f59286e = 8000;
        byte[] bArr = new byte[2000];
        this.f59287f = bArr;
        this.f59288g = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        this.f59289h = null;
        MulticastSocket multicastSocket = this.f59291j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) Assertions.checkNotNull(this.f59292k));
            } catch (IOException unused) {
            }
            this.f59291j = null;
        }
        DatagramSocket datagramSocket = this.f59290i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f59290i = null;
        }
        this.f59292k = null;
        this.f59294m = 0;
        if (this.f59293l) {
            this.f59293l = false;
            m32532k();
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        return this.f59289h;
    }

    @Override // p000.InterfaceC0955OJ
    public final long open(C1221SJ c1221sj) {
        Uri uri = c1221sj.f13780a;
        this.f59289h = uri;
        String str = (String) Assertions.checkNotNull(uri.getHost());
        int port = this.f59289h.getPort();
        m32533l();
        try {
            this.f59292k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f59292k, port);
            if (this.f59292k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f59291j = multicastSocket;
                multicastSocket.joinGroup(this.f59292k);
                this.f59290i = this.f59291j;
            } else {
                this.f59290i = new DatagramSocket(inetSocketAddress);
            }
            this.f59290i.setSoTimeout(this.f59286e);
            this.f59293l = true;
            m32534m(c1221sj);
            return -1L;
        } catch (IOException e) {
            throw new UdpDataSource$UdpDataSourceException(e, 2001);
        } catch (SecurityException e2) {
            throw new UdpDataSource$UdpDataSourceException(e2, 2006);
        }
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f59294m;
        DatagramPacket datagramPacket = this.f59288g;
        if (i3 == 0) {
            try {
                ((DatagramSocket) Assertions.checkNotNull(this.f59290i)).receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f59294m = length;
                m32531j(length);
            } catch (SocketTimeoutException e) {
                throw new UdpDataSource$UdpDataSourceException(e, 2002);
            } catch (IOException e2) {
                throw new UdpDataSource$UdpDataSourceException(e2, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i4 = this.f59294m;
        int min = Math.min(i4, i2);
        System.arraycopy(this.f59287f, length2 - i4, bArr, i, min);
        this.f59294m -= min;
        return min;
    }
}
