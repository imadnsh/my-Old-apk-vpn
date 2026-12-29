package p000;

import android.view.ViewGroup;
import android.widget.EditText;
import com.facebook.yoga.YogaNodeJNIBase;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AC1 extends AbstractC9783Uy1 implements InterfaceC10209aw2 {

    /* renamed from: a0 */
    public int f110a0;

    /* renamed from: b0 */
    public EditText f111b0;

    /* renamed from: c0 */
    public C13683wC1 f112c0;

    /* renamed from: d0 */
    public String f113d0;

    /* renamed from: e0 */
    public String f114e0;

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    public AC1(LC1 lc1) {
        super(lc1);
        this.f110a0 = -1;
        this.f15908J = 1;
        m29381D(this);
    }

    @Override // p000.C10909fC1, p000.InterfaceC10746eC1
    /* renamed from: a */
    public final void mo115a(S92 s92) {
        AbstractC10379bz0.m10865q(s92, "themedContext");
        this.f44796d = s92;
        S92 s922 = this.f44796d;
        R81.m6236m(s922);
        EditText editText = new EditText(new C8290vF(s922, 2132018063));
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        float paddingStart = editText.getPaddingStart();
        OX1 ox1 = this.f44810r;
        ox1.m5260b(paddingStart, 4);
        m29383F();
        ox1.m5260b(editText.getPaddingTop(), 1);
        m29383F();
        ox1.m5260b(editText.getPaddingEnd(), 5);
        m29383F();
        ox1.m5260b(editText.getPaddingBottom(), 3);
        m29383F();
        this.f111b0 = editText;
        editText.setPadding(0, 0, 0, 0);
        EditText editText2 = this.f111b0;
        if (editText2 != null) {
            editText2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
    }

    @Override // p000.C10909fC1, p000.InterfaceC10746eC1
    /* renamed from: b */
    public final void mo116b(Object obj) {
        AbstractC10379bz0.m10865q(obj, "data");
        R81.m6234k(obj instanceof C13683wC1);
        this.f112c0 = (C13683wC1) obj;
        m29386k();
    }

    @Override // p000.C10909fC1, p000.InterfaceC10746eC1
    /* renamed from: c */
    public final void mo117c(float f, int i) {
        super.mo117c(f, i);
        mo1843t();
    }

    @Override // p000.InterfaceC10209aw2
    /* renamed from: g */
    public final long mo118g(YogaNodeJNIBase yogaNodeJNIBase, float f, EnumC10372bw2 enumC10372bw2, float f2, EnumC10372bw2 enumC10372bw22) {
        EditText editText = this.f111b0;
        if (editText == null) {
            throw new IllegalStateException("Required value was null.");
        }
        C13683wC1 c13683wC1 = this.f112c0;
        if (c13683wC1 != null) {
            editText.setText(c13683wC1.f59589a);
            editText.setTextSize(0, c13683wC1.f59590b);
            editText.setMinLines(c13683wC1.f59591c);
            editText.setMaxLines(c13683wC1.f59592d);
            editText.setInputType(c13683wC1.f59593e);
            editText.setHint(c13683wC1.f59595g);
            editText.setBreakStrategy(c13683wC1.f59594f);
        } else {
            editText.setTextSize(0, this.f15899A.m7268a());
            int i = this.f15906H;
            if (i != -1) {
                editText.setLines(i);
            }
            int breakStrategy = editText.getBreakStrategy();
            int i2 = this.f15908J;
            if (breakStrategy != i2) {
                editText.setBreakStrategy(i2);
            }
        }
        editText.setHint(this.f114e0);
        editText.measure(AbstractC13263th0.m34732y(f, enumC10372bw2), AbstractC13263th0.m34732y(f2, enumC10372bw22));
        return AbstractC11330hp2.m30129b(editText.getMeasuredWidth(), editText.getMeasuredHeight());
    }

    @Override // p000.C10909fC1
    /* renamed from: s */
    public final boolean mo119s() {
        return true;
    }

    @InterfaceC13680wB1(name = "mostRecentEventCount")
    public final void setMostRecentEventCount(int i) {
        this.f110a0 = i;
    }

    @InterfaceC13680wB1(name = "placeholder")
    public final void setPlaceholder(String str) {
        this.f114e0 = str;
        mo1843t();
    }

    @InterfaceC13680wB1(name = "text")
    public final void setText(String str) {
        this.f113d0 = str;
        mo1843t();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
    
        if (r4.equals("simple") == false) goto L21;
     */
    @Override // p000.AbstractC9783Uy1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextBreakStrategy(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L47
            int r1 = r4.hashCode()
            r2 = -1924829944(0xffffffff8d456d08, float:-6.0836553E-31)
            if (r1 == r2) goto L2d
            r2 = -902286926(0xffffffffca3831b2, float:-3017836.5)
            if (r1 == r2) goto L24
            r2 = 336871677(0x141440fd, float:7.484907E-27)
            if (r1 == r2) goto L17
            goto L35
        L17:
            java.lang.String r1 = "highQuality"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L20
            goto L35
        L20:
            r4 = 1
            r3.f15908J = r4
            return
        L24:
            java.lang.String r1 = "simple"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L47
            goto L35
        L2d:
            java.lang.String r1 = "balanced"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L43
        L35:
            java.lang.String r1 = "Invalid textBreakStrategy: "
            java.lang.String r4 = r1.concat(r4)
            java.lang.String r1 = "ReactNative"
            p000.AbstractC13498v50.m35073s(r1, r4)
            r3.f15908J = r0
            return
        L43:
            r4 = 2
            r3.f15908J = r4
            return
        L47:
            r3.f15908J = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AC1.setTextBreakStrategy(java.lang.String):void");
    }

    @Override // p000.C10909fC1
    /* renamed from: u */
    public final void mo120u(C10820ei2 c10820ei2) {
        AbstractC10379bz0.m10865q(c10820ei2, "uiViewOperationQueue");
        if (this.f110a0 != -1) {
            FC1 fc1 = new FC1(m7547J(this, this.f113d0, false, null), this.f110a0, this.f15923Y, m29391p(0), m29391p(1), m29391p(2), m29391p(3), this.f15907I, this.f15908J, this.f15909K);
            c10820ei2.f44319h.add(new C10493ci2(c10820ei2, this.f44793a, fc1, 1));
        }
    }
}
