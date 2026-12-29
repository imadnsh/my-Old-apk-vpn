package androidx.media3.datasource;

import java.util.Map;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {

    /* renamed from: d */
    public final int f21181d;

    /* renamed from: e */
    public final Map f21182e;

    public HttpDataSource$InvalidResponseCodeException(int i, DataSourceException dataSourceException, Map map) {
        super(2004, dataSourceException, AbstractC9327Mm1.m4805l(i, "Response code: "));
        this.f21181d = i;
        this.f21182e = map;
    }
}
