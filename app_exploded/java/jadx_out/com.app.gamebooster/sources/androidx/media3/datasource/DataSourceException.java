package androidx.media3.datasource;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class DataSourceException extends IOException {

    /* renamed from: b */
    public static final /* synthetic */ int f21178b = 0;

    /* renamed from: a */
    public final int f21179a;

    public DataSourceException(int i) {
        this.f21179a = i;
    }

    public DataSourceException(Exception exc, int i) {
        super(exc);
        this.f21179a = i;
    }

    public DataSourceException(String str, int i) {
        super(str);
        this.f21179a = i;
    }

    public DataSourceException(int i, String str, Exception exc) {
        super(str, exc);
        this.f21179a = i;
    }
}
