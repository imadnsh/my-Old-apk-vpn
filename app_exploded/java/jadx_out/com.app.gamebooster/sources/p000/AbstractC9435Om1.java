package p000;

import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/* renamed from: Om1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC9435Om1 extends AbstractC11621je0 {
    /* renamed from: i0 */
    public static List m5376i0(Path path) {
        AbstractC10379bz0.m10865q(path, "<this>");
        DirectoryStream<Path> newDirectoryStream = Files.newDirectoryStream(path, "*");
        try {
            AbstractC10379bz0.m10862n(newDirectoryStream);
            List m34825u1 = AbstractC8207tz.m34825u1(newDirectoryStream);
            newDirectoryStream.close();
            return m34825u1;
        } finally {
        }
    }
}
