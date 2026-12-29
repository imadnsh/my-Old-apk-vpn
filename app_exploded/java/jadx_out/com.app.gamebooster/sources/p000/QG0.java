package p000;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMap;
import com.oblador.keychain.KeychainModule;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class QG0 extends P32 implements Function2 {

    /* renamed from: f */
    public Mutex f12366f;

    /* renamed from: g */
    public Object f12367g;

    /* renamed from: h */
    public String f12368h;

    /* renamed from: i */
    public Object f12369i;

    /* renamed from: j */
    public KeychainModule f12370j;

    /* renamed from: k */
    public Object f12371k;

    /* renamed from: l */
    public Promise f12372l;

    /* renamed from: m */
    public int f12373m;

    /* renamed from: n */
    public int f12374n;

    /* renamed from: o */
    public final /* synthetic */ KeychainModule f12375o;

    /* renamed from: p */
    public final /* synthetic */ String f12376p;

    /* renamed from: q */
    public final /* synthetic */ String f12377q;

    /* renamed from: r */
    public final /* synthetic */ ReadableMap f12378r;

    /* renamed from: s */
    public final /* synthetic */ String f12379s;

    /* renamed from: t */
    public final /* synthetic */ Promise f12380t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QG0(KeychainModule keychainModule, String str, String str2, ReadableMap readableMap, String str3, Promise promise, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f12375o = keychainModule;
        this.f12376p = str;
        this.f12377q = str2;
        this.f12378r = readableMap;
        this.f12379s = str3;
        this.f12380t = promise;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new QG0(this.f12375o, this.f12376p, this.f12377q, this.f12378r, this.f12379s, this.f12380t, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QG0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|2|(1:(1:(8:6|7|8|9|10|11|12|13)(2:31|32))(1:33))(3:62|(1:64)|51)|34|35|(1:55)(1:39)|40|(1:54)(1:48)|49|(5:52|10|11|12|13)|51|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c1, code lost:
    
        r1 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c6, code lost:
    
        r1 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00bb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00bc, code lost:
    
        r1 = r11;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.QG0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
