package p000;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* renamed from: GN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0416GN implements InterfaceC0955OJ {

    /* renamed from: a */
    public final Context f4915a;

    /* renamed from: b */
    public final ArrayList f4916b = new ArrayList();

    /* renamed from: c */
    public final InterfaceC0955OJ f4917c;

    /* renamed from: d */
    public T60 f4918d;

    /* renamed from: e */
    public C8385wi f4919e;

    /* renamed from: f */
    public C0608JE f4920f;

    /* renamed from: g */
    public InterfaceC0955OJ f4921g;

    /* renamed from: h */
    public C13594vi2 f4922h;

    /* renamed from: i */
    public C0759LJ f4923i;

    /* renamed from: j */
    public C12008ly1 f4924j;

    /* renamed from: k */
    public InterfaceC0955OJ f4925k;

    public C0416GN(Context context, InterfaceC0955OJ interfaceC0955OJ) {
        this.f4915a = context.getApplicationContext();
        this.f4917c = (InterfaceC0955OJ) Assertions.checkNotNull(interfaceC0955OJ);
    }

    /* renamed from: k */
    public static void m2569k(InterfaceC0955OJ interfaceC0955OJ, InterfaceC13416ud2 interfaceC13416ud2) {
        if (interfaceC0955OJ != null) {
            interfaceC0955OJ.addTransferListener(interfaceC13416ud2);
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final void addTransferListener(InterfaceC13416ud2 interfaceC13416ud2) {
        Assertions.checkNotNull(interfaceC13416ud2);
        this.f4917c.addTransferListener(interfaceC13416ud2);
        this.f4916b.add(interfaceC13416ud2);
        m2569k(this.f4918d, interfaceC13416ud2);
        m2569k(this.f4919e, interfaceC13416ud2);
        m2569k(this.f4920f, interfaceC13416ud2);
        m2569k(this.f4921g, interfaceC13416ud2);
        m2569k(this.f4922h, interfaceC13416ud2);
        m2569k(this.f4923i, interfaceC13416ud2);
        m2569k(this.f4924j, interfaceC13416ud2);
    }

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        InterfaceC0955OJ interfaceC0955OJ = this.f4925k;
        if (interfaceC0955OJ != null) {
            try {
                interfaceC0955OJ.close();
            } finally {
                this.f4925k = null;
            }
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final Map getResponseHeaders() {
        InterfaceC0955OJ interfaceC0955OJ = this.f4925k;
        return interfaceC0955OJ == null ? Collections.EMPTY_MAP : interfaceC0955OJ.getResponseHeaders();
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        InterfaceC0955OJ interfaceC0955OJ = this.f4925k;
        if (interfaceC0955OJ == null) {
            return null;
        }
        return interfaceC0955OJ.getUri();
    }

    /* renamed from: j */
    public final void m2570j(InterfaceC0955OJ interfaceC0955OJ) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f4916b;
            if (i >= arrayList.size()) {
                return;
            }
            interfaceC0955OJ.addTransferListener((InterfaceC13416ud2) arrayList.get(i));
            i++;
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final long open(C1221SJ c1221sj) {
        Assertions.checkState(this.f4925k == null);
        Uri uri = c1221sj.f13780a;
        String scheme = uri.getScheme();
        boolean isLocalFileUri = Util.isLocalFileUri(uri);
        Context context = this.f4915a;
        if (isLocalFileUri) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f4918d == null) {
                    T60 t60 = new T60(false);
                    this.f4918d = t60;
                    m2570j(t60);
                }
                this.f4925k = this.f4918d;
            } else {
                if (this.f4919e == null) {
                    C8385wi c8385wi = new C8385wi(context);
                    this.f4919e = c8385wi;
                    m2570j(c8385wi);
                }
                this.f4925k = this.f4919e;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f4919e == null) {
                C8385wi c8385wi2 = new C8385wi(context);
                this.f4919e = c8385wi2;
                m2570j(c8385wi2);
            }
            this.f4925k = this.f4919e;
        } else if ("content".equals(scheme)) {
            if (this.f4920f == null) {
                C0608JE c0608je = new C0608JE(context);
                this.f4920f = c0608je;
                m2570j(c0608je);
            }
            this.f4925k = this.f4920f;
        } else {
            boolean equals = "rtmp".equals(scheme);
            InterfaceC0955OJ interfaceC0955OJ = this.f4917c;
            if (equals) {
                if (this.f4921g == null) {
                    try {
                        InterfaceC0955OJ interfaceC0955OJ2 = (InterfaceC0955OJ) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.f4921g = interfaceC0955OJ2;
                        m2570j(interfaceC0955OJ2);
                    } catch (ClassNotFoundException unused) {
                        Log.m10132w("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        throw new RuntimeException("Error instantiating RTMP extension", e);
                    }
                    if (this.f4921g == null) {
                        this.f4921g = interfaceC0955OJ;
                    }
                }
                this.f4925k = this.f4921g;
            } else if ("udp".equals(scheme)) {
                if (this.f4922h == null) {
                    C13594vi2 c13594vi2 = new C13594vi2();
                    this.f4922h = c13594vi2;
                    m2570j(c13594vi2);
                }
                this.f4925k = this.f4922h;
            } else if ("data".equals(scheme)) {
                if (this.f4923i == null) {
                    C0759LJ c0759lj = new C0759LJ(false);
                    this.f4923i = c0759lj;
                    m2570j(c0759lj);
                }
                this.f4925k = this.f4923i;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f4924j == null) {
                    C12008ly1 c12008ly1 = new C12008ly1(context);
                    this.f4924j = c12008ly1;
                    m2570j(c12008ly1);
                }
                this.f4925k = this.f4924j;
            } else {
                this.f4925k = interfaceC0955OJ;
            }
        }
        return this.f4925k.open(c1221sj);
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        return ((InterfaceC0955OJ) Assertions.checkNotNull(this.f4925k)).read(bArr, i, i2);
    }
}
