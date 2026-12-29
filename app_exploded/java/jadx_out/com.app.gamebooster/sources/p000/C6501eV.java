package p000;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.function.Function;

/* renamed from: eV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C6501eV implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        try {
            return new InetSocketAddress(InetAddress.getByName((String) obj), 53);
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
    }
}
