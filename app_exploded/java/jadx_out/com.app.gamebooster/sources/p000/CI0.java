package p000;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CI0 extends Paint {

    /* renamed from: a */
    public final /* synthetic */ int f1778a;

    /* renamed from: a */
    private final void m1141a(LocaleList localeList) {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i) {
        switch (this.f1778a) {
            case 0:
                if (Build.VERSION.SDK_INT >= 30) {
                    super.setAlpha(AbstractC14135z01.m36260c(i));
                    break;
                } else {
                    setColor((AbstractC14135z01.m36260c(i) << 24) | (getColor() & 16777215));
                    break;
                }
            default:
                super.setAlpha(i);
                break;
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
        switch (this.f1778a) {
            case 0:
                break;
            default:
                super.setTextLocales(localeList);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CI0(int i, int i2) {
        super(i);
        this.f1778a = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CI0(PorterDuff.Mode mode) {
        super(1);
        this.f1778a = 0;
        setXfermode(new PorterDuffXfermode(mode));
    }
}
