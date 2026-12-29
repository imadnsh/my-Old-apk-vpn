package p000;

import android.R;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;

/* renamed from: vw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8336vw extends AbstractC13332u40 {

    /* renamed from: q */
    public final /* synthetic */ Chip f59410q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8336vw(Chip chip, Chip chip2) {
        super(chip2);
        this.f59410q = chip;
    }

    @Override // p000.AbstractC13332u40
    /* renamed from: n */
    public final int mo3760n(float f, float f2) {
        RectF closeIconTouchBounds;
        Rect rect = Chip.f27081w;
        Chip chip = this.f59410q;
        if (!chip.m16438d()) {
            return 0;
        }
        closeIconTouchBounds = chip.getCloseIconTouchBounds();
        return closeIconTouchBounds.contains(f, f2) ? 1 : 0;
    }

    @Override // p000.AbstractC13332u40
    /* renamed from: o */
    public final void mo3761o(ArrayList arrayList) {
        C8468xw c8468xw;
        arrayList.add(0);
        Rect rect = Chip.f27081w;
        Chip chip = this.f59410q;
        if (!chip.m16438d() || (c8468xw = chip.f27084e) == null || !c8468xw.f60785U || chip.f27087h == null) {
            return;
        }
        arrayList.add(1);
    }

    @Override // p000.AbstractC13332u40
    /* renamed from: s */
    public final boolean mo3762s(int i, int i2) {
        boolean z = false;
        if (i2 == 16) {
            Chip chip = this.f59410q;
            if (i == 0) {
                return chip.performClick();
            }
            if (i == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.f27087h;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z = true;
                }
                if (chip.f27098s) {
                    chip.f27097r.m34848x(1, 1);
                }
            }
        }
        return z;
    }

    @Override // p000.AbstractC13332u40
    /* renamed from: t */
    public final void mo34846t(C1592Y2 c1592y2) {
        Chip chip = this.f59410q;
        C8468xw c8468xw = chip.f27084e;
        c1592y2.m8370m(c8468xw != null && c8468xw.f60791a0);
        c1592y2.m8372o(chip.isClickable());
        c1592y2.m8371n(chip.getAccessibilityClassName());
        c1592y2.m8379v(chip.getText());
    }

    @Override // p000.AbstractC13332u40
    /* renamed from: u */
    public final void mo3763u(int i, C1592Y2 c1592y2) {
        Rect closeIconTouchBoundsInt;
        if (i != 1) {
            c1592y2.m8375r("");
            c1592y2.m8368k(Chip.f27081w);
            return;
        }
        Chip chip = this.f59410q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            c1592y2.m8375r(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            c1592y2.m8375r(chip.getContext().getString(2131952059, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        closeIconTouchBoundsInt = chip.getCloseIconTouchBoundsInt();
        c1592y2.m8368k(closeIconTouchBoundsInt);
        c1592y2.m8361b(C1267T2.f14329g);
        c1592y2.f18207a.setEnabled(chip.isEnabled());
        c1592y2.m8371n(Button.class.getName());
    }

    @Override // p000.AbstractC13332u40
    /* renamed from: v */
    public final void mo3764v(int i, boolean z) {
        Chip chip = this.f59410q;
        if (i == 1) {
            chip.f27092m = z;
        }
        C8468xw c8468xw = chip.f27084e;
        boolean z2 = chip.f27092m;
        boolean z3 = false;
        if (c8468xw.f60786V != null) {
            z3 = c8468xw.m35915U(z2 ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : C8468xw.f60755P0);
        }
        if (z3) {
            chip.refreshDrawableState();
        }
    }
}
