package p000;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.ActionMenuView;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.commons.p027io.IOUtils;

/* renamed from: Op */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C0990Op implements InterfaceC10841ep2, InterfaceC13341u70, InterfaceC13016s71, HZ0 {

    /* renamed from: a */
    public final /* synthetic */ int f11154a;

    /* renamed from: b */
    public boolean f11155b;

    /* renamed from: c */
    public final Object f11156c;

    public /* synthetic */ C0990Op(Object obj, int i) {
        this.f11154a = i;
        this.f11156c = obj;
    }

    @Override // p000.InterfaceC13016s71
    /* renamed from: F */
    public long mo5385F(int i, long j, long j2) {
        if (!this.f11155b) {
            return 0L;
        }
        C11912lO1 c11912lO1 = (C11912lO1) this.f11156c;
        if (c11912lO1.f51537a.mo2271a()) {
            return 0L;
        }
        return c11912lO1.m32209h(c11912lO1.m32205d(c11912lO1.f51537a.mo2273e(c11912lO1.m32205d(c11912lO1.m32208g(j2)))));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // p000.InterfaceC13016s71
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo5386P(long r5, long r7, p000.InterfaceC8489yF r9) {
        /*
            r4 = this;
            boolean r5 = r9 instanceof p000.SN1
            if (r5 == 0) goto L13
            r5 = r9
            SN1 r5 = (p000.SN1) r5
            int r6 = r5.f13851i
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r6 & r0
            if (r1 == 0) goto L13
            int r6 = r6 - r0
            r5.f13851i = r6
            goto L1a
        L13:
            SN1 r5 = new SN1
            AF r9 = (p000.AbstractC0017AF) r9
            r5.<init>(r4, r9)
        L1a:
            java.lang.Object r6 = r5.f13849g
            TG r9 = p000.EnumC1281TG.f14601a
            int r0 = r5.f13851i
            r1 = 1
            if (r0 == 0) goto L33
            if (r0 != r1) goto L2b
            long r7 = r5.f13848f
            p000.AbstractC13426uh0.m34954S(r6)
            goto L50
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p000.AbstractC13426uh0.m34954S(r6)
            boolean r6 = r4.f11155b
            r2 = 0
            if (r6 == 0) goto L58
            java.lang.Object r6 = r4.f11156c
            lO1 r6 = (p000.C11912lO1) r6
            boolean r0 = r6.f51545i
            if (r0 == 0) goto L45
            goto L54
        L45:
            r5.f13848f = r7
            r5.f13851i = r1
            java.lang.Object r6 = r6.m32202a(r7, r5)
            if (r6 != r9) goto L50
            return r9
        L50:
            tm2 r6 = (p000.C13280tm2) r6
            long r2 = r6.f57996a
        L54:
            long r2 = p000.C13280tm2.m34750d(r7, r2)
        L58:
            tm2 r5 = new tm2
            r5.<init>(r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0990Op.mo5386P(long, long, yF):java.lang.Object");
    }

    /* renamed from: a */
    public HashMap m5387a() {
        if (!this.f11155b) {
            throw new IllegalStateException("Underlying map has already been built");
        }
        this.f11155b = false;
        return (HashMap) this.f11156c;
    }

    /* renamed from: b */
    public boolean m5388b() {
        return this.f11155b;
    }

    @Override // p000.HZ0
    /* renamed from: c */
    public void mo3228c(MenuC12588pZ0 menuC12588pZ0, boolean z) {
        C0672K3 c0672k3;
        C13087sc2 c13087sc2 = (C13087sc2) this.f11156c;
        if (this.f11155b) {
            return;
        }
        this.f11155b = true;
        ActionMenuView actionMenuView = c13087sc2.f57100w.f59204a.f20524a;
        if (actionMenuView != null && (c0672k3 = actionMenuView.f20481t) != null) {
            c0672k3.m3956l();
            C0331F3 c0331f3 = c0672k3.f7588u;
            if (c0331f3 != null && c0331f3.m1254b()) {
                c0331f3.f2040j.dismiss();
            }
        }
        c13087sc2.f57101x.onPanelClosed(108, menuC12588pZ0);
        this.f11155b = false;
    }

    @Override // p000.InterfaceC13341u70
    /* renamed from: d */
    public void mo5389d(File file) {
        C1160RN c1160rn = (C1160RN) this.f11156c;
        if (!c1160rn.f13069a.equals(file) && !this.f11155b) {
            file.delete();
        }
        if (this.f11155b && file.equals(c1160rn.f13071c)) {
            this.f11155b = false;
        }
    }

    /* renamed from: e */
    public byte[] m5390e() {
        ArrayList arrayList = (ArrayList) this.f11156c;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((byte[]) it.next()).length;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            allocate.put((byte[]) it2.next());
        }
        arrayList.clear();
        this.f11155b = true;
        byte[] array = allocate.array();
        AbstractC10379bz0.m10864p(array, "array(...)");
        return array;
    }

    @Override // p000.InterfaceC13341u70
    /* renamed from: f */
    public void mo5391f(File file) {
        C1160RN c1160rn;
        C11197gz2 m6354h;
        if (this.f11155b && (m6354h = C1160RN.m6354h((c1160rn = (C1160RN) this.f11156c), file)) != null) {
            String str = (String) m6354h.f45979b;
            if (str != ".tmp") {
                AbstractC8978Ga2.m2710o(str == ".cnt");
                return;
            }
            long lastModified = file.lastModified();
            c1160rn.f13073e.getClass();
            if (lastModified > System.currentTimeMillis() - C1160RN.f13067f) {
                return;
            }
        }
        file.delete();
    }

    /* renamed from: g */
    public void mo5392g() {
        this.f11155b = true;
    }

    @Override // p000.InterfaceC13341u70
    /* renamed from: h */
    public void mo5393h(File file) {
        if (this.f11155b || !file.equals(((C1160RN) this.f11156c).f13071c)) {
            return;
        }
        this.f11155b = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091  */
    @Override // p000.InterfaceC10841ep2
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.Qt2 mo5394i(android.view.View r13, p000.Qt2 r14, p000.C11004fp2 r15) {
        /*
            r12 = this;
            Mt2 r0 = r14.f12764a
            r1 = 519(0x207, float:7.27E-43)
            Sw0 r1 = r0.mo2445g(r1)
            r2 = 32
            Sw0 r0 = r0.mo2445g(r2)
            java.lang.Object r2 = r12.f11156c
            com.google.android.material.bottomsheet.BottomSheetBehavior r2 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r2
            int r3 = r1.f14253b
            int r4 = r1.f14254c
            int r5 = r1.f14252a
            r2.f27029x = r3
            int r3 = r13.getLayoutDirection()
            r6 = 0
            r7 = 1
            if (r3 != r7) goto L24
            r3 = r7
            goto L25
        L24:
            r3 = r6
        L25:
            int r8 = r13.getPaddingBottom()
            int r9 = r13.getPaddingLeft()
            int r10 = r13.getPaddingRight()
            boolean r11 = r2.f27021p
            if (r11 == 0) goto L3e
            int r8 = r14.m6114a()
            r2.f27028w = r8
            int r11 = r15.f45223d
            int r8 = r8 + r11
        L3e:
            boolean r11 = r2.f27022q
            if (r11 == 0) goto L4a
            if (r3 == 0) goto L47
            int r9 = r15.f45222c
            goto L49
        L47:
            int r9 = r15.f45220a
        L49:
            int r9 = r9 + r5
        L4a:
            boolean r11 = r2.f27023r
            if (r11 == 0) goto L57
            if (r3 == 0) goto L53
            int r15 = r15.f45220a
            goto L55
        L53:
            int r15 = r15.f45222c
        L55:
            int r10 = r15 + r4
        L57:
            android.view.ViewGroup$LayoutParams r15 = r13.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r15 = (android.view.ViewGroup.MarginLayoutParams) r15
            boolean r3 = r2.f27025t
            if (r3 == 0) goto L68
            int r3 = r15.leftMargin
            if (r3 == r5) goto L68
            r15.leftMargin = r5
            r6 = r7
        L68:
            boolean r3 = r2.f27026u
            if (r3 == 0) goto L73
            int r3 = r15.rightMargin
            if (r3 == r4) goto L73
            r15.rightMargin = r4
            r6 = r7
        L73:
            boolean r3 = r2.f27027v
            if (r3 == 0) goto L80
            int r3 = r15.topMargin
            int r1 = r1.f14253b
            if (r3 == r1) goto L80
            r15.topMargin = r1
            goto L81
        L80:
            r7 = r6
        L81:
            if (r7 == 0) goto L86
            r13.setLayoutParams(r15)
        L86:
            int r15 = r13.getPaddingTop()
            r13.setPadding(r9, r15, r10, r8)
            boolean r13 = r12.f11155b
            if (r13 == 0) goto L95
            int r15 = r0.f14255d
            r2.f27019n = r15
        L95:
            boolean r15 = r2.f27021p
            if (r15 != 0) goto L9d
            if (r13 == 0) goto L9c
            goto L9d
        L9c:
            return r14
        L9d:
            r2.m16397Q()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0990Op.mo5394i(android.view.View, Qt2, fp2):Qt2");
    }

    /* renamed from: j */
    public boolean m5395j(int i, CharSequence charSequence) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            throw new IllegalArgumentException();
        }
        Z81 z81 = (Z81) this.f11156c;
        if (z81 == null) {
            return m5388b();
        }
        z81.getClass();
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            C0990Op c0990Op = A72.f74a;
            if (directionality != 0) {
                if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            break;
                        case 16:
                        case 17:
                            break;
                        default:
                            c = 2;
                            break;
                    }
                }
                c = 0;
            }
            c = 1;
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return m5388b();
        }
        return false;
    }

    /* renamed from: k */
    public void mo5396k() {
        this.f11155b = false;
    }

    /* renamed from: l */
    public void mo5397l() {
        this.f11155b = false;
    }

    /* renamed from: m */
    public void mo5398m(byte b) {
        ((C6454dm) this.f11156c).m28898L(String.valueOf(b));
    }

    /* renamed from: n */
    public void m5399n(char c) {
        C6454dm c6454dm = (C6454dm) this.f11156c;
        c6454dm.m28904v(c6454dm.f43601b, 1);
        char[] cArr = (char[]) c6454dm.f43602c;
        int i = c6454dm.f43601b;
        c6454dm.f43601b = i + 1;
        cArr[i] = c;
    }

    /* renamed from: o */
    public void mo5400o(int i) {
        ((C6454dm) this.f11156c).m28898L(String.valueOf(i));
    }

    /* renamed from: p */
    public void mo5401p(long j) {
        ((C6454dm) this.f11156c).m28898L(String.valueOf(j));
    }

    /* renamed from: q */
    public void m5402q(String str) {
        AbstractC10379bz0.m10865q(str, "v");
        ((C6454dm) this.f11156c).m28898L(str);
    }

    /* renamed from: r */
    public void mo5403r(short s) {
        ((C6454dm) this.f11156c).m28898L(String.valueOf(s));
    }

    /* renamed from: s */
    public void mo5404s(String str) {
        int i;
        AbstractC10379bz0.m10865q(str, "value");
        C6454dm c6454dm = (C6454dm) this.f11156c;
        c6454dm.m28904v(c6454dm.f43601b, str.length() + 2);
        char[] cArr = (char[]) c6454dm.f43602c;
        int i2 = c6454dm.f43601b;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = AbstractC13162t12.f57513b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    c6454dm.m28904v(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = AbstractC13162t12.f57513b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            ((char[]) c6454dm.f43602c)[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = AbstractC13162t12.f57512a[charAt];
                                AbstractC10379bz0.m10862n(str2);
                                c6454dm.m28904v(i5, str2.length());
                                str2.getChars(0, str2.length(), (char[]) c6454dm.f43602c, i5);
                                int length3 = str2.length() + i5;
                                c6454dm.f43601b = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = (char[]) c6454dm.f43602c;
                                cArr2[i5] = IOUtils.DIR_SEPARATOR_WINDOWS;
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                c6454dm.f43601b = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        ((char[]) c6454dm.f43602c)[i5] = charAt;
                    }
                    i5 = i;
                }
                c6454dm.m28904v(i5, 1);
                ((char[]) c6454dm.f43602c)[i5] = '\"';
                c6454dm.f43601b = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        c6454dm.f43601b = i4 + 1;
    }

    /* renamed from: t */
    public void m5405t(HashMap hashMap, String str) {
        if (!this.f11155b) {
            throw new IllegalStateException("Underlying map has already been built");
        }
        ((HashMap) this.f11156c).put(str, hashMap);
    }

    public String toString() {
        switch (this.f11154a) {
            case 4:
                return this.f11155b ? "FALL_THROUGH" : String.valueOf(this.f11156c);
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public synchronized void m5406u(JH1 jh1, boolean z) {
        try {
            if (!this.f11155b && !z) {
                this.f11155b = true;
                jh1.recycle();
                this.f11155b = false;
            }
            ((Handler) this.f11156c).obtainMessage(1, jh1).sendToTarget();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: w */
    public void mo5407w() {
    }

    @Override // p000.HZ0
    /* renamed from: x */
    public boolean mo3229x(MenuC12588pZ0 menuC12588pZ0) {
        ((C13087sc2) this.f11156c).f57101x.onMenuOpened(108, menuC12588pZ0);
        return true;
    }

    /* renamed from: y */
    public void mo5408y() {
    }

    public /* synthetic */ C0990Op(Object obj, boolean z, int i) {
        this.f11154a = i;
        this.f11156c = obj;
        this.f11155b = z;
    }

    public C0990Op(C6454dm c6454dm) {
        this.f11154a = 1;
        this.f11156c = c6454dm;
        this.f11155b = true;
    }

    public C0990Op(String[] strArr, boolean z) {
        this.f11154a = 11;
        this.f11155b = z;
        this.f11156c = strArr;
    }

    public C0990Op(int i) {
        this.f11154a = i;
        switch (i) {
            case 6:
                this.f11156c = new Handler(Looper.getMainLooper(), new C0920Nm(1));
                break;
            case 7:
                this.f11156c = new ArrayList();
                break;
            default:
                this.f11156c = new HashMap();
                this.f11155b = true;
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0990Op(Z81 z81, boolean z) {
        this(z81, 9);
        this.f11154a = 9;
        this.f11155b = z;
    }
}
