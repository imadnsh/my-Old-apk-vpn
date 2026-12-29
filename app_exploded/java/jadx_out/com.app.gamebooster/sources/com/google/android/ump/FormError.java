package com.google.android.ump;

import androidx.annotation.RecentlyNonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class FormError {

    /* renamed from: a */
    public final int f27313a;

    /* renamed from: b */
    public final String f27314b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
        public static final int INTERNAL_ERROR = 1;
        public static final int INTERNET_ERROR = 2;
        public static final int INVALID_OPERATION = 3;
        public static final int TIME_OUT = 4;
    }

    public FormError(int i, @RecentlyNonNull String str) {
        this.f27313a = i;
        this.f27314b = str;
    }

    public int getErrorCode() {
        return this.f27313a;
    }

    @RecentlyNonNull
    public String getMessage() {
        return this.f27314b;
    }
}
