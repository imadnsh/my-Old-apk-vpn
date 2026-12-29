package p000;

import java.time.Instant;
import java.util.UUID;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class QT1 extends AbstractC8540z {

    /* renamed from: e */
    public final /* synthetic */ int f12491e;

    /* renamed from: f */
    public final int f12492f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public QT1(int r2) {
        /*
            r1 = this;
            r1.f12491e = r2
            switch(r2) {
                case 1: goto L25;
                default: goto L5;
            }
        L5:
            PT1 r2 = new PT1
            r0 = 0
            r2.<init>(r0)
            r0 = 5
            r1.<init>(r0, r2)
            java.lang.Integer r0 = r2.f11593d
            if (r0 != 0) goto L1c
            r0 = 60000(0xea60, float:8.4078E-41)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.f11593d = r0
        L1c:
            java.lang.Integer r2 = r2.f11593d
            int r2 = r2.intValue()
            r1.f12492f = r2
            return
        L25:
            PT1 r2 = new PT1
            r0 = 0
            r2.<init>(r0)
            r0 = 5
            r1.<init>(r0, r2)
            java.lang.Integer r0 = r2.f11593d
            if (r0 != 0) goto L3c
            r0 = 60000(0xea60, float:8.4078E-41)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.f11593d = r0
        L3c:
            java.lang.Integer r2 = r2.f11593d
            int r2 = r2.intValue()
            r1.f12492f = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.QT1.<init>(int):void");
    }

    @Override // p000.AbstractC12462ol2
    /* renamed from: a */
    public final UUID mo6038a() {
        switch (this.f12491e) {
            case 0:
                InterfaceC0130C interfaceC0130C = this.f3089b;
                this.f3090c.lock();
                try {
                    this.f61579d.getClass();
                    return m33080b(((Instant.now().toEpochMilli() / this.f12492f) << 48) | (interfaceC0130C.mo952F(6) & 281474976710655L), interfaceC0130C.mo952F(8));
                } finally {
                }
            default:
                InterfaceC0130C interfaceC0130C2 = this.f3089b;
                this.f3090c.lock();
                try {
                    this.f61579d.getClass();
                    long epochMilli = Instant.now().toEpochMilli() / this.f12492f;
                    long mo952F = interfaceC0130C2.mo952F(8);
                    long mo952F2 = interfaceC0130C2.mo952F(6);
                    return m33080b(mo952F, ((epochMilli & 65535) << 32) | ((281470681743360L & mo952F2) << 16) | (mo952F2 & 4294967295L));
                } finally {
                }
        }
    }
}
