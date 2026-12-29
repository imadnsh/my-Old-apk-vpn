package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.applovin.impl.DialogC2736r;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C2912R;

/* renamed from: com.applovin.impl.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class DialogC2736r extends Dialog {

    /* renamed from: a */
    private ViewGroup f25340a;

    /* renamed from: b */
    private AppLovinSdkUtils.Size f25341b;

    /* renamed from: c */
    private Activity f25342c;

    /* renamed from: d */
    private RelativeLayout f25343d;

    public DialogC2736r(ViewGroup viewGroup, AppLovinSdkUtils.Size size, Activity activity) {
        super(activity, R.style.Theme.Translucent.NoTitleBar);
        this.f25340a = viewGroup;
        this.f25341b = size;
        this.f25342c = activity;
        requestWindowFeature(1);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.f25343d.removeView(this.f25340a);
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AppLovinSdkUtils.dpToPx(this.f25342c, this.f25341b.getWidth()), AppLovinSdkUtils.dpToPx(this.f25342c, this.f25341b.getHeight()));
        layoutParams.addRule(13);
        this.f25340a.setLayoutParams(layoutParams);
        int dpToPx = AppLovinSdkUtils.dpToPx(this.f25342c, 60);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dpToPx, dpToPx);
        layoutParams2.addRule(14);
        layoutParams2.addRule(12);
        ImageButton imageButton = new ImageButton(this.f25342c);
        imageButton.setLayoutParams(layoutParams2);
        imageButton.setImageDrawable(this.f25342c.getResources().getDrawable(C2912R.drawable.applovin_ic_x_mark));
        imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageButton.setColorFilter(-1);
        imageButton.setBackground(null);
        final int i = 0;
        imageButton.setOnClickListener(new View.OnClickListener(this) { // from class: KA2

            /* renamed from: b */
            public final /* synthetic */ DialogC2736r f7724b;

            {
                this.f7724b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        this.f7724b.m13901a(view);
                        break;
                    default:
                        this.f7724b.m13903b(view);
                        break;
                }
            }
        });
        RelativeLayout relativeLayout = new RelativeLayout(this.f25342c);
        this.f25343d = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f25343d.setBackgroundColor(Integer.MIN_VALUE);
        this.f25343d.addView(imageButton);
        this.f25343d.addView(this.f25340a);
        final int i2 = 1;
        this.f25343d.setOnClickListener(new View.OnClickListener(this) { // from class: KA2

            /* renamed from: b */
            public final /* synthetic */ DialogC2736r f7724b;

            {
                this.f7724b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        this.f7724b.m13901a(view);
                        break;
                    default:
                        this.f7724b.m13903b(view);
                        break;
                }
            }
        });
        setContentView(this.f25343d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13901a(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m13903b(View view) {
        dismiss();
    }
}
