package p000;

import android.view.View;
import androidx.media3.common.util.Assertions;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CO0 {

    /* renamed from: a */
    public final /* synthetic */ int f1846a = 0;

    /* renamed from: b */
    public int f1847b;

    /* renamed from: c */
    public boolean f1848c;

    /* renamed from: d */
    public boolean f1849d;

    /* renamed from: e */
    public int f1850e;

    /* renamed from: f */
    public Object f1851f;

    public CO0(int i) {
        this.f1847b = i;
        byte[] bArr = new byte[Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE];
        this.f1851f = bArr;
        bArr[2] = 1;
    }

    /* renamed from: a */
    public void m1169a(int i, byte[] bArr, int i2) {
        if (this.f1848c) {
            int i3 = i2 - i;
            byte[] bArr2 = (byte[]) this.f1851f;
            int length = bArr2.length;
            int i4 = this.f1850e;
            if (length < i4 + i3) {
                this.f1851f = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, (byte[]) this.f1851f, this.f1850e, i3);
            this.f1850e += i3;
        }
    }

    /* renamed from: b */
    public void m1170b() {
        this.f1850e = this.f1848c ? ((AbstractC8194tm) this.f1851f).mo2769g() : ((AbstractC8194tm) this.f1851f).mo2773k();
    }

    /* renamed from: c */
    public void m1171c(int i, View view) {
        if (this.f1848c) {
            int mo2764b = ((AbstractC8194tm) this.f1851f).mo2764b(view);
            AbstractC8194tm abstractC8194tm = (AbstractC8194tm) this.f1851f;
            this.f1850e = (Integer.MIN_VALUE == abstractC8194tm.f57987a ? 0 : abstractC8194tm.mo2774l() - abstractC8194tm.f57987a) + mo2764b;
        } else {
            this.f1850e = ((AbstractC8194tm) this.f1851f).mo2767e(view);
        }
        this.f1847b = i;
    }

    /* renamed from: d */
    public void m1172d(int i, View view) {
        AbstractC8194tm abstractC8194tm = (AbstractC8194tm) this.f1851f;
        int mo2774l = Integer.MIN_VALUE == abstractC8194tm.f57987a ? 0 : abstractC8194tm.mo2774l() - abstractC8194tm.f57987a;
        if (mo2774l >= 0) {
            m1171c(i, view);
            return;
        }
        this.f1847b = i;
        if (!this.f1848c) {
            int mo2767e = ((AbstractC8194tm) this.f1851f).mo2767e(view);
            int mo2773k = mo2767e - ((AbstractC8194tm) this.f1851f).mo2773k();
            this.f1850e = mo2767e;
            if (mo2773k > 0) {
                int mo2769g = (((AbstractC8194tm) this.f1851f).mo2769g() - Math.min(0, (((AbstractC8194tm) this.f1851f).mo2769g() - mo2774l) - ((AbstractC8194tm) this.f1851f).mo2764b(view))) - (((AbstractC8194tm) this.f1851f).mo2765c(view) + mo2767e);
                if (mo2769g < 0) {
                    this.f1850e -= Math.min(mo2773k, -mo2769g);
                    return;
                }
                return;
            }
            return;
        }
        int mo2769g2 = (((AbstractC8194tm) this.f1851f).mo2769g() - mo2774l) - ((AbstractC8194tm) this.f1851f).mo2764b(view);
        this.f1850e = ((AbstractC8194tm) this.f1851f).mo2769g() - mo2769g2;
        if (mo2769g2 > 0) {
            int mo2765c = this.f1850e - ((AbstractC8194tm) this.f1851f).mo2765c(view);
            int mo2773k2 = ((AbstractC8194tm) this.f1851f).mo2773k();
            int min = mo2765c - (Math.min(((AbstractC8194tm) this.f1851f).mo2767e(view) - mo2773k2, 0) + mo2773k2);
            if (min < 0) {
                this.f1850e = Math.min(mo2769g2, -min) + this.f1850e;
            }
        }
    }

    /* renamed from: e */
    public boolean m1173e(int i) {
        if (!this.f1848c) {
            return false;
        }
        this.f1850e -= i;
        this.f1848c = false;
        this.f1849d = true;
        return true;
    }

    /* renamed from: f */
    public final void m1174f() {
        switch (this.f1846a) {
            case 0:
                this.f1847b = -1;
                this.f1850e = Integer.MIN_VALUE;
                this.f1848c = false;
                this.f1849d = false;
                break;
            default:
                this.f1848c = false;
                this.f1849d = false;
                break;
        }
    }

    /* renamed from: g */
    public void m1175g(int i) {
        Assertions.checkState(!this.f1848c);
        boolean z = i == this.f1847b;
        this.f1848c = z;
        if (z) {
            this.f1850e = 3;
            this.f1849d = false;
        }
    }

    public String toString() {
        switch (this.f1846a) {
            case 0:
                StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
                sb.append(this.f1847b);
                sb.append(", mCoordinate=");
                sb.append(this.f1850e);
                sb.append(", mLayoutFromEnd=");
                sb.append(this.f1848c);
                sb.append(", mValid=");
                return GD0.m2532n(sb, this.f1849d, '}');
            default:
                return super.toString();
        }
    }

    public CO0() {
        m1174f();
    }
}
