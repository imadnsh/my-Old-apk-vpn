package p000;

import androidx.datastore.core.CorruptionException;
import androidx.glance.appwidget.protobuf.InvalidProtocolBufferException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Logger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class UJ0 implements KQ1 {

    /* renamed from: a */
    public static final UJ0 f15319a = new UJ0();

    /* renamed from: b */
    public static final NJ0 f15320b;

    static {
        NJ0 m4924n = NJ0.m4924n();
        AbstractC10379bz0.m10864p(m4924n, "getDefaultInstance()");
        f15320b = m4924n;
    }

    @Override // p000.KQ1
    public final Object getDefaultValue() {
        return f15320b;
    }

    @Override // p000.KQ1
    public final Object readFrom(InputStream inputStream, InterfaceC8489yF interfaceC8489yF) {
        try {
            return NJ0.m4925q(inputStream);
        } catch (InvalidProtocolBufferException e) {
            throw new CorruptionException("Cannot read proto.", e);
        }
    }

    @Override // p000.KQ1
    public final Object writeTo(Object obj, OutputStream outputStream, InterfaceC8489yF interfaceC8489yF) {
        NJ0 nj0 = (NJ0) obj;
        nj0.getClass();
        int mo9909a = nj0.mo9909a(null);
        Logger logger = C6664gz.f45961p;
        if (mo9909a > 4096) {
            mo9909a = 4096;
        }
        C6664gz c6664gz = new C6664gz((Hi2) outputStream, mo9909a);
        nj0.getClass();
        C9937Xu1 c9937Xu1 = C9937Xu1.f18102c;
        c9937Xu1.getClass();
        InterfaceC12234nM1 m8303a = c9937Xu1.m8303a(nj0.getClass());
        K71 k71 = c6664gz.f45963k;
        if (k71 == null) {
            k71 = new K71(c6664gz);
        }
        m8303a.mo9991h(nj0, k71);
        if (c6664gz.f45966n > 0) {
            c6664gz.m29946o0();
        }
        return Ti2.f14964a;
    }
}
