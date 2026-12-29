package p000;

import android.net.Network;
import android.os.SystemClock;
import java.net.InetSocketAddress;
import java.net.Socket;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U71 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f15211f;

    /* renamed from: g */
    public final /* synthetic */ Network f15212g;

    /* renamed from: h */
    public final /* synthetic */ int f15213h;

    /* renamed from: i */
    public final /* synthetic */ String f15214i;

    /* renamed from: j */
    public final /* synthetic */ C0941O5 f15215j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U71(Network network, int i, String str, C0941O5 c0941o5, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f15212g = network;
        this.f15213h = i;
        this.f15214i = str;
        this.f15215j = c0941o5;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        U71 u71 = new U71(this.f15212g, this.f15213h, this.f15214i, this.f15215j, interfaceC8489yF);
        u71.f15211f = obj;
        return u71;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((U71) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        int i = this.f15213h;
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f15211f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        Socket socket = new Socket();
        InterfaceC1167RU mo8849A = AbstractC13426uh0.m34980y(interfaceC1218SG.getCoroutineContext()).mo8849A(new C11599jV0(interfaceC1218SG, socket));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            Network network = this.f15212g;
            if (network != null) {
                network.bindSocket(socket);
            }
            socket.setSoTimeout(i);
            socket.connect(new InetSocketAddress(this.f15214i, 443), i);
            C0941O5 c0941o5 = this.f15215j;
            double elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            c0941o5.getClass();
            double rint = Math.rint(elapsedRealtime2 * 10.0d) / 10.0d;
            mo8849A.dispose();
            try {
                socket.close();
            } catch (Throwable th) {
                AbstractC13426uh0.m34972o(th);
            }
            return new Double(rint);
        } catch (Throwable th2) {
            mo8849A.dispose();
            try {
                socket.close();
            } catch (Throwable th3) {
                AbstractC13426uh0.m34972o(th3);
            }
            throw th2;
        }
    }
}
