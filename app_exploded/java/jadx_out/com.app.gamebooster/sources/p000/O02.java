package p000;

import android.text.Layout;
import com.speedchecker.android.sdk.Public.EDebug;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import javax.inject.Provider;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class O02 implements InterfaceC11899lI0, C50, InterfaceC13256te2 {

    /* renamed from: a */
    public Object f10593a;

    /* renamed from: b */
    public Object f10594b;

    /* renamed from: c */
    public Object f10595c;

    /* renamed from: d */
    public Object f10596d;

    /* renamed from: e */
    public Object f10597e;

    public /* synthetic */ O02(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f10593a = obj;
        this.f10594b = obj2;
        this.f10595c = obj3;
        this.f10596d = obj4;
        this.f10597e = obj5;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: B */
    public void mo5091B(C12352o41 c12352o41, Object obj) {
        ((C0983Ok) this.f10593a).mo5091B(c12352o41, obj);
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: a */
    public void mo5092a() {
        ((C0983Ok) this.f10594b).mo5092a();
        C0983Ok c0983Ok = (C0983Ok) this.f10595c;
        ((HashMap) c0983Ok.f11081b).put((C12352o41) this.f10596d, new C1241Sd((InterfaceC0569Id) AbstractC8207tz.m34814j1((ArrayList) this.f10597e)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0074, code lost:
    
        if (r6.getRunCount() == 1) goto L25;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.text.Bidi m5093b(int r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.f10593a
            android.text.Layout r0 = (android.text.Layout) r0
            java.lang.Object r1 = r14.f10594b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r2 = r14.f10595c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.Object r3 = r14.f10596d
            boolean[] r3 = (boolean[]) r3
            boolean r4 = r3[r15]
            if (r4 == 0) goto L1b
            java.lang.Object r15 = r2.get(r15)
            java.text.Bidi r15 = (java.text.Bidi) r15
            return r15
        L1b:
            r4 = 0
            if (r15 != 0) goto L20
            r5 = r4
            goto L2c
        L20:
            int r5 = r15 + (-1)
            java.lang.Object r5 = r1.get(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
        L2c:
            java.lang.Object r1 = r1.get(r15)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r11 = r1 - r5
            java.lang.Object r6 = r14.f10597e
            char[] r6 = (char[]) r6
            if (r6 == 0) goto L44
            int r7 = r6.length
            if (r7 >= r11) goto L42
            goto L44
        L42:
            r7 = r6
            goto L47
        L44:
            char[] r6 = new char[r11]
            goto L42
        L47:
            java.lang.CharSequence r6 = r0.getText()
            android.text.TextUtils.getChars(r6, r5, r1, r7, r4)
            boolean r1 = java.text.Bidi.requiresBidi(r7, r4, r11)
            r5 = 0
            r13 = 1
            if (r1 == 0) goto L76
            int r1 = r14.m5097f(r15)
            int r1 = r0.getLineForOffset(r1)
            int r0 = r0.getParagraphDirection(r1)
            r1 = -1
            if (r0 != r1) goto L67
            r12 = r13
            goto L68
        L67:
            r12 = r4
        L68:
            java.text.Bidi r6 = new java.text.Bidi
            r9 = 0
            r10 = 0
            r8 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            int r0 = r6.getRunCount()
            if (r0 != r13) goto L77
        L76:
            r6 = r5
        L77:
            r2.set(r15, r6)
            r3[r15] = r13
            if (r6 == 0) goto L87
            java.lang.Object r15 = r14.f10597e
            char[] r15 = (char[]) r15
            if (r7 != r15) goto L86
            r7 = r5
            goto L87
        L86:
            r7 = r15
        L87:
            r14.f10597e = r7
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.O02.m5093b(int):java.text.Bidi");
    }

    /* renamed from: c */
    public float m5094c(int i, boolean z) {
        Layout layout = (Layout) this.f10593a;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    /* renamed from: d */
    public float m5095d(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        int i4 = i;
        Layout layout = (Layout) this.f10593a;
        if (!z2) {
            return m5094c(i, z);
        }
        int m34331G = AbstractC13100sh0.m34331G(layout, i4, z2);
        int lineStart = layout.getLineStart(m34331G);
        int lineEnd = layout.getLineEnd(m34331G);
        if (i4 != lineStart && i4 != lineEnd) {
            return m5094c(i, z);
        }
        if (i4 == 0 || i4 == layout.getText().length()) {
            return m5094c(i, z);
        }
        int m5096e = m5096e(i4, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(m5097f(m5096e))) == -1;
        int m5098g = m5098g(lineEnd, lineStart);
        int m5097f = m5097f(m5096e);
        int i5 = lineStart - m5097f;
        int i6 = m5098g - m5097f;
        Bidi m5093b = m5093b(m5096e);
        Bidi createLineBidi = m5093b != null ? m5093b.createLineBidi(i5, i6) : null;
        if (createLineBidi == null || createLineBidi.getRunCount() == 1) {
            boolean isRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z || z3 == isRtlCharAt) {
                z3 = !z3;
            }
            return i4 == lineStart ? z3 : !z3 ? layout.getLineLeft(m34331G) : layout.getLineRight(m34331G);
        }
        int runCount = createLineBidi.getRunCount();
        C10923fJ0[] c10923fJ0Arr = new C10923fJ0[runCount];
        for (int i7 = 0; i7 < runCount; i7++) {
            c10923fJ0Arr[i7] = new C10923fJ0(createLineBidi.getRunStart(i7) + lineStart, createLineBidi.getRunLimit(i7) + lineStart, createLineBidi.getRunLevel(i7) % 2 == 1);
        }
        int runCount2 = createLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i8 = 0; i8 < runCount2; i8++) {
            bArr[i8] = (byte) createLineBidi.getRunLevel(i8);
        }
        Bidi.reorderVisually(bArr, 0, c10923fJ0Arr, 0, runCount);
        if (i4 == lineStart) {
            int i9 = 0;
            while (true) {
                if (i9 >= runCount) {
                    i3 = -1;
                    break;
                }
                if (c10923fJ0Arr[i9].f44884a == i4) {
                    i3 = i9;
                    break;
                }
                i9++;
            }
            boolean z4 = (z || z3 == c10923fJ0Arr[i3].f44886c) ? !z3 : z3;
            return (i3 == 0 && z4) ? layout.getLineLeft(m34331G) : (i3 != runCount - 1 || z4) ? z4 ? layout.getPrimaryHorizontal(c10923fJ0Arr[i3 - 1].f44884a) : layout.getPrimaryHorizontal(c10923fJ0Arr[i3 + 1].f44884a) : layout.getLineRight(m34331G);
        }
        if (i4 > m5098g) {
            i4 = m5098g(i4, lineStart);
        }
        int i10 = 0;
        while (true) {
            if (i10 >= runCount) {
                i2 = -1;
                break;
            }
            if (c10923fJ0Arr[i10].f44885b == i4) {
                i2 = i10;
                break;
            }
            i10++;
        }
        boolean z5 = (z || z3 == c10923fJ0Arr[i2].f44886c) ? z3 : !z3;
        return (i2 == 0 && z5) ? layout.getLineLeft(m34331G) : (i2 != runCount - 1 || z5) ? z5 ? layout.getPrimaryHorizontal(c10923fJ0Arr[i2 - 1].f44885b) : layout.getPrimaryHorizontal(c10923fJ0Arr[i2 + 1].f44885b) : layout.getLineRight(m34331G);
    }

    /* renamed from: e */
    public int m5096e(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.f10594b;
        int m7516m = Uv2.m7516m(arrayList, Integer.valueOf(i));
        int i2 = m7516m < 0 ? -(m7516m + 1) : m7516m + 1;
        if (z && i2 > 0) {
            int i3 = i2 - 1;
            if (i == ((Number) arrayList.get(i3)).intValue()) {
                return i3;
            }
        }
        return i2;
    }

    /* renamed from: f */
    public int m5097f(int i) {
        if (i == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.f10594b).get(i - 1)).intValue();
    }

    /* renamed from: g */
    public int m5098g(int i, int i2) {
        while (i > i2) {
            char charAt = ((Layout) this.f10593a).getText().charAt(i - 1);
            if (charAt != ' ' && charAt != '\n' && charAt != 5760 && ((AbstractC10379bz0.m10869u(charAt, 8192) < 0 || AbstractC10379bz0.m10869u(charAt, 8202) > 0 || charAt == 8199) && charAt != 8287 && charAt != 12288)) {
                return i;
            }
            i--;
        }
        return i;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new C0093BP((Executor) ((Provider) this.f10593a).get(), (C10547d01) ((Provider) this.f10594b).get(), (C10252bB0) ((C12555pI1) this.f10595c).get(), (H20) ((Provider) this.f10596d).get(), (InterfaceC13334u42) ((Provider) this.f10597e).get());
    }

    /* renamed from: h */
    public void m5099h(String str, String str2) {
        C13523vD1 c13523vD1 = (C13523vD1) this.f10597e;
        if ("data".equals(str)) {
            StringBuilder sb = (StringBuilder) this.f10595c;
            sb.append(str2);
            sb.append('\n');
        } else {
            if ("id".equals(str)) {
                c13523vD1.f58920f = str2;
                return;
            }
            if ("event".equals(str)) {
                this.f10596d = str2;
            } else if ("retry".equals(str) && ((Pattern) this.f10593a).matcher(str2).matches()) {
                Long.parseLong(str2);
                c13523vD1.f58915a.getClass();
            }
        }
    }

    /* renamed from: i */
    public void m5100i(String str) {
        if (str != null && !str.isEmpty()) {
            int indexOf = str.indexOf(58);
            if (indexOf == 0) {
                Dh2 dh2 = ((C13523vD1) this.f10597e).f58915a;
                str.substring(1).trim();
                dh2.getClass();
                return;
            } else {
                if (indexOf == -1) {
                    m5099h(str, "");
                    return;
                }
                String substring = str.substring(0, indexOf);
                String str2 = "";
                int i = indexOf + 1;
                if (i < str.length()) {
                    if (str.charAt(i) == ' ') {
                        i = indexOf + 2;
                    }
                    str2 = str.substring(i);
                }
                m5099h(substring, str2);
                return;
            }
        }
        if (((StringBuilder) this.f10595c).length() == 0) {
            return;
        }
        String sb = ((StringBuilder) this.f10595c).toString();
        if (sb.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
            sb = sb.substring(0, sb.length() - 1);
        }
        C13523vD1 c13523vD1 = (C13523vD1) this.f10597e;
        Dh2 dh22 = c13523vD1.f58915a;
        String str3 = c13523vD1.f58920f;
        String str4 = (String) this.f10596d;
        dh22.getClass();
        try {
            int i2 = new JSONObject(sb).getInt("totalBytesLoaded");
            C11360hz2 c11360hz2 = (C11360hz2) dh22.f2856a;
            long j = i2;
            synchronized (c11360hz2) {
                c11360hz2.f46752d = j;
            }
        } catch (Exception unused) {
            StringBuilder m34593k = AbstractC13186t92.m34593k("@ SSE: onMessage(): id -> ", str3, " | event -> ", str4, " | msg -> ");
            m34593k.append(sb);
            EDebug.m27038l(m34593k.toString());
        }
        ((StringBuilder) this.f10595c).setLength(0);
        this.f10596d = "message";
    }

    /* renamed from: j */
    public void m5101j(C0788Lk c0788Lk) {
        C12732qP1 c12732qP1 = new C12732qP1(15);
        C13908xe2 c13908xe2 = (C13908xe2) this.f10597e;
        C1572Xk c1572Xk = (C1572Xk) this.f10593a;
        String str = (String) this.f10594b;
        Nd2 nd2 = (Nd2) this.f10596d;
        L00 l00 = (L00) this.f10595c;
        InterfaceC11256hM1 interfaceC11256hM1 = c13908xe2.f60501c;
        C0495HS m8248a = C1572Xk.m8248a();
        m8248a.m3168R(c1572Xk.f17937a);
        m8248a.f5795c = EnumC10196as1.f21551a;
        m8248a.f5794b = c1572Xk.f17938b;
        C1572Xk m3183l = m8248a.m3183l();
        Xx2 xx2 = new Xx2();
        xx2.f18153f = new HashMap();
        xx2.f18151d = Long.valueOf(c13908xe2.f60499a.mo943b());
        xx2.f18152e = Long.valueOf(c13908xe2.f60500b.mo943b());
        xx2.f18148a = str;
        xx2.f18150c = new H00(l00, (byte[]) nd2.apply(c0788Lk.f8866a));
        xx2.f18149b = null;
        C0093BP c0093bp = (C0093BP) interfaceC11256hM1;
        c0093bp.f1046b.execute(new RunnableC0400G7(c0093bp, m3183l, c12732qP1, xx2.m8326C()));
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: m */
    public void mo5102m(C12352o41 c12352o41, C7773nx c7773nx) {
        ((C0983Ok) this.f10593a).mo5102m(c12352o41, c7773nx);
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: o */
    public InterfaceC12062mI0 mo5103o(C12352o41 c12352o41) {
        return ((C0983Ok) this.f10593a).mo5103o(c12352o41);
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: q */
    public void mo5104q(C12352o41 c12352o41, C7576kx c7576kx, C12352o41 c12352o412) {
        ((C0983Ok) this.f10593a).mo5104q(c12352o41, c7576kx, c12352o412);
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: u */
    public InterfaceC11899lI0 mo5105u(C7576kx c7576kx, C12352o41 c12352o41) {
        return ((C0983Ok) this.f10593a).mo5105u(c7576kx, c12352o41);
    }

    public O02(Boolean bool, Double d) {
        this(bool, d, (Double) null, Boolean.FALSE, (Double) null);
    }

    public O02(Boolean bool, Double d, Double d2) {
        this(bool, d, d2, Boolean.FALSE, (Double) null);
    }

    public O02(Boolean bool, Double d, Double d2, Boolean bool2, Double d3) {
        this.f10593a = bool;
        this.f10594b = d;
        this.f10595c = d2;
        this.f10596d = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
        this.f10597e = d3;
    }
}
