package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.ParsableByteArray;
import java.util.HashMap;

/* renamed from: UM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1351UM implements ListenerSet.Event, Consumer {

    /* renamed from: a */
    public final /* synthetic */ long f15353a;

    /* renamed from: b */
    public final /* synthetic */ int f15354b;

    /* renamed from: c */
    public final /* synthetic */ Object f15355c;

    public /* synthetic */ C1351UM(C0877N7 c0877n7, int i, long j, long j2) {
        this.f15355c = c0877n7;
        this.f15354b = i;
        this.f15353a = j;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        C10067a32 c10067a32 = (C10067a32) this.f15355c;
        C1346UH c1346uh = (C1346UH) obj;
        Assertions.checkStateNotNull(c10067a32.f19796h);
        byte[] m8819v = Z81.m8819v(c1346uh.f15307a, c1346uh.f15309c);
        ParsableByteArray parsableByteArray = c10067a32.f19791c;
        parsableByteArray.reset(m8819v);
        c10067a32.f19789a.mo3879b(parsableByteArray, m8819v.length, 0);
        long j = c1346uh.f15308b;
        long j2 = this.f15353a;
        if (j == C1848C.TIME_UNSET) {
            Assertions.checkState(c10067a32.f19796h.subsampleOffsetUs == Long.MAX_VALUE);
        } else {
            long j3 = c10067a32.f19796h.subsampleOffsetUs;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        c10067a32.f19789a.mo3878a(j2, this.f15354b, m8819v.length, 0, null);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        C0877N7 c0877n7 = (C0877N7) this.f15355c;
        C11768kY0 c11768kY0 = (C11768kY0) ((InterfaceC0943O7) obj);
        HashMap hashMap = c11768kY0.f50956g;
        HashMap hashMap2 = c11768kY0.f50957h;
        C12912rY0 c12912rY0 = c0877n7.f9914d;
        if (c12912rY0 != null) {
            String m34226c = c11768kY0.f50951b.m34226c(c0877n7.f9912b, (C12912rY0) Assertions.checkNotNull(c12912rY0));
            Long l = (Long) hashMap2.get(m34226c);
            Long l2 = (Long) hashMap.get(m34226c);
            hashMap2.put(m34226c, Long.valueOf((l == null ? 0L : l.longValue()) + this.f15353a));
            hashMap.put(m34226c, Long.valueOf((l2 != null ? l2.longValue() : 0L) + this.f15354b));
        }
    }

    public /* synthetic */ C1351UM(C10067a32 c10067a32, long j, int i) {
        this.f15355c = c10067a32;
        this.f15353a = j;
        this.f15354b = i;
    }
}
