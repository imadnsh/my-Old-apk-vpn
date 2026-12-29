package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* renamed from: vf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C8318vf extends ImageView {

    /* renamed from: a */
    public final C1306Te f59234a;

    /* renamed from: b */
    public final C0473H9 f59235b;

    /* renamed from: c */
    public boolean f59236c;

    public C8318vf(Context context) {
        this(context, null, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1306Te c1306Te = this.f59234a;
        if (c1306Te != null) {
            c1306Te.m7040a();
        }
        C0473H9 c0473h9 = this.f59235b;
        if (c0473h9 != null) {
            c0473h9.m2987c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1306Te c1306Te = this.f59234a;
        if (c1306Te != null) {
            return c1306Te.m7043d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1306Te c1306Te = this.f59234a;
        if (c1306Te != null) {
            return c1306Te.m7044e();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C7923pu c7923pu;
        C0473H9 c0473h9 = this.f59235b;
        if (c0473h9 == null || (c7923pu = (C7923pu) c0473h9.f5505d) == null) {
            return null;
        }
        return (ColorStateList) c7923pu.f55172c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C7923pu c7923pu;
        C0473H9 c0473h9 = this.f59235b;
        if (c0473h9 == null || (c7923pu = (C7923pu) c0473h9.f5505d) == null) {
            return null;
        }
        return (PorterDuff.Mode) c7923pu.f55173d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f59235b.f5504c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1306Te c1306Te = this.f59234a;
        if (c1306Te != null) {
            c1306Te.m7049j();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1306Te c1306Te = this.f59234a;
        if (c1306Te != null) {
            c1306Te.m7050k(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0473H9 c0473h9 = this.f59235b;
        if (c0473h9 != null) {
            c0473h9.m2987c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0473H9 c0473h9 = this.f59235b;
        if (c0473h9 != null && drawable != null && !this.f59236c) {
            c0473h9.f5503b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c0473h9 != null) {
            c0473h9.m2987c();
            if (this.f59236c) {
                return;
            }
            ImageView imageView = (ImageView) c0473h9.f5504c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c0473h9.f5503b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.f59236c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        C0473H9 c0473h9 = this.f59235b;
        if (c0473h9 != null) {
            ImageView imageView = (ImageView) c0473h9.f5504c;
            if (i != 0) {
                Drawable m33386y = AbstractC12602pe0.m33386y(i, imageView.getContext());
                if (m33386y != null) {
                    AbstractC1493WW.m7952a(m33386y);
                }
                imageView.setImageDrawable(m33386y);
            } else {
                imageView.setImageDrawable(null);
            }
            c0473h9.m2987c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0473H9 c0473h9 = this.f59235b;
        if (c0473h9 != null) {
            c0473h9.m2987c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1306Te c1306Te = this.f59234a;
        if (c1306Te != null) {
            c1306Te.m7053n(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1306Te c1306Te = this.f59234a;
        if (c1306Te != null) {
            c1306Te.m7054o(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0473H9 c0473h9 = this.f59235b;
        if (c0473h9 != null) {
            if (((C7923pu) c0473h9.f5505d) == null) {
                c0473h9.f5505d = new C7923pu();
            }
            C7923pu c7923pu = (C7923pu) c0473h9.f5505d;
            c7923pu.f55172c = colorStateList;
            c7923pu.f55171b = true;
            c0473h9.m2987c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0473H9 c0473h9 = this.f59235b;
        if (c0473h9 != null) {
            if (((C7923pu) c0473h9.f5505d) == null) {
                c0473h9.f5505d = new C7923pu();
            }
            C7923pu c7923pu = (C7923pu) c0473h9.f5505d;
            c7923pu.f55173d = mode;
            c7923pu.f55170a = true;
            c0473h9.m2987c();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8318vf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC9899Xb2.m8229a(context);
        this.f59236c = false;
        R92.m6255a(this, getContext());
        C1306Te c1306Te = new C1306Te(this);
        this.f59234a = c1306Te;
        c1306Te.m7047h(attributeSet, i);
        C0473H9 c0473h9 = new C0473H9(this);
        this.f59235b = c0473h9;
        c0473h9.m3000s(attributeSet, i);
    }
}
