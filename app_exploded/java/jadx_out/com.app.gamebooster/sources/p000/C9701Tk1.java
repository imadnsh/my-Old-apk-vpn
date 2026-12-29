package p000;

import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import com.google.android.gms.tasks.OnFailureListener;
import com.speedchecker.android.sdk.Public.EDebug;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: Tk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9701Tk1 implements InterfaceC13170t41, Nm2, OnFailureListener {

    /* renamed from: b */
    public static volatile int f14975b = -1;

    /* renamed from: a */
    public final /* synthetic */ int f14976a;

    public /* synthetic */ C9701Tk1(int i) {
        this.f14976a = i;
    }

    /* renamed from: a */
    public static final String m7090a(Uri uri) {
        String uri2 = uri.toString();
        AbstractC10379bz0.m10864p(uri2, "toString(...)");
        if (uri2.length() <= 30) {
            return uri2;
        }
        String substring = uri2.substring(0, 30);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring.concat("...");
    }

    /* renamed from: b */
    public void m7091b(String str) {
        T41 t41 = T41.f14373c;
        t41.m6924q().edit().remove(str).apply();
        String string = t41.m6924q().getString("all_notification_ids", "");
        if (string.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder(string.length());
        Iterator it = (string.isEmpty() ? new ArrayList() : new ArrayList(Arrays.asList(string.split(",")))).iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!str2.equals(str)) {
                sb.append(str2);
                sb.append(",");
            }
        }
        t41.m6924q().edit().putString("all_notification_ids", sb.toString()).apply();
    }

    /* renamed from: c */
    public AbstractC13206tI0 m7092c(InterfaceC7703mt interfaceC7703mt, InterfaceC7564kt interfaceC7564kt, boolean z, C1320Ts c1320Ts, EnumC0846Md enumC0846Md, C13262tg2 c13262tg2, boolean z2, Function1 function1) {
        ZT1 zt1 = new ZT1((InterfaceC8037rd) interfaceC7564kt, z, c1320Ts, enumC0846Md, false);
        AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) function1.invoke(interfaceC7703mt);
        Collection mo913g = interfaceC7703mt.mo913g();
        AbstractC10379bz0.m10864p(mo913g, "getOverriddenDescriptors(...)");
        Collection<InterfaceC7703mt> collection = mo913g;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(collection, 10));
        for (InterfaceC7703mt interfaceC7703mt2 : collection) {
            AbstractC10379bz0.m10862n(interfaceC7703mt2);
            arrayList.add((AbstractC13206tI0) function1.invoke(interfaceC7703mt2));
        }
        return m7093e(zt1, abstractC13206tI0, arrayList, c13262tg2, z2);
    }

    @Override // p000.Nm2
    /* renamed from: d */
    public void mo5029d(MediaExtractor mediaExtractor, Object obj) {
        mediaExtractor.setDataSource(new Mm2((ByteBuffer) obj));
    }

    /* JADX WARN: Code restructure failed: missing block: B:248:0x0283, code lost:
    
        if (r12 == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0288, code lost:
    
        if (r12 == false) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0296, code lost:
    
        if (r4.compareTo(r6) <= 0) goto L176;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x038e  */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [xc1] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [xc1] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v25, types: [h31] */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [hA0] */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [xc1] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.AbstractC13206tI0 m7093e(p000.ZT1 r27, p000.AbstractC13206tI0 r28, java.util.List r29, p000.C13262tg2 r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 1119
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9701Tk1.m7093e(ZT1, tI0, java.util.List, tg2, boolean):tI0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0253  */
    /* JADX WARN: Type inference failed for: r26v0, types: [Tk1] */
    /* JADX WARN: Type inference failed for: r7v1, types: [kt, lM, mt] */
    /* JADX WARN: Type inference failed for: r7v2, types: [dA0] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.ArrayList m7094f(p000.C1320Ts r27, java.util.Collection r28) {
        /*
            Method dump skipped, instructions count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9701Tk1.m7094f(Ts, java.util.Collection):java.util.ArrayList");
    }

    @Override // p000.InterfaceC13170t41
    public String getEventName() {
        switch (this.f14976a) {
            case 5:
                return "topDismiss";
            default:
                return "topWillDisappear";
        }
    }

    @Override // p000.InterfaceC13170t41
    /* renamed from: h */
    public String mo7068h() {
        switch (this.f14976a) {
            case 5:
                return "onDismiss";
            default:
                return "onWillDisappear";
        }
    }

    @Override // p000.Nm2
    /* renamed from: i */
    public void mo5030i(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new Mm2((ByteBuffer) obj));
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        EDebug.m27038l("@ GeofenceHelper::registerBigGeofence::onFailure");
        EDebug.m27040l(exc);
    }

    public String toString() {
        switch (this.f14976a) {
            case 6:
                return "ReusedSlotId";
            case 10:
                return "NULL_VALUE";
            default:
                return super.toString();
        }
    }

    public C9701Tk1(C14038yR0 c14038yR0) {
        this.f14976a = 3;
        String str = C14038yR0.f61139d;
        new ConcurrentHashMap(3, 1.0f, 2);
    }

    public C9701Tk1(X81 x81) {
        this.f14976a = 4;
    }
}
