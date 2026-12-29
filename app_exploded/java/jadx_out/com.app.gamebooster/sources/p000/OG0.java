package p000;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMap;
import com.oblador.keychain.KeychainModule;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OG0 extends P32 implements Function2 {

    /* renamed from: f */
    public Mutex f10770f;

    /* renamed from: g */
    public Object f10771g;

    /* renamed from: h */
    public Object f10772h;

    /* renamed from: i */
    public Promise f10773i;

    /* renamed from: j */
    public ReadableMap f10774j;

    /* renamed from: k */
    public InterfaceC0388Fw f10775k;

    /* renamed from: l */
    public int f10776l;

    /* renamed from: m */
    public int f10777m;

    /* renamed from: n */
    public final /* synthetic */ KeychainModule f10778n;

    /* renamed from: o */
    public final /* synthetic */ String f10779o;

    /* renamed from: p */
    public final /* synthetic */ Promise f10780p;

    /* renamed from: q */
    public final /* synthetic */ ReadableMap f10781q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OG0(KeychainModule keychainModule, String str, Promise promise, ReadableMap readableMap, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10778n = keychainModule;
        this.f10779o = str;
        this.f10780p = promise;
        this.f10781q = readableMap;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new OG0(this.f10778n, this.f10779o, this.f10780p, this.f10781q, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OG0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|2|(1:(1:(10:6|7|8|9|10|11|(1:13)(1:19)|14|15|16)(2:38|39))(1:40))(3:71|(1:73)|61)|41|42|(3:44|15|16)(7:45|(1:64)(1:49)|50|(1:63)(1:58)|59|(7:62|10|11|(0)(0)|14|15|16)|61)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00aa, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ab, code lost:
    
        r1 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00af, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b0, code lost:
    
        r1 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00a5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a6, code lost:
    
        r1 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0133 A[Catch: all -> 0x0138, CryptoFailedException -> 0x013b, KeyStoreAccessException -> 0x013e, TryCatch #5 {CryptoFailedException -> 0x013b, KeyStoreAccessException -> 0x013e, all -> 0x0138, blocks: (B:11:0x010d, B:13:0x0133, B:14:0x0142), top: B:10:0x010d }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0141  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.OG0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
