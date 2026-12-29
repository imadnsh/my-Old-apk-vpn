package p000;

import com.facebook.react.runtime.internal.bolts.ExecutorException;
import java.util.concurrent.Executor;

/* renamed from: m62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C12033m62 implements InterfaceC8425xF {

    /* renamed from: a */
    public final /* synthetic */ int f52131a;

    /* renamed from: b */
    public final /* synthetic */ C13340u62 f52132b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC8425xF f52133c;

    /* renamed from: d */
    public final /* synthetic */ Executor f52134d;

    public /* synthetic */ C12033m62(C13340u62 c13340u62, InterfaceC8425xF interfaceC8425xF, Executor executor, int i) {
        this.f52131a = i;
        this.f52132b = c13340u62;
        this.f52133c = interfaceC8425xF;
        this.f52134d = executor;
    }

    @Override // p000.InterfaceC8425xF
    /* renamed from: a */
    public final Object mo3716a(C12851r62 c12851r62) {
        int i = this.f52131a;
        Ti2 ti2 = Ti2.f14964a;
        Executor executor = this.f52134d;
        InterfaceC8425xF interfaceC8425xF = this.f52133c;
        C13340u62 c13340u62 = this.f52132b;
        switch (i) {
            case 0:
                AbstractC10379bz0.m10865q(c12851r62, "task");
                C12851r62 c12851r622 = C12851r62.f55951g;
                C10084a91.m9219d(c13340u62, interfaceC8425xF, c12851r62, executor);
                break;
            default:
                AbstractC10379bz0.m10865q(c12851r62, "task");
                C12851r62 c12851r623 = C12851r62.f55951g;
                try {
                    executor.execute(new RunnableC12688q62(interfaceC8425xF, c12851r62, c13340u62, 0));
                    break;
                } catch (Exception e) {
                    c13340u62.m34851d(new ExecutorException(e));
                    break;
                }
        }
        return ti2;
    }
}
