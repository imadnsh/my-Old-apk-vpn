package com.ironsource;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C11411iI1;

/* renamed from: com.ironsource.Wd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3695Wd {

    /* renamed from: a */
    public static final a f30141a = new a(null);

    /* renamed from: com.ironsource.Wd$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final View m20085a(Context context, String str, InterfaceC5131m9 interfaceC5131m9) {
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(interfaceC5131m9, "imageLoader");
            if (str == null) {
                return m20084a(context);
            }
            Object mo22256a = interfaceC5131m9.mo22256a(str);
            if (mo22256a instanceof C11411iI1) {
                mo22256a = null;
            }
            Drawable drawable = (Drawable) mo22256a;
            if (drawable == null) {
                return m20084a(context);
            }
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(drawable);
            return imageView;
        }

        private a() {
        }

        /* renamed from: a */
        private static final GradientDrawable m20083a() {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(Color.parseColor("#000000"));
            return gradientDrawable;
        }

        /* renamed from: a */
        private final View m20084a(Context context) {
            TextView textView = new TextView(context);
            textView.setText("i");
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setTextSize(15.0f);
            textView.setBackground(m20083a());
            textView.setAlpha(0.2f);
            textView.setPadding(21, 0, 21, 0);
            textView.setTextColor(Color.parseColor("#FFFFFF"));
            return textView;
        }
    }
}
