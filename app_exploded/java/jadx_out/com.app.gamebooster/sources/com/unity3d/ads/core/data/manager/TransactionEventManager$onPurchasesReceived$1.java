package com.unity3d.ads.core.data.manager;

import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.ftp.FTPReply;
import p000.EnumC12927rd2;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.manager.TransactionEventManager$onPurchasesReceived$1", m28806f = "TransactionEventManager.kt", m28807l = {Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, Sdk.SDKError.Reason.STORE_REGION_CODE_ERROR_VALUE, 147, FTPReply.FILE_STATUS_OK}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TransactionEventManager$onPurchasesReceived$1 extends P32 implements Function2 {
    final /* synthetic */ List<PurchaseBridge> $purchases;
    final /* synthetic */ EnumC12927rd2 $transactionOrigin;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ TransactionEventManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TransactionEventManager$onPurchasesReceived$1(List<? extends PurchaseBridge> list, TransactionEventManager transactionEventManager, EnumC12927rd2 enumC12927rd2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$purchases = list;
        this.this$0 = transactionEventManager;
        this.$transactionOrigin = enumC12927rd2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new TransactionEventManager$onPurchasesReceived$1(this.$purchases, this.this$0, this.$transactionOrigin, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((TransactionEventManager$onPurchasesReceived$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:19|(3:20|21|22)|(1:23)|24|(1:26)|27|28|29|30|31|32|33|34|(2:36|(19:38|39|40|41|42|43|44|(1:46)|(2:89|90)(1:48)|49|(1:51)(1:88)|(2:57|(5:59|60|61|62|(6:65|66|67|68|69|(13:71|23|24|(0)|27|28|29|30|31|32|33|34|(2:99|(1:101)(1:103))(0)))(10:64|27|28|29|30|31|32|33|34|(0)(0))))|82|83|84|32|33|34|(0)(0))(2:97|98))(0)|18) */
    /* JADX WARN: Can't wrap try/catch for region: R(19:38|39|40|41|42|43|44|(1:46)|(2:89|90)(1:48)|49|(1:51)(1:88)|(2:57|(5:59|60|61|62|(6:65|66|67|68|69|(13:71|23|24|(0)|27|28|29|30|31|32|33|34|(2:99|(1:101)(1:103))(0)))(10:64|27|28|29|30|31|32|33|34|(0)(0))))|82|83|84|32|33|34|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:65|66|67|68|69|(13:71|23|24|(0)|27|28|29|30|31|32|33|34|(2:99|(1:101)(1:103))(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0236, code lost:
    
        if ((r3.length == 0 ? p000.C12994s00.f56619a : new p000.C7758nl(r3).m32808a(r19)) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x025e, code lost:
    
        if (r2 == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b5, code lost:
    
        r12 = r14;
        r5 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01b8, code lost:
    
        r14 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01d7, code lost:
    
        r15 = r2;
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d4, code lost:
    
        r5 = r16;
        r7 = 2;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a0 A[Catch: Exception -> 0x01b2, TryCatch #10 {Exception -> 0x01b2, blocks: (B:24:0x019a, B:26:0x01a0, B:27:0x01bf), top: B:23:0x019a }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0203  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01bc -> B:27:0x01bf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0197 -> B:23:0x019a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x01ed -> B:31:0x01cc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x01dd -> B:32:0x01e8). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.manager.TransactionEventManager$onPurchasesReceived$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
