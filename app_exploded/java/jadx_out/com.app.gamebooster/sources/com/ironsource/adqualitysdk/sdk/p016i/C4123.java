package com.ironsource.adqualitysdk.sdk.p016i;

import android.util.Log;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Һ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4123 {

    /* renamed from: ﭖ */
    public static final String f31872 = StringFog.decrypt("xmzG\n", "iEOHSyHn0Gk=\n");

    /* renamed from: ﮐ */
    public boolean f31877;

    /* renamed from: ﺙ */
    public String f31880;

    /* renamed from: ﻏ */
    public String f31881;

    /* renamed from: ﻐ */
    public String f31882;

    /* renamed from: ﻛ */
    public String f31883;

    /* renamed from: ｋ */
    public String f31884;

    /* renamed from: ﾇ */
    public String f31885;

    /* renamed from: ﾒ */
    public String f31886;

    /* renamed from: ﱡ */
    public EnumC4125 f31879 = EnumC4125.f31894;

    /* renamed from: ﱟ */
    public EnumC4132 f31878 = EnumC4132.f31909;

    /* renamed from: ﮌ */
    public long f31876 = 0;

    /* renamed from: ﮉ */
    public long f31875 = 0;

    /* renamed from: ﭸ */
    public long f31874 = 0;

    /* renamed from: ﭴ */
    public long f31873 = -1;

    public C4123(String str) {
        this.f31886 = str;
        this.f31885 = str;
    }

    /* renamed from: ﾒ */
    public final void m20658(EnumC4125 enumC4125) {
        String str;
        String str2;
        this.f31879 = enumC4125;
        EnumC4125 enumC41252 = EnumC4125.f31889;
        if (enumC4125 != enumC41252) {
            this.f31878 = EnumC4132.f31909;
        }
        int ordinal = enumC4125.ordinal();
        if (ordinal == 1) {
            this.f31876 = System.currentTimeMillis();
            return;
        }
        if (ordinal == 2) {
            this.f31875 = System.currentTimeMillis();
            return;
        }
        if (ordinal == 3) {
            this.f31874 = System.currentTimeMillis();
        } else if (ordinal != 4 && ordinal != 5) {
            return;
        }
        if (this.f31885.equals(StringFog.decrypt("Ts6vtZWwnA==\n", "GavN4/zV69g=\n"))) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(StringFog.decrypt("U1bJ/kCnrr5TVsn+QKej\n", "fnvk022Kg5M=\n"));
        sb3.append(this.f31885);
        String m20998 = AbstractC4697.m20998("2WnZmV5kQN+WeJY=\n", "+Qq29zABI6s=\n", sb3);
        if (this.f31884 != null) {
            m20998 = AbstractC0804Lz.m4595l(this.f31884, " ", AbstractC8323vk.m35205p(m20998));
        }
        StringBuilder m35205p = AbstractC8323vk.m35205p(m20998);
        m35205p.append(StringFog.decrypt("6DAPebpkbMroMA95umQ=\n", "xR0iVJdJQec=\n"));
        sb2.append(m35205p.toString());
        sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(sb2.toString());
        String str3 = null;
        if (this.f31885 == null || (str2 = this.f31883) == null) {
            str = null;
        } else {
            if (str2.equals(f31872) && this.f31879 != EnumC4125.f31890) {
                str2 = StringFog.decrypt("/RppqaG95H7bEHk=\n", "s3UdicfYkB0=\n");
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f31885);
            str = AbstractC4070.m20645("J1dJA/obxMV0bWIm4E0=\n", "BwQNSNptobc=\n", sb4, str2);
        }
        if (str != null) {
            sb.append(str.concat(IOUtils.LINE_SEPARATOR_UNIX));
        }
        if (this.f31882 != null && this.f31881 != null) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(StringFog.decrypt("rzcNc9Lnrb2VHCggpPGqvowcNCfh5uXu\n", "/HNGU4SC384=\n"));
            MA2.m4668q(this.f31882, "Fq7A\n", sb5, "NoPg89oQors=\n");
            sb5.append(this.f31881);
            str3 = sb5.toString();
        }
        if (str3 != null) {
            sb.append(str3.concat(IOUtils.LINE_SEPARATOR_UNIX));
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(StringFog.decrypt("03WHHTnEd00=\n", "gAHmaUy3TW0=\n"));
        EnumC4125 enumC41253 = this.f31879;
        sb6.append(enumC41253 == enumC41252 ? StringFog.decrypt("3CfqnfG31Q==\n", "i2a407j5kpg=\n") : enumC41253.name());
        sb6.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(sb6.toString());
        EnumC4125 enumC41254 = this.f31879;
        if (enumC41254 == EnumC4125.f31891 || enumC41254 == EnumC4125.f31890) {
            String decrypt = StringFog.decrypt("Iuynpizi9hsa27KY\n", "Y4j2002On28=\n");
            AbstractC4050.m20628(decrypt, decrypt, sb.toString(), true);
            return;
        }
        String m20657 = m20657(this.f31878);
        if (m20657 != null) {
            sb.append(StringFog.decrypt("t7dcSQzMM+Da\n", "+tIvOm2rVto=\n") + m20657);
        }
        String sb7 = sb.toString();
        String decrypt2 = StringFog.decrypt("bAIc+Eyd0c1UNQnG\n", "LWZNjS3xuLk=\n");
        if (AbstractC4050.m20622()) {
            Log.w(AbstractC4050.m20624(decrypt2), sb7);
        } else if (AbstractC4050.m20623().shouldPrintLog(ISAdQualityLogLevel.WARNING)) {
            Log.w(AbstractC4050.m20624(decrypt2), sb7);
        }
    }

    /* renamed from: ﾒ */
    public final String m20657(EnumC4132 enumC4132) {
        if (enumC4132 == null) {
            return null;
        }
        switch (enumC4132.ordinal()) {
            case 1:
                return String.format(StringFog.decrypt("vXg6LMZBcXj9eWk2zURxK+sraDrTXzh8/Xg6FvFrNV/tanY21lNxXdxAOinHWCJn92U6etEKPny4\nZX8ox1g=\n", "mAsaX6IqUQ4=\n"), this.f31885, this.f31883, this.f31880);
            case 2:
                return String.format(StringFog.decrypt("5IgMyrEYGKGkiV/wmj0Y8rLbRerVPVej4YJJ7dUgTaexlF7tkDcYtbjbWPGQc1u4r5VJ+oE8Sg==\n", "wfssmfVTONc=\n"), this.f31885, this.f31883);
            case 3:
                return StringFog.decrypt("Wa/0uLagCBZw7vS6urBBA3On57Hzp0cMcav+oLy2\n", "H86d1NPEKGI=\n");
            case 4:
                return StringFog.decrypt("5zX485cUEUzOdPLtlxFFXYE3/vGcFVJMziY=\n", "oVSRn/JwMTg=\n");
            case 5:
                return StringFog.decrypt("cngBcSExryBbOQ54MDbndFd2BnMhNvs7Rg==\n", "NBloHURVj1Q=\n");
            case 6:
                return StringFog.decrypt("6OAFtHduTTLY/By1ajlMcd77HKh9fQ==\n", "vY5u2hgZIxI=\n");
            case 7:
                return StringFog.decrypt("A4yckzDXXss/ipOENscR2nCNjsE73AqIIoGchSw=\n", "UOT94VWzfqg=\n");
            default:
                return null;
        }
    }
}
