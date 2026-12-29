package p000;

import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import java.lang.reflect.Method;

/* renamed from: CM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0156CM implements InterfaceC10905fB0, ListenerSet.Event, Pj2, InterfaceC13171t42 {

    /* renamed from: a */
    public final /* synthetic */ int f1812a;

    /* renamed from: b */
    public final /* synthetic */ Object f1813b;

    /* renamed from: c */
    public final /* synthetic */ Object f1814c;

    public /* synthetic */ C0156CM(int i, Object obj, Object obj2) {
        this.f1813b = obj;
        this.f1814c = obj2;
        this.f1812a = i;
    }

    @Override // p000.Pj2
    /* renamed from: a */
    public Object mo1162a() {
        return ((Method) this.f1813b).invoke(null, (Class) this.f1814c, Integer.valueOf(this.f1812a));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:(8:(7:(24:50|(22:54|55|56|57|58|59|61|62|63|64|66|67|68|(1:70)(1:85)|71|72|(1:74)(1:84)|75|76|77|78|79)|124|55|56|57|58|59|61|62|63|64|66|67|68|(0)(0)|71|72|(0)(0)|75|76|77|78|79)|(22:54|55|56|57|58|59|61|62|63|64|66|67|68|(0)(0)|71|72|(0)(0)|75|76|77|78|79)|75|76|77|78|79)|66|67|68|(0)(0)|71|72|(0)(0))|61|62|63|64) */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x020f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0210, code lost:
    
        r3 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0212, code lost:
    
        r15 = "DecodeProducer";
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0225, code lost:
    
        r9 = r12;
        r16 = true;
        r19 = null;
        r12 = r7;
        r10 = r8;
        r6 = r17;
        r8 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d3 A[Catch: all -> 0x017e, TRY_LEAVE, TryCatch #11 {all -> 0x017e, blocks: (B:39:0x0157, B:40:0x0159, B:45:0x0163, B:46:0x0164, B:50:0x0179, B:54:0x018a, B:55:0x0191, B:57:0x0194, B:59:0x0197, B:62:0x019b, B:64:0x019d, B:67:0x01a1, B:72:0x01bb, B:77:0x01ef, B:82:0x01f7, B:83:0x01fa, B:84:0x01d3, B:89:0x0269, B:108:0x023d, B:111:0x0247, B:114:0x0257, B:115:0x0262, B:124:0x018f, B:125:0x0181, B:129:0x0287, B:43:0x015b, B:76:0x01e3), top: B:38:0x0157, inners: #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b3  */
    @Override // p000.InterfaceC10905fB0
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo1163c(p000.F00 r24, int r25) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0156CM.mo1163c(F00, int):void");
    }

    @Override // p000.InterfaceC13171t42
    public Object execute() {
        C14250zk2 c14250zk2 = (C14250zk2) this.f1813b;
        c14250zk2.f62002d.m10616a((C1572Xk) this.f1814c, this.f1812a + 1, false);
        return null;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$33(this.f1812a, (Player.PositionInfo) this.f1813b, (Player.PositionInfo) this.f1814c, (Player.Listener) obj);
    }

    public /* synthetic */ C0156CM(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        this.f1812a = i;
        this.f1813b = positionInfo;
        this.f1814c = positionInfo2;
    }
}
