package p000;

import com.ironsource.C5126m4;

/* renamed from: mx2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12169mx2 extends AbstractC0000A {

    /* renamed from: c */
    public final /* synthetic */ int f52841c;

    /* renamed from: d */
    public final int f52842d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12169mx2(int i, int i2) {
        super(10);
        this.f52841c = i2;
        this.f52842d = i;
    }

    @Override // p000.AbstractC0000A
    public final String toString() {
        switch (this.f52841c) {
            case 0:
                StringBuilder sb = new StringBuilder("SipRequestMessage [type=");
                int i = this.f52842d;
                sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "BYE" : "ACK" : "INVITE");
                sb.append(", toString()=");
                return AbstractC0804Lz.m4595l(super.toString(), C5126m4.j.f36039e, sb);
            default:
                StringBuilder sb2 = new StringBuilder("SipResponseMessage{type=");
                int i2 = this.f52842d;
                sb2.append(i2 != 1 ? i2 != 2 ? i2 != 3 ? "null" : "OK" : "RINGING" : "TRYING");
                sb2.append("} ");
                sb2.append(super.toString());
                return sb2.toString();
        }
    }
}
