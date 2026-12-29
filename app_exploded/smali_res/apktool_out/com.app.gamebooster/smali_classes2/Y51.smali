.class public abstract LY51;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsProvider;


# static fields
.field public static b:Z

.field public static final c:LPs;

.field public static final d:LPs;

.field public static final e:Lv9;

.field public static final f:Lv9;

.field public static final g:LpV;

.field public static final h:LpV;

.field public static final i:[J

.field public static final j:[I


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, LPs;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, LPs;-><init>(I)V

    sput-object v0, LY51;->c:LPs;

    new-instance v0, LPs;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LPs;-><init>(I)V

    sput-object v0, LY51;->d:LPs;

    new-instance v0, Lv9;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lv9;-><init>(I)V

    sput-object v0, LY51;->e:Lv9;

    new-instance v0, Lv9;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lv9;-><init>(I)V

    sput-object v0, LY51;->f:Lv9;

    new-instance v0, LpV;

    const-string v1, "NULL"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, LY51;->g:LpV;

    new-instance v0, LpV;

    const-string v1, "UNINITIALIZED"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, LY51;->h:LpV;

    const/4 v0, 0x0

    new-array v0, v0, [J

    sput-object v0, LY51;->i:[J

    const/16 v0, 0x50

    const/16 v1, 0xa0

    const/16 v2, 0x14

    const/16 v3, 0x28

    filled-new-array {v2, v3, v0, v1, v1}, [I

    move-result-object v0

    sput-object v0, LY51;->j:[I

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LY51;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static A(IIII)J
    .locals 4

    const v0, 0x3fffe

    invoke-static {p0, v0}, Ljava/lang/Math;->min(II)I

    move-result p0

    const v1, 0x7fffffff

    if-ne p1, v1, :cond_0

    move p1, v1

    goto :goto_0

    :cond_0
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    move-result p1

    :goto_0
    if-ne p1, v1, :cond_1

    move v2, p0

    goto :goto_1

    :cond_1
    move v2, p1

    :goto_1
    const/16 v3, 0x1fff

    if-ge v2, v3, :cond_2

    goto :goto_2

    :cond_2
    const/16 v0, 0x7fff

    if-ge v2, v0, :cond_3

    const v0, 0xfffe

    goto :goto_2

    :cond_3
    const v0, 0xffff

    if-ge v2, v0, :cond_4

    const/16 v0, 0x7ffe

    goto :goto_2

    :cond_4
    const v0, 0x3ffff

    if-ge v2, v0, :cond_6

    const/16 v0, 0x1ffe

    :goto_2
    if-ne p3, v1, :cond_5

    goto :goto_3

    :cond_5
    invoke-static {v0, p3}, Ljava/lang/Math;->min(II)I

    move-result v1

    :goto_3
    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    invoke-static {p0, p1, p2, v1}, LtE;->a(IIII)J

    move-result-wide p0

    return-wide p0

    :cond_6
    invoke-static {v2}, LtE;->l(I)Ljava/lang/Void;

    new-instance p0, Lkotlin/KotlinNothingValueException;

    invoke-direct {p0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p0
.end method

.method public static final B(ILc3;Ljb0;LiE1;)Z
    .locals 8

    invoke-static {p0, p1, p2, p3}, LY51;->N(ILc3;Ljb0;LiE1;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    invoke-static {p2}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v0

    invoke-interface {v0}, LJj1;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    invoke-virtual {v0}, LVa0;->f()Ljb0;

    move-result-object v2

    new-instance v1, LEL;

    const/4 v7, 0x2

    move v5, p0

    move-object v6, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v1 .. v7}, LEL;-><init>(Ljb0;Ljb0;Ljava/lang/Object;ILc3;I)V

    invoke-static {v3, v5, v1}, LyB2;->Y(Ljb0;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static final C(Landroid/content/Context;)Ljava/lang/String;
    .locals 4

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/io/File;

    new-instance v1, Ljava/io/File;

    new-instance v2, Ljava/io/File;

    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object p0

    const-string v3, "onesignal"

    invoke-direct {v2, p0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    const-string p0, "otel"

    invoke-direct {v1, v2, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    const-string p0, "crashes"

    invoke-direct {v0, v1, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p0

    const-string v0, "getPath(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final D(LSy0;)LeK1;
    .locals 1

    invoke-interface {p0}, LSy0;->t()Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, LeK1;

    if-eqz v0, :cond_0

    check-cast p0, LeK1;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final E(LeK1;)F
    .locals 0

    if-eqz p0, :cond_0

    iget p0, p0, LeK1;->a:F

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final F(II)I
    .locals 0

    shr-int/2addr p0, p1

    and-int/lit8 p0, p0, 0x1f

    return p0
.end method

.method public static final G(LiE1;LiE1;LiE1;I)Z
    .locals 2

    invoke-static {p3, p0, p2}, LY51;->H(ILiE1;LiE1;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {p3, p1, p2}, LY51;->H(ILiE1;LiE1;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p2, p0, p1, p3}, LY51;->h(LiE1;LiE1;LiE1;I)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    invoke-static {p2, p1, p0, p3}, LY51;->h(LiE1;LiE1;LiE1;I)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_1

    :cond_3
    invoke-static {p3, p2, p0}, LY51;->I(ILiE1;LiE1;)J

    move-result-wide v0

    invoke-static {p3, p2, p1}, LY51;->I(ILiE1;LiE1;)J

    move-result-wide p0

    cmp-long p0, v0, p0

    if-gez p0, :cond_4

    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_4
    :goto_1
    const/4 p0, 0x0

    return p0
.end method

.method public static final H(ILiE1;LiE1;)Z
    .locals 3

    const/4 v0, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne p0, v0, :cond_2

    iget p0, p2, LiE1;->c:F

    iget p2, p2, LiE1;->a:F

    iget v0, p1, LiE1;->c:F

    cmpl-float p0, p0, v0

    if-gtz p0, :cond_0

    cmpl-float p0, p2, v0

    if-ltz p0, :cond_1

    :cond_0
    iget p0, p1, LiE1;->a:F

    cmpl-float p0, p2, p0

    if-lez p0, :cond_1

    return v2

    :cond_1
    return v1

    :cond_2
    const/4 v0, 0x4

    if-ne p0, v0, :cond_5

    iget p0, p2, LiE1;->a:F

    iget p2, p2, LiE1;->c:F

    iget v0, p1, LiE1;->a:F

    cmpg-float p0, p0, v0

    if-ltz p0, :cond_3

    cmpg-float p0, p2, v0

    if-gtz p0, :cond_4

    :cond_3
    iget p0, p1, LiE1;->c:F

    cmpg-float p0, p2, p0

    if-gez p0, :cond_4

    return v2

    :cond_4
    return v1

    :cond_5
    const/4 v0, 0x5

    if-ne p0, v0, :cond_8

    iget p0, p2, LiE1;->d:F

    iget p2, p2, LiE1;->b:F

    iget v0, p1, LiE1;->d:F

    cmpl-float p0, p0, v0

    if-gtz p0, :cond_6

    cmpl-float p0, p2, v0

    if-ltz p0, :cond_7

    :cond_6
    iget p0, p1, LiE1;->b:F

    cmpl-float p0, p2, p0

    if-lez p0, :cond_7

    return v2

    :cond_7
    return v1

    :cond_8
    const/4 v0, 0x6

    if-ne p0, v0, :cond_b

    iget p0, p2, LiE1;->b:F

    iget p2, p2, LiE1;->d:F

    iget v0, p1, LiE1;->b:F

    cmpg-float p0, p0, v0

    if-ltz p0, :cond_9

    cmpg-float p0, p2, v0

    if-gtz p0, :cond_a

    :cond_9
    iget p0, p1, LiE1;->d:F

    cmpg-float p0, p2, p0

    if-gez p0, :cond_a

    return v2

    :cond_a
    return v1

    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This function should only be used for 2-D focus search"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final I(ILiE1;LiE1;)J
    .locals 8

    const-string v0, "This function should only be used for 2-D focus search"

    const/4 v1, 0x6

    const/4 v2, 0x5

    const/4 v3, 0x4

    const/4 v4, 0x3

    if-ne p0, v4, :cond_0

    iget v5, p1, LiE1;->a:F

    iget v6, p2, LiE1;->c:F

    :goto_0
    sub-float/2addr v5, v6

    goto :goto_1

    :cond_0
    if-ne p0, v3, :cond_1

    iget v5, p2, LiE1;->a:F

    iget v6, p1, LiE1;->c:F

    goto :goto_0

    :cond_1
    if-ne p0, v2, :cond_2

    iget v5, p1, LiE1;->b:F

    iget v6, p2, LiE1;->d:F

    goto :goto_0

    :cond_2
    if-ne p0, v1, :cond_8

    iget v5, p2, LiE1;->b:F

    iget v6, p1, LiE1;->d:F

    goto :goto_0

    :goto_1
    const/4 v6, 0x0

    cmpg-float v7, v5, v6

    if-gez v7, :cond_3

    move v5, v6

    :cond_3
    float-to-long v5, v5

    const/4 v7, 0x2

    if-ne p0, v4, :cond_4

    goto :goto_2

    :cond_4
    if-ne p0, v3, :cond_5

    :goto_2
    iget p0, p1, LiE1;->b:F

    iget p1, p1, LiE1;->d:F

    sub-float/2addr p1, p0

    int-to-float v0, v7

    div-float/2addr p1, v0

    add-float/2addr p1, p0

    iget p0, p2, LiE1;->b:F

    iget p2, p2, LiE1;->d:F

    :goto_3
    sub-float/2addr p2, p0

    div-float/2addr p2, v0

    add-float/2addr p2, p0

    sub-float/2addr p1, p2

    goto :goto_5

    :cond_5
    if-ne p0, v2, :cond_6

    goto :goto_4

    :cond_6
    if-ne p0, v1, :cond_7

    :goto_4
    iget p0, p1, LiE1;->a:F

    iget p1, p1, LiE1;->c:F

    sub-float/2addr p1, p0

    int-to-float v0, v7

    div-float/2addr p1, v0

    add-float/2addr p1, p0

    iget p0, p2, LiE1;->a:F

    iget p2, p2, LiE1;->c:F

    goto :goto_3

    :goto_5
    float-to-long p0, p1

    const/16 p2, 0xd

    int-to-long v0, p2

    mul-long/2addr v0, v5

    mul-long/2addr v0, v5

    mul-long/2addr p0, p0

    add-long/2addr p0, v0

    return-wide p0

    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static J(Landroid/content/Context;)Z
    .locals 5

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    const/high16 v1, 0x400000

    and-int/2addr v0, v1

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    const-string v0, "RCTI18nUtil_forceRTL"

    const-string v2, "com.facebook.react.modules.i18nmanager.I18nUtil"

    invoke-virtual {p0, v2, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v3

    invoke-interface {v3, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    const/4 v3, 0x1

    if-nez v0, :cond_1

    const-string v0, "FORCE_RTL_FOR_TESTING"

    const-string v4, "false"

    invoke-static {v0, v4}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v4, "true"

    invoke-static {v0, v4, v3}, LE12;->m0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "RCTI18nUtil_allowRTL"

    invoke-virtual {p0, v2, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0, v0, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    if-eqz p0, :cond_2

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object p0

    invoke-static {p0}, Landroid/text/TextUtils;->getLayoutDirectionFromLocale(Ljava/util/Locale;)I

    move-result p0

    if-ne p0, v3, :cond_2

    :cond_1
    :goto_0
    return v3

    :cond_2
    return v1
.end method

.method public static K(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lcom/facebook/react/common/DebugServerException;
    .locals 2

    const-string v0, "url"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extra"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p0

    sget v0, Lcom/facebook/react/common/DebugServerException;->a:I

    invoke-virtual {p0}, Landroid/net/Uri;->getPort()I

    move-result p0

    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    const-string v0, "\n\nTry the following to fix the issue:\n\\u2022 Ensure that Metro is running\n\\u2022 Ensure that your device/emulator is connected to your machine and has USB debugging enabled - run \'adb devices\' to see a list of connected devices\n\\u2022 Ensure Airplane Mode is disabled\n\\u2022 If you\'re on a physical device connected to the same machine, run \'adb reverse tcp:<PORT> tcp:<PORT> to forward requests from your device\n\\u2022 If your device is on the same Wi-Fi network, set \'Debug server host & port for device\' in \'Dev settings\' to your machine\'s IP address and the port of the local dev server - e.g. 10.0.1.1:<PORT>\n\n"

    const-string v1, "<PORT>"

    invoke-static {v0, v1, p0}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Lcom/facebook/react/common/DebugServerException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "detailMessage"

    invoke-static {p0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, p0, p3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public static final L(Ljava/lang/String;)J
    .locals 10

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-lez v0, :cond_0

    const-string v3, "+-"

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-static {v3, v4}, Lx12;->z0(Ljava/lang/CharSequence;C)Z

    move-result v3

    if-eqz v3, :cond_0

    move v3, v1

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    sub-int v4, v0, v3

    const/16 v5, 0x3a

    const/16 v6, 0x30

    const/16 v7, 0x10

    if-le v4, v7, :cond_5

    move v4, v3

    :goto_1
    if-ge v3, v0, :cond_3

    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v8

    if-ne v8, v6, :cond_1

    if-ne v4, v3, :cond_2

    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_1
    const/16 v9, 0x31

    if-gt v9, v8, :cond_5

    if-ge v8, v5, :cond_5

    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_3
    sub-int v3, v0, v4

    if-le v3, v7, :cond_5

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result p0

    const/16 v0, 0x2d

    if-ne p0, v0, :cond_4

    const-wide/high16 v0, -0x8000000000000000L

    return-wide v0

    :cond_4
    const-wide v0, 0x7fffffffffffffffL

    return-wide v0

    :cond_5
    const-string v3, "+"

    invoke-static {p0, v3, v2}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_6

    if-le v0, v1, :cond_6

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    if-gt v6, v0, :cond_6

    if-ge v0, v5, :cond_6

    invoke-static {v1, p0}, Lx12;->A0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0

    return-wide v0

    :cond_6
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0

    return-wide v0
.end method

.method public static final M(LTs;LbA0;)LSK0;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationsOwner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LSK0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LSK0;-><init>(LTs;LbA0;Z)V

    return-object v0
.end method

.method public static final N(ILc3;Ljb0;LiE1;)Z
    .locals 10

    new-instance v0, LX31;

    const/16 v1, 0x10

    new-array v2, v1, [Ljb0;

    invoke-direct {v0, v2}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-interface {p2}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->isAttached()Z

    move-result v2

    if-nez v2, :cond_0

    const-string v2, "visitChildren called on an unattached node"

    invoke-static {v2}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    new-instance v2, LX31;

    new-array v3, v1, [Lg11;

    invoke-direct {v2, v3}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-interface {p2}, LJQ;->getNode()Lg11;

    move-result-object v3

    invoke-virtual {v3}, Lg11;->getChild$ui()Lg11;

    move-result-object v3

    if-nez v3, :cond_1

    invoke-interface {p2}, LJQ;->getNode()Lg11;

    move-result-object p2

    invoke-static {v2, p2}, LIK1;->K(LX31;Lg11;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v2, v3}, LX31;->b(Ljava/lang/Object;)V

    :cond_2
    :goto_0
    iget p2, v2, LX31;->c:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz p2, :cond_c

    add-int/lit8 p2, p2, -0x1

    invoke-virtual {v2, p2}, LX31;->l(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lg11;

    invoke-virtual {p2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v5

    and-int/lit16 v5, v5, 0x400

    if-nez v5, :cond_3

    invoke-static {v2, p2}, LIK1;->K(LX31;Lg11;)V

    goto :goto_0

    :cond_3
    :goto_1
    if-eqz p2, :cond_2

    invoke-virtual {p2}, Lg11;->getKindSet$ui()I

    move-result v5

    and-int/lit16 v5, v5, 0x400

    if-eqz v5, :cond_b

    const/4 v5, 0x0

    move-object v6, v5

    :goto_2
    if-eqz p2, :cond_2

    instance-of v7, p2, Ljb0;

    if-eqz v7, :cond_4

    check-cast p2, Ljb0;

    invoke-virtual {p2}, Lg11;->isAttached()Z

    move-result v7

    if-eqz v7, :cond_a

    invoke-virtual {v0, p2}, LX31;->b(Ljava/lang/Object;)V

    goto :goto_5

    :cond_4
    invoke-virtual {p2}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/lit16 v7, v7, 0x400

    if-eqz v7, :cond_a

    instance-of v7, p2, LLQ;

    if-eqz v7, :cond_a

    move-object v7, p2

    check-cast v7, LLQ;

    iget-object v7, v7, LLQ;->b:Lg11;

    move v8, v4

    :goto_3
    if-eqz v7, :cond_9

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/lit16 v9, v9, 0x400

    if-eqz v9, :cond_8

    add-int/lit8 v8, v8, 0x1

    if-ne v8, v3, :cond_5

    move-object p2, v7

    goto :goto_4

    :cond_5
    if-nez v6, :cond_6

    new-instance v6, LX31;

    new-array v9, v1, [Lg11;

    invoke-direct {v6, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_6
    if-eqz p2, :cond_7

    invoke-virtual {v6, p2}, LX31;->b(Ljava/lang/Object;)V

    move-object p2, v5

    :cond_7
    invoke-virtual {v6, v7}, LX31;->b(Ljava/lang/Object;)V

    :cond_8
    :goto_4
    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    goto :goto_3

    :cond_9
    if-ne v8, v3, :cond_a

    goto :goto_2

    :cond_a
    :goto_5
    invoke-static {v6}, LIK1;->M(LX31;)Lg11;

    move-result-object p2

    goto :goto_2

    :cond_b
    invoke-virtual {p2}, Lg11;->getChild$ui()Lg11;

    move-result-object p2

    goto :goto_1

    :cond_c
    :goto_6
    iget p2, v0, LX31;->c:I

    if-eqz p2, :cond_10

    invoke-static {v0, p3, p0}, LY51;->x(LX31;LiE1;I)Ljb0;

    move-result-object p2

    if-nez p2, :cond_d

    goto :goto_7

    :cond_d
    invoke-virtual {p2}, Ljb0;->t0()LXa0;

    move-result-object v1

    iget-boolean v1, v1, LXa0;->a:Z

    if-eqz v1, :cond_e

    invoke-virtual {p1, p2}, Lc3;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0

    :cond_e
    invoke-static {p0, p1, p2, p3}, LY51;->B(ILc3;Ljb0;LiE1;)Z

    move-result v1

    if-eqz v1, :cond_f

    return v3

    :cond_f
    invoke-virtual {v0, p2}, LX31;->k(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_10
    :goto_7
    return v4
.end method

.method public static O(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    const-string v0, "/"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    const-string v1, "compile(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    invoke-static {v1}, Lx12;->V0(I)V

    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    move v3, v1

    :cond_1
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->start()I

    move-result v4

    invoke-virtual {p0, v3, v4}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    move-result v3

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v4

    if-nez v4, :cond_1

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p0, v3, v0}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object p0, v2

    :goto_0
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {p0, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_2

    goto :goto_1

    :cond_2
    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/util/ListIterator;->nextIndex()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {p0, v0}, Ltz;->p1(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object p0

    goto :goto_2

    :cond_3
    sget-object p0, Ls00;->a:Ls00;

    :goto_2
    check-cast p0, Ljava/util/Collection;

    new-array v0, v1, [Ljava/lang/String;

    invoke-interface {p0, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/lang/String;

    invoke-static {p0}, Lli;->G0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    return-object p0
.end method

.method public static final P(Ldx;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "classDescriptor"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jvmDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LJA0;->a:Ljava/lang/String;

    invoke-static {p0}, LIR;->g(LlM;)LRc0;

    move-result-object v0

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-static {v0}, LJA0;->f(LSc0;)Lkx;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, LYC0;->e(Lkx;)Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_0
    sget-object v0, LyV0;->z:LyV0;

    invoke-static {p0, v0}, LCg2;->F(Ldx;LyV0;)Ljava/lang/String;

    move-result-object p0

    :goto_0
    const-string v0, "internalName"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x2e

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final Q(Ljava/util/Collection;LKH0;)LJH0;
    .locals 3

    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v0, 0x0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJH0;

    invoke-interface {v1}, LJH0;->getType()LKH0;

    move-result-object v2

    invoke-static {v2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    if-nez v0, :cond_1

    move-object v0, v1

    goto :goto_0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Multiple extensions handle the same extension type: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    if-eqz v0, :cond_3

    return-object v0

    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "No extensions handle the extension type: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final R(LiE1;)J
    .locals 6

    iget v0, p0, LiE1;->c:F

    iget v1, p0, LiE1;->a:F

    sub-float/2addr v0, v1

    iget v1, p0, LiE1;->d:F

    iget p0, p0, LiE1;->b:F

    sub-float/2addr v1, p0

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v2, p0

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v0, p0

    const/16 p0, 0x20

    shl-long/2addr v2, p0

    const-wide v4, 0xffffffffL

    and-long/2addr v0, v4

    or-long/2addr v0, v2

    return-wide v0
.end method

.method public static final S(DLdY;)J
    .locals 4

    const-string v0, "unit"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LdY;->b:LdY;

    invoke-static {p0, p1, p2, v0}, La61;->z(DLdY;LdY;)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->isNaN(D)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-static {v0, v1}, Lfk0;->m0(D)J

    move-result-wide v0

    const-wide v2, -0x3ffffffffffa14bfL    # -2.0000000001722644

    cmp-long v2, v2, v0

    if-gtz v2, :cond_0

    const-wide v2, 0x3ffffffffffa14c0L    # 1.999999999913868

    cmp-long v2, v0, v2

    if-gez v2, :cond_0

    invoke-static {v0, v1}, LY51;->t(J)J

    move-result-wide p0

    return-wide p0

    :cond_0
    sget-object v0, LdY;->d:LdY;

    invoke-static {p0, p1, p2, v0}, La61;->z(DLdY;LdY;)D

    move-result-wide p0

    invoke-static {p0, p1}, Lfk0;->m0(D)J

    move-result-wide p0

    invoke-static {p0, p1}, LY51;->s(J)J

    move-result-wide p0

    return-wide p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Duration value cannot be NaN."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final T(ILdY;)J
    .locals 2

    const-string v0, "unit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LdY;->e:LdY;

    invoke-virtual {p1, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v0

    if-gtz v0, :cond_0

    int-to-long v0, p0

    sget-object p0, LdY;->b:LdY;

    invoke-static {v0, v1, p1, p0}, La61;->B(JLdY;LdY;)J

    move-result-wide p0

    invoke-static {p0, p1}, LY51;->t(J)J

    move-result-wide p0

    return-wide p0

    :cond_0
    int-to-long v0, p0

    invoke-static {v0, v1, p1}, LY51;->U(JLdY;)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final U(JLdY;)J
    .locals 7

    const-string v0, "unit"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LdY;->b:LdY;

    const-wide v1, 0x3ffffffffffa14bfL    # 1.9999999999138678

    invoke-static {v1, v2, v0, p2}, La61;->B(JLdY;LdY;)J

    move-result-wide v1

    neg-long v3, v1

    cmp-long v3, v3, p0

    if-gtz v3, :cond_0

    cmp-long v1, p0, v1

    if-gtz v1, :cond_0

    invoke-static {p0, p1, p2, v0}, La61;->B(JLdY;LdY;)J

    move-result-wide p0

    invoke-static {p0, p1}, LY51;->t(J)J

    move-result-wide p0

    return-wide p0

    :cond_0
    sget-object v0, LdY;->d:LdY;

    invoke-static {p0, p1, p2, v0}, La61;->A(JLdY;LdY;)J

    move-result-wide v1

    const-wide v3, -0x3fffffffffffffffL    # -2.0000000000000004

    const-wide v5, 0x3fffffffffffffffL    # 1.9999999999999998

    invoke-static/range {v1 .. v6}, Lfk0;->s(JJJ)J

    move-result-wide p0

    invoke-static {p0, p1}, LY51;->r(J)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final V(LB82;)Landroid/view/inputmethod/ExtractedText;
    .locals 4

    new-instance v0, Landroid/view/inputmethod/ExtractedText;

    invoke-direct {v0}, Landroid/view/inputmethod/ExtractedText;-><init>()V

    iget-object v1, p0, LB82;->a:Lwd;

    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    iput-object v1, v0, Landroid/view/inputmethod/ExtractedText;->text:Ljava/lang/CharSequence;

    const/4 v2, 0x0

    iput v2, v0, Landroid/view/inputmethod/ExtractedText;->startOffset:I

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->partialEndOffset:I

    const/4 v1, -0x1

    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->partialStartOffset:I

    iget-wide v1, p0, LB82;->b:J

    invoke-static {v1, v2}, Lv92;->f(J)I

    move-result v3

    iput v3, v0, Landroid/view/inputmethod/ExtractedText;->selectionStart:I

    invoke-static {v1, v2}, Lv92;->e(J)I

    move-result v1

    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->selectionEnd:I

    iget-object p0, p0, LB82;->a:Lwd;

    iget-object p0, p0, Lwd;->b:Ljava/lang/String;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Lx12;->z0(Ljava/lang/CharSequence;C)Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    iput p0, v0, Landroid/view/inputmethod/ExtractedText;->flags:I

    return-object v0
.end method

.method public static W(J)Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PointerId(value="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const/16 p0, 0x29

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final X(ILc3;Ljb0;LiE1;)Ljava/lang/Boolean;
    .locals 6

    invoke-virtual {p2}, Ljb0;->w0()Leb0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_d

    const/4 v1, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eq v0, v3, :cond_3

    if-eq v0, v2, :cond_d

    if-ne v0, v1, :cond_2

    invoke-virtual {p2}, Ljb0;->t0()LXa0;

    move-result-object v0

    iget-boolean v0, v0, LXa0;->a:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1, p2}, Lc3;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    return-object p0

    :cond_0
    if-nez p3, :cond_1

    invoke-static {p2, p0, p1}, LY51;->y(Ljb0;ILkotlin/jvm/functions/Function1;)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    :cond_1
    invoke-static {p0, p1, p2, p3}, LY51;->N(ILc3;Ljb0;LiE1;)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    :cond_2
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_3
    invoke-static {p2}, Laz0;->n(Ljb0;)Ljb0;

    move-result-object v0

    const-string v4, "ActiveParent must have a focusedChild"

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Ljb0;->w0()Leb0;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    if-eqz v5, :cond_a

    if-eq v5, v3, :cond_5

    if-eq v5, v2, :cond_a

    if-eq v5, v1, :cond_4

    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    invoke-static {p0, p1, v0, p3}, LY51;->X(ILc3;Ljb0;LiE1;)Ljava/lang/Boolean;

    move-result-object v1

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    return-object v1

    :cond_6
    if-nez p3, :cond_9

    invoke-virtual {v0}, Ljb0;->w0()Leb0;

    move-result-object p3

    sget-object v1, Leb0;->b:Leb0;

    if-ne p3, v1, :cond_8

    invoke-static {v0}, Laz0;->k(Ljb0;)Ljb0;

    move-result-object p3

    if-eqz p3, :cond_7

    invoke-static {p3}, Laz0;->m(Ljb0;)LiE1;

    move-result-object p3

    goto :goto_0

    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Searching for active node in inactive hierarchy"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_9
    :goto_0
    invoke-static {p0, p1, p2, p3}, LY51;->B(ILc3;Ljb0;LiE1;)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    :cond_a
    if-nez p3, :cond_b

    invoke-static {v0}, Laz0;->m(Ljb0;)LiE1;

    move-result-object p3

    :cond_b
    invoke-static {p0, p1, p2, p3}, LY51;->B(ILc3;Ljb0;LiE1;)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_d
    invoke-static {p2, p0, p1}, LY51;->y(Ljb0;ILkotlin/jvm/functions/Function1;)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public static a(Ljava/lang/String;Landroid/content/res/AssetManager;Loc0;)LX7;
    .locals 7

    const/4 v0, 0x0

    new-array v1, v0, [Ljc0;

    new-instance v2, Lmc0;

    new-instance v3, LEH0;

    const/4 v4, 0x3

    invoke-direct {v3, v4}, LEH0;-><init>(I)V

    iget v4, p2, Loc0;->a:I

    const/4 v5, 0x1

    if-gt v5, v4, :cond_0

    const/16 v5, 0x3e9

    if-ge v4, v5, :cond_0

    goto :goto_0

    :cond_0
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "\'wght\' value must be in [1, 1000]. Actual: "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ltw0;->a(Ljava/lang/String;)V

    :goto_0
    new-instance v5, Llc0;

    invoke-direct {v5, v4}, Llc0;-><init>(I)V

    invoke-virtual {v3, v5}, LEH0;->a(Ljava/lang/Object;)V

    int-to-float v0, v0

    const/4 v4, 0x0

    cmpg-float v4, v4, v0

    if-gtz v4, :cond_1

    const/high16 v4, 0x3f800000    # 1.0f

    cmpg-float v4, v0, v4

    if-gtz v4, :cond_1

    goto :goto_1

    :cond_1
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "\'ital\' must be in 0.0f..1.0f. Actual: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ltw0;->a(Ljava/lang/String;)V

    :goto_1
    new-instance v4, Lkc0;

    invoke-direct {v4, v0}, Lkc0;-><init>(F)V

    invoke-virtual {v3, v4}, LEH0;->a(Ljava/lang/Object;)V

    invoke-virtual {v3, v1}, LEH0;->b(Ljava/lang/Object;)V

    iget-object v0, v3, LEH0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    new-array v1, v1, [Ljc0;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljc0;

    invoke-direct {v2, v0}, Lmc0;-><init>([Ljc0;)V

    new-instance v0, LX7;

    invoke-direct {v0, p1, p0, p2, v2}, LX7;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;Loc0;Lmc0;)V

    return-object v0
.end method

.method public static final b(ZLIH1;Lq82;LXB;I)V
    .locals 16

    move/from16 v1, p0

    move-object/from16 v10, p2

    move/from16 v11, p4

    move-object/from16 v8, p3

    check-cast v8, LfC;

    const v0, -0x50245748

    invoke-virtual {v8, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v11, 0x6

    const/4 v2, 0x4

    if-nez v0, :cond_1

    invoke-virtual {v8, v1}, LfC;->g(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v11

    goto :goto_1

    :cond_1
    move v0, v11

    :goto_1
    and-int/lit8 v3, v11, 0x30

    const/16 v4, 0x20

    if-nez v3, :cond_3

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    invoke-virtual {v8, v3}, LfC;->d(I)Z

    move-result v3

    if-eqz v3, :cond_2

    move v3, v4

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v0, v3

    :cond_3
    and-int/lit16 v3, v11, 0x180

    if-nez v3, :cond_5

    invoke-virtual {v8, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x100

    goto :goto_3

    :cond_4
    const/16 v3, 0x80

    :goto_3
    or-int/2addr v0, v3

    :cond_5
    and-int/lit16 v3, v0, 0x93

    const/16 v5, 0x92

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-eq v3, v5, :cond_6

    move v3, v7

    goto :goto_4

    :cond_6
    move v3, v6

    :goto_4
    and-int/lit8 v5, v0, 0x1

    invoke-virtual {v8, v5, v3}, LfC;->O(IZ)Z

    move-result v3

    if-eqz v3, :cond_13

    and-int/lit8 v3, v0, 0xe

    if-ne v3, v2, :cond_7

    move v5, v7

    goto :goto_5

    :cond_7
    move v5, v6

    :goto_5
    invoke-virtual {v8, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v5, v9

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    sget-object v12, LWB;->a:LZ81;

    if-nez v5, :cond_8

    if-ne v9, v12, :cond_9

    :cond_8
    new-instance v9, Ll82;

    invoke-direct {v9, v10, v1}, Ll82;-><init>(Lq82;Z)V

    invoke-virtual {v8, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v9, LB72;

    invoke-virtual {v8, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-ne v3, v2, :cond_a

    move v2, v7

    goto :goto_6

    :cond_a
    move v2, v6

    :goto_6
    or-int/2addr v2, v5

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_b

    if-ne v3, v12, :cond_c

    :cond_b
    new-instance v3, Lr82;

    invoke-direct {v3, v10, v1}, Lr82;-><init>(Lq82;Z)V

    invoke-virtual {v8, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_c
    check-cast v3, Lwd1;

    invoke-virtual {v10}, Lq82;->n()LB82;

    move-result-object v2

    iget-wide v13, v2, LB82;->b:J

    invoke-static {v13, v14}, Lv92;->g(J)Z

    move-result v2

    if-eqz v1, :cond_d

    invoke-virtual {v10}, Lq82;->n()LB82;

    move-result-object v5

    iget-wide v13, v5, LB82;->b:J

    shr-long v4, v13, v4

    :goto_7
    long-to-int v4, v4

    goto :goto_8

    :cond_d
    invoke-virtual {v10}, Lq82;->n()LB82;

    move-result-object v4

    iget-wide v4, v4, LB82;->b:J

    const-wide v13, 0xffffffffL

    and-long/2addr v4, v13

    goto :goto_7

    :goto_8
    iget-object v5, v10, Lq82;->d:LeN0;

    const/4 v13, 0x0

    if-eqz v5, :cond_10

    invoke-virtual {v5}, LeN0;->d()Lf92;

    move-result-object v5

    if-eqz v5, :cond_10

    iget-object v5, v5, Lf92;->a:Le92;

    if-ltz v4, :cond_10

    iget-object v14, v5, Le92;->a:LZ82;

    iget-object v5, v5, Le92;->b:LS21;

    iget-object v14, v14, LZ82;->a:Lwd;

    iget-object v14, v14, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v14

    if-nez v14, :cond_e

    goto :goto_9

    :cond_e
    invoke-virtual {v5, v4}, LS21;->d(I)I

    move-result v14

    iget v15, v5, LS21;->b:I

    sub-int/2addr v15, v7

    move/from16 p3, v7

    iget v7, v5, LS21;->f:I

    add-int/lit8 v7, v7, -0x1

    invoke-static {v15, v7}, Ljava/lang/Math;->min(II)I

    move-result v7

    invoke-static {v14, v7}, Ljava/lang/Math;->min(II)I

    move-result v7

    invoke-virtual {v5, v7, v6}, LS21;->c(IZ)I

    move-result v6

    if-le v4, v6, :cond_f

    goto :goto_9

    :cond_f
    invoke-virtual {v5, v7}, LS21;->m(I)V

    iget-object v4, v5, LS21;->h:Ljava/util/ArrayList;

    invoke-static {v7, v4}, Lqh2;->M(ILjava/util/List;)I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lml1;

    iget-object v5, v4, Lml1;->a:Lda;

    iget v4, v4, Lml1;->d:I

    sub-int/2addr v7, v4

    iget-object v4, v5, Lda;->d:LY82;

    invoke-virtual {v4, v7}, LY82;->e(I)F

    move-result v5

    invoke-virtual {v4, v7}, LY82;->g(I)F

    move-result v4

    sub-float v13, v5, v4

    :cond_10
    :goto_9
    move v6, v13

    invoke-virtual {v8, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_11

    if-ne v5, v12, :cond_12

    :cond_11
    new-instance v5, Lr9;

    const/4 v4, 0x7

    invoke-direct {v5, v9, v4}, Lr9;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v8, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_12
    check-cast v5, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    sget-object v4, Le11;->a:Le11;

    invoke-static {v4, v9, v5}, LS32;->a(Lh11;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh11;

    move-result-object v7

    shl-int/lit8 v0, v0, 0x3

    and-int/lit16 v9, v0, 0x3f0

    const-wide/16 v4, 0x0

    move-object v0, v3

    move v3, v2

    move-object/from16 v2, p1

    invoke-static/range {v0 .. v9}, LCg2;->e(Lwd1;ZLIH1;ZJFLh11;LXB;I)V

    goto :goto_a

    :cond_13
    invoke-virtual {v8}, LfC;->R()V

    :goto_a
    invoke-virtual {v8}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_14

    new-instance v2, LFa;

    move-object/from16 v3, p1

    invoke-direct {v2, v1, v3, v10, v11}, LFa;-><init>(ZLIH1;Lq82;I)V

    iput-object v2, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_14
    return-void
.end method

.method public static c(Landroid/net/wifi/ScanResult;)I
    .locals 1

    iget p0, p0, Landroid/net/wifi/ScanResult;->channelWidth:I

    if-ltz p0, :cond_0

    const/4 v0, 0x4

    if-le p0, v0, :cond_1

    :cond_0
    const/4 p0, 0x0

    :cond_1
    sget-object v0, LY51;->j:[I

    aget p0, v0, p0

    return p0
.end method

.method public static d(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const-string v0, "^\"|\"$"

    const-string v1, ""

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final e(Ljava/lang/String;)J
    .locals 14

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_15

    sget-object v1, LZX;->b:LYX;

    const/4 v1, 0x0

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x2b

    const/16 v4, 0x2d

    const/4 v5, 0x1

    if-eq v2, v3, :cond_0

    if-eq v2, v4, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v5

    :goto_0
    if-lez v2, :cond_1

    invoke-static {p0, v4}, Lx12;->a1(Ljava/lang/String;C)Z

    move-result v3

    if-eqz v3, :cond_1

    move v3, v5

    goto :goto_1

    :cond_1
    move v3, v1

    :goto_1
    if-le v0, v2, :cond_14

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v6, 0x50

    if-ne v4, v6, :cond_13

    add-int/2addr v2, v5

    if-eq v2, v0, :cond_12

    const/4 v4, 0x0

    const-wide/16 v6, 0x0

    move v8, v1

    :goto_2
    if-ge v2, v0, :cond_10

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v9

    const/16 v10, 0x54

    if-ne v9, v10, :cond_3

    if-nez v8, :cond_2

    add-int/lit8 v2, v2, 0x1

    if-eq v2, v0, :cond_2

    move v8, v5

    goto :goto_2

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0

    :cond_3
    move v9, v2

    :goto_3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v10

    if-ge v9, v10, :cond_5

    invoke-virtual {p0, v9}, Ljava/lang/String;->charAt(I)C

    move-result v10

    const/16 v11, 0x30

    if-gt v11, v10, :cond_4

    const/16 v11, 0x3a

    if-ge v10, v11, :cond_4

    goto :goto_4

    :cond_4
    const-string v11, "+-."

    invoke-static {v11, v10}, Lx12;->z0(Ljava/lang/CharSequence;C)Z

    move-result v10

    if-eqz v10, :cond_5

    :goto_4
    add-int/lit8 v9, v9, 0x1

    goto :goto_3

    :cond_5
    invoke-virtual {p0, v2, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v9

    const-string v10, "substring(...)"

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v11

    if-eqz v11, :cond_f

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v11

    add-int/2addr v11, v2

    if-ltz v11, :cond_e

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v11, v2, :cond_e

    invoke-virtual {p0, v11}, Ljava/lang/String;->charAt(I)C

    move-result v2

    add-int/lit8 v11, v11, 0x1

    if-nez v8, :cond_7

    const/16 v12, 0x44

    if-ne v2, v12, :cond_6

    sget-object v2, LdY;->h:LdY;

    goto :goto_5

    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid or unsupported duration ISO non-time unit: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_7
    const/16 v12, 0x48

    if-eq v2, v12, :cond_a

    const/16 v12, 0x4d

    if-eq v2, v12, :cond_9

    const/16 v12, 0x53

    if-ne v2, v12, :cond_8

    sget-object v2, LdY;->e:LdY;

    goto :goto_5

    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid duration ISO time unit: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_9
    sget-object v2, LdY;->f:LdY;

    goto :goto_5

    :cond_a
    sget-object v2, LdY;->g:LdY;

    :goto_5
    if-eqz v4, :cond_c

    invoke-virtual {v4, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v4

    if-lez v4, :cond_b

    goto :goto_6

    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Unexpected order of duration components"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_c
    :goto_6
    const/16 v4, 0x2e

    const/4 v12, 0x6

    invoke-static {v9, v4, v1, v12}, Lx12;->H0(Ljava/lang/CharSequence;CII)I

    move-result v4

    sget-object v12, LdY;->e:LdY;

    if-ne v2, v12, :cond_d

    if-lez v4, :cond_d

    invoke-virtual {v9, v1, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v12}, LY51;->L(Ljava/lang/String;)J

    move-result-wide v12

    invoke-static {v12, v13, v2}, LY51;->U(JLdY;)J

    move-result-wide v12

    invoke-static {v6, v7, v12, v13}, LZX;->i(JJ)J

    move-result-wide v6

    invoke-virtual {v9, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v9

    invoke-static {v9, v10, v2}, LY51;->S(DLdY;)J

    move-result-wide v9

    invoke-static {v6, v7, v9, v10}, LZX;->i(JJ)J

    move-result-wide v6

    :goto_7
    move-object v4, v2

    move v2, v11

    goto/16 :goto_2

    :cond_d
    invoke-static {v9}, LY51;->L(Ljava/lang/String;)J

    move-result-wide v9

    invoke-static {v9, v10, v2}, LY51;->U(JLdY;)J

    move-result-wide v9

    invoke-static {v6, v7, v9, v10}, LZX;->i(JJ)J

    move-result-wide v6

    goto :goto_7

    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Missing unit for value "

    invoke-virtual {v0, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_f
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0

    :cond_10
    if-eqz v3, :cond_11

    invoke-static {v6, v7}, LZX;->m(J)J

    move-result-wide v0

    return-wide v0

    :cond_11
    return-wide v6

    :cond_12
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0

    :cond_13
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0

    :cond_14
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "No components"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_15
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "The string is empty"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final f(LOb2;Landroid/content/Context;LVg;LLb2;Llm1;LAF;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v5, p0

    move-object/from16 v3, p1

    move-object/from16 v2, p2

    move-object/from16 v0, p5

    instance-of v1, v0, LRR1;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LRR1;

    iget v4, v1, LRR1;->o:I

    const/high16 v6, -0x80000000

    and-int v7, v4, v6

    if-eqz v7, :cond_0

    sub-int/2addr v4, v6

    iput v4, v1, LRR1;->o:I

    :goto_0
    move-object v9, v1

    goto :goto_1

    :cond_0
    new-instance v1, LRR1;

    invoke-direct {v1, v0}, LAF;-><init>(LyF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v9, LRR1;->n:Ljava/lang/Object;

    sget-object v10, LTG;->a:LTG;

    iget v1, v9, LRR1;->o:I

    const/4 v11, 0x2

    const/4 v12, 0x1

    const/4 v13, 0x0

    if-eqz v1, :cond_3

    if-eq v1, v12, :cond_2

    if-ne v1, v11, :cond_1

    iget-object v1, v9, LRR1;->i:Ljava/lang/Object;

    check-cast v1, LEC;

    iget-object v2, v9, LRR1;->h:Ljava/lang/Object;

    check-cast v2, LVD1;

    iget-object v3, v9, LRR1;->g:Ljava/lang/Object;

    check-cast v3, LZA0;

    iget-object v4, v9, LRR1;->f:Ljava/lang/Object;

    check-cast v4, LWx0;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_4

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v1, v9, LRR1;->m:LLC;

    iget-object v2, v9, LRR1;->l:LVD1;

    iget-object v3, v9, LRR1;->k:LzZ1;

    iget-object v4, v9, LRR1;->j:LWx0;

    iget-object v5, v9, LRR1;->i:Ljava/lang/Object;

    check-cast v5, LLb2;

    iget-object v6, v9, LRR1;->h:Ljava/lang/Object;

    check-cast v6, LVg;

    iget-object v7, v9, LRR1;->g:Ljava/lang/Object;

    check-cast v7, Landroid/content/Context;

    iget-object v8, v9, LRR1;->f:Ljava/lang/Object;

    check-cast v8, LOb2;

    :try_start_1
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v15, v3

    move-object v14, v4

    move-object v3, v7

    move-object v4, v2

    move-object v7, v5

    move-object v2, v6

    move-object v5, v8

    goto/16 :goto_2

    :cond_3
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v14, LWx0;

    invoke-direct {v14, v5}, LWx0;-><init>(LOb2;)V

    new-instance v0, LYR1;

    invoke-direct {v0, v11, v13}, LP32;-><init>(ILyF;)V

    const/4 v15, 0x3

    invoke-static {v5, v13, v13, v0, v15}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v7

    iget-object v0, v5, LOb2;->a:LSG;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v8, LKG1;

    const/16 v1, 0x32

    invoke-direct {v8, v1}, LKG1;-><init>(I)V

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v16

    new-instance v1, LQR1;

    invoke-direct {v1, v5, v2, v3}, LQR1;-><init>(LOb2;LVg;Landroid/content/Context;)V

    invoke-virtual/range {p4 .. p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Luh0;->c()LaB0;

    move-result-object v4

    invoke-interface {v0}, LSG;->getCoroutineContext()LHG;

    move-result-object v6

    sget-object v12, LV81;->h:LV81;

    invoke-interface {v6, v12}, LHG;->get(LGG;)LFG;

    move-result-object v6

    check-cast v6, LZA0;

    if-eqz v6, :cond_4

    new-instance v12, LUc1;

    const/4 v15, 0x6

    invoke-direct {v12, v4, v15}, LUc1;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v6, v12}, LZA0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    :cond_4
    invoke-interface {v0}, LSG;->getCoroutineContext()LHG;

    move-result-object v0

    invoke-interface {v0, v4}, LHG;->plus(LHG;)LHG;

    move-result-object v0

    invoke-interface {v0, v1}, LHG;->plus(LHG;)LHG;

    move-result-object v0

    new-instance v1, LVD1;

    invoke-direct {v1, v0}, LVD1;-><init>(LHG;)V

    new-instance v0, Lxh;

    invoke-direct {v0, v8}, LG;-><init>(Ljava/lang/Object;)V

    new-instance v4, LLC;

    invoke-direct {v4, v1, v0}, LLC;-><init>(LFC;LG;)V

    :try_start_2
    new-instance v0, LSR1;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    const/4 v6, 0x0

    move-object/from16 v17, v4

    move-object v4, v1

    move-object/from16 v1, v17

    :try_start_3
    invoke-direct/range {v0 .. v6}, LSR1;-><init>(LLC;LVg;Landroid/content/Context;LVD1;LOb2;LyF;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    move-object v12, v1

    move-object v1, v4

    :try_start_4
    invoke-static {v5, v14, v13, v0, v11}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance v0, LUR1;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    move-object v5, v8

    const/4 v8, 0x0

    move-object/from16 v6, p0

    move-object/from16 v4, p1

    move-object/from16 v2, p2

    move-object v15, v7

    move-object/from16 v3, v16

    move-object/from16 v7, p3

    :try_start_5
    invoke-direct/range {v0 .. v8}, LUR1;-><init>(LVD1;LVg;Lg02;Landroid/content/Context;LKG1;LOb2;LLb2;LyF;)V

    move-object v5, v4

    move-object v4, v0

    move-object v0, v3

    move-object v3, v5

    move-object v5, v6

    const/4 v6, 0x3

    invoke-static {v5, v13, v13, v4, v6}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance v4, LVR1;

    invoke-direct {v4, v11, v13}, LP32;-><init>(ILyF;)V

    iput-object v5, v9, LRR1;->f:Ljava/lang/Object;

    iput-object v3, v9, LRR1;->g:Ljava/lang/Object;

    iput-object v2, v9, LRR1;->h:Ljava/lang/Object;

    move-object/from16 v7, p3

    iput-object v7, v9, LRR1;->i:Ljava/lang/Object;

    iput-object v14, v9, LRR1;->j:LWx0;

    iput-object v15, v9, LRR1;->k:LzZ1;

    iput-object v1, v9, LRR1;->l:LVD1;

    iput-object v12, v9, LRR1;->m:LLC;

    const/4 v6, 0x1

    iput v6, v9, LRR1;->o:I

    invoke-static {v0, v4, v9}, LC90;->D(Ly90;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    if-ne v0, v10, :cond_5

    goto :goto_3

    :cond_5
    move-object v4, v1

    move-object v1, v12

    :goto_2
    :try_start_6
    new-instance v0, Lc3;

    const/4 v6, 0x7

    invoke-direct {v0, v5, v7, v14, v6}, Lc3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v14, v9, LRR1;->f:Ljava/lang/Object;

    iput-object v15, v9, LRR1;->g:Ljava/lang/Object;

    iput-object v4, v9, LRR1;->h:Ljava/lang/Object;

    iput-object v1, v9, LRR1;->i:Ljava/lang/Object;

    iput-object v13, v9, LRR1;->j:LWx0;

    iput-object v13, v9, LRR1;->k:LzZ1;

    iput-object v13, v9, LRR1;->l:LVD1;

    iput-object v13, v9, LRR1;->m:LLC;

    iput v11, v9, LRR1;->o:I

    invoke-virtual {v2, v3, v0, v9}, LVg;->d(Landroid/content/Context;Lc3;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    if-ne v0, v10, :cond_6

    :goto_3
    return-object v10

    :cond_6
    move-object v2, v4

    move-object v4, v14

    move-object v3, v15

    :goto_4
    invoke-interface {v1}, LEC;->dispose()V

    invoke-virtual {v4}, LWx0;->a()V

    invoke-interface {v3, v13}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    invoke-virtual {v2}, LVD1;->x()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :catchall_1
    move-exception v0

    move-object v2, v4

    :goto_5
    move-object v4, v14

    move-object v3, v15

    goto :goto_8

    :catchall_2
    move-exception v0

    :goto_6
    move-object v2, v1

    move-object v1, v12

    goto :goto_5

    :catchall_3
    move-exception v0

    :goto_7
    move-object v15, v7

    goto :goto_6

    :catchall_4
    move-exception v0

    move-object v12, v1

    move-object v1, v4

    goto :goto_7

    :catchall_5
    move-exception v0

    move-object v12, v4

    goto :goto_7

    :goto_8
    invoke-interface {v1}, LEC;->dispose()V

    invoke-virtual {v4}, LWx0;->a()V

    invoke-interface {v3, v13}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    invoke-virtual {v2}, LVD1;->x()V

    throw v0
.end method

.method public static g(Landroid/net/wifi/ScanResult;)I
    .locals 0

    iget p0, p0, Landroid/net/wifi/ScanResult;->frequency:I

    return p0
.end method

.method public static final h(LiE1;LiE1;LiE1;I)Z
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    invoke-static {v3, v2, v0}, LY51;->i(ILiE1;LiE1;)Z

    move-result v4

    iget v5, v2, LiE1;->b:F

    iget v6, v2, LiE1;->d:F

    iget v7, v2, LiE1;->a:F

    iget v2, v2, LiE1;->c:F

    iget v8, v0, LiE1;->d:F

    iget v9, v0, LiE1;->b:F

    iget v10, v0, LiE1;->c:F

    iget v11, v0, LiE1;->a:F

    const/4 v12, 0x0

    if-nez v4, :cond_13

    invoke-static {v3, v1, v0}, LY51;->i(ILiE1;LiE1;)Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_4

    :cond_0
    const-string v4, "This function should only be used for 2-D focus search"

    const/4 v13, 0x6

    const/4 v14, 0x5

    const/4 v15, 0x4

    const/16 p0, 0x1

    const/4 v0, 0x3

    if-ne v3, v0, :cond_1

    cmpl-float v16, v11, v2

    if-ltz v16, :cond_11

    goto :goto_0

    :cond_1
    if-ne v3, v15, :cond_2

    cmpg-float v16, v10, v7

    if-gtz v16, :cond_11

    goto :goto_0

    :cond_2
    if-ne v3, v14, :cond_3

    cmpl-float v16, v9, v6

    if-ltz v16, :cond_11

    goto :goto_0

    :cond_3
    if-ne v3, v13, :cond_12

    cmpg-float v16, v8, v5

    if-gtz v16, :cond_11

    :goto_0
    if-ne v3, v0, :cond_4

    goto :goto_1

    :cond_4
    if-ne v3, v15, :cond_5

    :goto_1
    return p0

    :cond_5
    if-ne v3, v0, :cond_6

    iget v1, v1, LiE1;->c:F

    sub-float v1, v11, v1

    goto :goto_2

    :cond_6
    if-ne v3, v15, :cond_7

    iget v1, v1, LiE1;->a:F

    sub-float/2addr v1, v10

    goto :goto_2

    :cond_7
    if-ne v3, v14, :cond_8

    iget v1, v1, LiE1;->d:F

    sub-float v1, v9, v1

    goto :goto_2

    :cond_8
    if-ne v3, v13, :cond_10

    iget v1, v1, LiE1;->b:F

    sub-float/2addr v1, v8

    :goto_2
    const/16 v16, 0x0

    cmpg-float v17, v1, v16

    if-gez v17, :cond_9

    move/from16 v1, v16

    :cond_9
    if-ne v3, v0, :cond_a

    sub-float/2addr v11, v7

    goto :goto_3

    :cond_a
    if-ne v3, v15, :cond_b

    sub-float v11, v2, v10

    goto :goto_3

    :cond_b
    if-ne v3, v14, :cond_c

    sub-float v11, v9, v5

    goto :goto_3

    :cond_c
    if-ne v3, v13, :cond_f

    sub-float v11, v6, v8

    :goto_3
    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float v2, v11, v0

    if-gez v2, :cond_d

    move v11, v0

    :cond_d
    cmpg-float v0, v1, v11

    if-gez v0, :cond_e

    return p0

    :cond_e
    return v12

    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_11
    return p0

    :cond_12
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_13
    :goto_4
    return v12
.end method

.method public static final i(ILiE1;LiE1;)Z
    .locals 3

    const/4 v0, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x4

    if-ne p0, v0, :cond_2

    :goto_0
    iget p0, p1, LiE1;->d:F

    iget v0, p2, LiE1;->b:F

    cmpl-float p0, p0, v0

    if-lez p0, :cond_1

    iget p0, p1, LiE1;->b:F

    iget p1, p2, LiE1;->d:F

    cmpg-float p0, p0, p1

    if-gez p0, :cond_1

    return v2

    :cond_1
    return v1

    :cond_2
    const/4 v0, 0x5

    if-ne p0, v0, :cond_3

    goto :goto_1

    :cond_3
    const/4 v0, 0x6

    if-ne p0, v0, :cond_5

    :goto_1
    iget p0, p1, LiE1;->c:F

    iget v0, p2, LiE1;->a:F

    cmpl-float p0, p0, v0

    if-lez p0, :cond_4

    iget p0, p1, LiE1;->a:F

    iget p1, p2, LiE1;->c:F

    cmpg-float p0, p0, p1

    if-gez p0, :cond_4

    return v2

    :cond_4
    return v1

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This function should only be used for 2-D focus search"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final j(Ljb0;LX31;)V
    .locals 8

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "visitChildren called on an unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    new-instance v0, LX31;

    const/16 v1, 0x10

    new-array v2, v1, [Lg11;

    invoke-direct {v0, v2}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->getChild$ui()Lg11;

    move-result-object v2

    if-nez v2, :cond_1

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object p0

    invoke-static {v0, p0}, LIK1;->K(LX31;Lg11;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v2}, LX31;->b(Ljava/lang/Object;)V

    :cond_2
    :goto_0
    iget p0, v0, LX31;->c:I

    if-eqz p0, :cond_e

    add-int/lit8 p0, p0, -0x1

    invoke-virtual {v0, p0}, LX31;->l(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lg11;

    invoke-virtual {p0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    and-int/lit16 v2, v2, 0x400

    if-nez v2, :cond_3

    invoke-static {v0, p0}, LIK1;->K(LX31;Lg11;)V

    goto :goto_0

    :cond_3
    :goto_1
    if-eqz p0, :cond_2

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v2

    and-int/lit16 v2, v2, 0x400

    if-eqz v2, :cond_d

    const/4 v2, 0x0

    move-object v3, v2

    :goto_2
    if-eqz p0, :cond_2

    instance-of v4, p0, Ljb0;

    if-eqz v4, :cond_6

    check-cast p0, Ljb0;

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v4

    iget-boolean v4, v4, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-eqz v4, :cond_4

    goto :goto_5

    :cond_4
    invoke-virtual {p0}, Ljb0;->t0()LXa0;

    move-result-object v4

    iget-boolean v4, v4, LXa0;->a:Z

    if-eqz v4, :cond_5

    invoke-virtual {p1, p0}, LX31;->b(Ljava/lang/Object;)V

    goto :goto_5

    :cond_5
    invoke-static {p0, p1}, LY51;->j(Ljb0;LX31;)V

    goto :goto_5

    :cond_6
    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/lit16 v4, v4, 0x400

    if-eqz v4, :cond_c

    instance-of v4, p0, LLQ;

    if-eqz v4, :cond_c

    move-object v4, p0

    check-cast v4, LLQ;

    iget-object v4, v4, LLQ;->b:Lg11;

    const/4 v5, 0x0

    :goto_3
    const/4 v6, 0x1

    if-eqz v4, :cond_b

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/lit16 v7, v7, 0x400

    if-eqz v7, :cond_a

    add-int/lit8 v5, v5, 0x1

    if-ne v5, v6, :cond_7

    move-object p0, v4

    goto :goto_4

    :cond_7
    if-nez v3, :cond_8

    new-instance v3, LX31;

    new-array v6, v1, [Lg11;

    invoke-direct {v3, v6}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_8
    if-eqz p0, :cond_9

    invoke-virtual {v3, p0}, LX31;->b(Ljava/lang/Object;)V

    move-object p0, v2

    :cond_9
    invoke-virtual {v3, v4}, LX31;->b(Ljava/lang/Object;)V

    :cond_a
    :goto_4
    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    goto :goto_3

    :cond_b
    if-ne v5, v6, :cond_c

    goto :goto_2

    :cond_c
    :goto_5
    invoke-static {v3}, LIK1;->M(LX31;)Lg11;

    move-result-object p0

    goto :goto_2

    :cond_d
    invoke-virtual {p0}, Lg11;->getChild$ui()Lg11;

    move-result-object p0

    goto :goto_1

    :cond_e
    return-void
.end method

.method public static final l(II)V
    .locals 4

    if-gt p0, p1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    const-string v1, ") is greater than size ("

    const-string v2, ")."

    const-string v3, "toIndex ("

    invoke-static {p0, v3, p1, v1, v2}, LGD0;->g(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final m(Landroid/content/Context;Lte0;)LKS0;
    .locals 9

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "featureManagerProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LKS0;

    new-instance v1, LLS0;

    invoke-static {p0}, LY51;->C(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "getPackageName(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v4, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lcom/onesignal/common/AndroidUtils;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_0

    const-string v4, "unknown"

    :cond_0
    const/16 v7, 0x10

    const/4 v8, 0x0

    const/4 v6, 0x0

    move-object v5, p0

    invoke-direct/range {v1 .. v8}, LLS0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lte0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v0, v1, p1}, LKS0;-><init>(LLS0;Lte0;)V

    return-object v0
.end method

.method public static n(ZLvU1;LyI0;I)Lgg2;
    .locals 6

    and-int/lit8 v0, p3, 0x4

    if-eqz v0, :cond_0

    sget-object p1, LvU1;->a:LvU1;

    :cond_0
    move-object v3, p1

    and-int/lit8 p1, p3, 0x8

    if-eqz p1, :cond_1

    sget-object p2, LyI0;->a:LyI0;

    :cond_1
    move-object v4, p2

    new-instance v0, Lgg2;

    const/4 v2, 0x1

    sget-object v5, LzI0;->a:LzI0;

    move v1, p0

    invoke-direct/range {v0 .. v5}, Lgg2;-><init>(ZZLyx;LyI0;LzI0;)V

    return-object v0
.end method

.method public static p(Landroid/content/Context;)Z
    .locals 2

    const-string v0, "com.facebook.react.modules.i18nmanager.I18nUtil"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles"

    const/4 v1, 0x1

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method public static q(LIW;Lvh1;J)V
    .locals 18

    move-object/from16 v0, p1

    instance-of v1, v0, Lth1;

    const-wide v2, 0xffffffffL

    const/16 v4, 0x20

    if-eqz v1, :cond_0

    check-cast v0, Lth1;

    iget-object v0, v0, Lth1;->a:LiE1;

    iget v1, v0, LiE1;->a:F

    iget v5, v0, LiE1;->b:F

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v6, v1

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v8, v1

    shl-long v4, v6, v4

    and-long v1, v8, v2

    or-long v3, v4, v1

    invoke-static {v0}, LY51;->R(LiE1;)J

    move-result-wide v5

    const/high16 v7, 0x3f800000    # 1.0f

    const/4 v8, 0x3

    move-object/from16 v0, p0

    move-wide/from16 v1, p2

    invoke-interface/range {v0 .. v8}, LIW;->p0(JJJFI)V

    return-void

    :cond_0
    move-object/from16 v1, p0

    move-wide/from16 v5, p2

    instance-of v7, v0, Luh1;

    sget-object v8, LG70;->a:LG70;

    if-eqz v7, :cond_2

    check-cast v0, Luh1;

    iget-object v7, v0, Luh1;->b:Lia;

    if-eqz v7, :cond_1

    invoke-interface {v1, v7, v5, v6, v8}, LIW;->r(Lkm1;JLJW;)V

    return-void

    :cond_1
    iget-object v0, v0, Luh1;->a:LMJ1;

    iget-wide v7, v0, LMJ1;->h:J

    shr-long/2addr v7, v4

    long-to-int v7, v7

    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    iget v8, v0, LMJ1;->a:F

    iget v9, v0, LMJ1;->b:F

    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    int-to-long v10, v8

    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    int-to-long v8, v8

    shl-long/2addr v10, v4

    and-long/2addr v8, v2

    or-long/2addr v8, v10

    invoke-virtual {v0}, LMJ1;->b()F

    move-result v10

    invoke-virtual {v0}, LMJ1;->a()F

    move-result v0

    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v10

    int-to-long v10, v10

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v12, v0

    shl-long/2addr v10, v4

    and-long/2addr v12, v2

    or-long/2addr v10, v12

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v12, v0

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v14, v0

    shl-long/2addr v12, v4

    and-long/2addr v2, v14

    or-long/2addr v2, v12

    move-wide/from16 v16, v8

    move-wide v7, v2

    move-wide/from16 v3, v16

    move-object v0, v1

    move-wide v1, v5

    move-wide v5, v10

    invoke-interface/range {v0 .. v8}, LIW;->e0(JJJJ)V

    return-void

    :cond_2
    instance-of v2, v0, Lsh1;

    if-eqz v2, :cond_3

    check-cast v0, Lsh1;

    iget-object v0, v0, Lsh1;->a:Lkm1;

    invoke-interface {v1, v0, v5, v6, v8}, LIW;->r(Lkm1;JLJW;)V

    return-void

    :cond_3
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
.end method

.method public static final r(J)J
    .locals 2

    const/4 v0, 0x1

    shl-long/2addr p0, v0

    const-wide/16 v0, 0x1

    add-long/2addr p0, v0

    sget-object v0, LZX;->b:LYX;

    sget v0, LbY;->a:I

    return-wide p0
.end method

.method public static final s(J)J
    .locals 6

    const-wide v0, -0x431bde82d7aL

    cmp-long v0, v0, p0

    if-gtz v0, :cond_0

    const-wide v0, 0x431bde82d7bL

    cmp-long v0, p0, v0

    if-gez v0, :cond_0

    const v0, 0xf4240

    int-to-long v0, v0

    mul-long/2addr p0, v0

    invoke-static {p0, p1}, LY51;->t(J)J

    move-result-wide p0

    return-wide p0

    :cond_0
    const-wide v2, -0x3fffffffffffffffL    # -2.0000000000000004

    const-wide v4, 0x3fffffffffffffffL    # 1.9999999999999998

    move-wide v0, p0

    invoke-static/range {v0 .. v5}, Lfk0;->s(JJJ)J

    move-result-wide p0

    invoke-static {p0, p1}, LY51;->r(J)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final t(J)J
    .locals 1

    const/4 v0, 0x1

    shl-long/2addr p0, v0

    sget-object v0, LZX;->b:LYX;

    sget v0, LbY;->a:I

    return-wide p0
.end method

.method public static final u(LtB0;Ldm;LyF0;Ljava/lang/Object;)V
    .locals 4

    const-string v0, "serializer"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lk12;

    sget-object v1, LQv2;->c:LQv2;

    sget-object v2, LQv2;->h:Lv10;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    new-array v2, v2, [LVB0;

    iget-object v3, p0, LtB0;->a:LEB0;

    iget-boolean v3, v3, LEB0;->d:Z

    if-eqz v3, :cond_0

    new-instance v3, LhC;

    invoke-direct {v3, p1, p0}, LhC;-><init>(Ldm;LtB0;)V

    goto :goto_0

    :cond_0
    new-instance v3, LOp;

    invoke-direct {v3, p1}, LOp;-><init>(Ldm;)V

    :goto_0
    invoke-direct {v0, v3, p0, v1, v2}, Lk12;-><init>(LOp;LtB0;LQv2;[LVB0;)V

    invoke-virtual {v0, p2, p3}, Lk12;->v(LyF0;Ljava/lang/Object;)V

    return-void
.end method

.method public static declared-synchronized v()V
    .locals 2

    const-class v0, LY51;

    monitor-enter v0

    :try_start_0
    sget-boolean v1, LY51;->b:Z

    if-nez v1, :cond_0

    const-string v1, "native-imagetranscoder"

    invoke-static {v1}, La61;->o0(Ljava/lang/String;)Z

    const/4 v1, 0x1

    sput-boolean v1, LY51;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public static final w(JJ)Z
    .locals 0

    cmp-long p0, p0, p2

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final x(LX31;LiE1;I)Ljb0;
    .locals 7

    const/4 v0, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne p2, v0, :cond_0

    iget v0, p1, LiE1;->c:F

    iget v3, p1, LiE1;->a:F

    sub-float/2addr v0, v3

    int-to-float v2, v2

    add-float/2addr v0, v2

    invoke-virtual {p1, v0, v1}, LiE1;->h(FF)LiE1;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x4

    if-ne p2, v0, :cond_1

    iget v0, p1, LiE1;->c:F

    iget v3, p1, LiE1;->a:F

    sub-float/2addr v0, v3

    int-to-float v2, v2

    add-float/2addr v0, v2

    neg-float v0, v0

    invoke-virtual {p1, v0, v1}, LiE1;->h(FF)LiE1;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x5

    if-ne p2, v0, :cond_2

    iget v0, p1, LiE1;->d:F

    iget v3, p1, LiE1;->b:F

    sub-float/2addr v0, v3

    int-to-float v2, v2

    add-float/2addr v0, v2

    invoke-virtual {p1, v1, v0}, LiE1;->h(FF)LiE1;

    move-result-object v0

    goto :goto_0

    :cond_2
    const/4 v0, 0x6

    if-ne p2, v0, :cond_5

    iget v0, p1, LiE1;->d:F

    iget v3, p1, LiE1;->b:F

    sub-float/2addr v0, v3

    int-to-float v2, v2

    add-float/2addr v0, v2

    neg-float v0, v0

    invoke-virtual {p1, v1, v0}, LiE1;->h(FF)LiE1;

    move-result-object v0

    :goto_0
    iget-object v1, p0, LX31;->a:[Ljava/lang/Object;

    iget p0, p0, LX31;->c:I

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_1
    if-ge v3, p0, :cond_4

    aget-object v4, v1, v3

    check-cast v4, Ljb0;

    invoke-static {v4}, Laz0;->v(Ljb0;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v4}, Laz0;->m(Ljb0;)LiE1;

    move-result-object v5

    invoke-static {v5, v0, p1, p2}, LY51;->G(LiE1;LiE1;LiE1;I)Z

    move-result v6

    if-eqz v6, :cond_3

    move-object v2, v4

    move-object v0, v5

    :cond_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_4
    return-object v2

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This function should only be used for 2-D focus search"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final y(Ljb0;ILkotlin/jvm/functions/Function1;)Z
    .locals 4

    new-instance v0, LX31;

    const/16 v1, 0x10

    new-array v1, v1, [Ljb0;

    invoke-direct {v0, v1}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-static {p0, v0}, LY51;->j(Ljb0;LX31;)V

    iget v1, v0, LX31;->c:I

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-gt v1, v2, :cond_1

    if-nez v1, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    :cond_0
    iget-object p0, v0, LX31;->a:[Ljava/lang/Object;

    aget-object p0, p0, v3

    :goto_0
    check-cast p0, Ljb0;

    if-eqz p0, :cond_6

    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0

    :cond_1
    const/4 v1, 0x7

    const/4 v2, 0x4

    if-ne p1, v1, :cond_2

    move p1, v2

    :cond_2
    if-ne p1, v2, :cond_3

    goto :goto_1

    :cond_3
    const/4 v1, 0x6

    if-ne p1, v1, :cond_4

    :goto_1
    invoke-static {p0}, Laz0;->m(Ljb0;)LiE1;

    move-result-object p0

    new-instance v1, LiE1;

    iget v2, p0, LiE1;->a:F

    iget p0, p0, LiE1;->b:F

    invoke-direct {v1, v2, p0, v2, p0}, LiE1;-><init>(FFFF)V

    goto :goto_3

    :cond_4
    const/4 v1, 0x3

    if-ne p1, v1, :cond_5

    goto :goto_2

    :cond_5
    const/4 v1, 0x5

    if-ne p1, v1, :cond_7

    :goto_2
    invoke-static {p0}, Laz0;->m(Ljb0;)LiE1;

    move-result-object p0

    new-instance v1, LiE1;

    iget v2, p0, LiE1;->c:F

    iget p0, p0, LiE1;->d:F

    invoke-direct {v1, v2, p0, v2, p0}, LiE1;-><init>(FFFF)V

    :goto_3
    invoke-static {v0, v1, p1}, LY51;->x(LX31;LiE1;I)Ljb0;

    move-result-object p0

    if-eqz p0, :cond_6

    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0

    :cond_6
    return v3

    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This function should only be used for 2-D focus search"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static z(IIII)J
    .locals 4

    const v0, 0x3fffe

    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    move-result p2

    const v1, 0x7fffffff

    if-ne p3, v1, :cond_0

    move p3, v1

    goto :goto_0

    :cond_0
    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    move-result p3

    :goto_0
    if-ne p3, v1, :cond_1

    move v2, p2

    goto :goto_1

    :cond_1
    move v2, p3

    :goto_1
    const/16 v3, 0x1fff

    if-ge v2, v3, :cond_2

    goto :goto_2

    :cond_2
    const/16 v0, 0x7fff

    if-ge v2, v0, :cond_3

    const v0, 0xfffe

    goto :goto_2

    :cond_3
    const v0, 0xffff

    if-ge v2, v0, :cond_4

    const/16 v0, 0x7ffe

    goto :goto_2

    :cond_4
    const v0, 0x3ffff

    if-ge v2, v0, :cond_6

    const/16 v0, 0x1ffe

    :goto_2
    if-ne p1, v1, :cond_5

    goto :goto_3

    :cond_5
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    move-result v1

    :goto_3
    invoke-static {v0, p0}, Ljava/lang/Math;->min(II)I

    move-result p0

    invoke-static {p0, v1, p2, p3}, LtE;->a(IIII)J

    move-result-wide p0

    return-wide p0

    :cond_6
    invoke-static {v2}, LtE;->l(I)Ljava/lang/Void;

    new-instance p0, Lkotlin/KotlinNothingValueException;

    invoke-direct {p0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p0
.end method


# virtual methods
.method public abstract Y(I[BI)V
.end method

.method public animatedShouldSignalBatch()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public commonTestFlag()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public cxxNativeAnimatedEnabled()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public cxxNativeAnimatedRemoveJsSync()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public disableMainQueueSyncDispatchIOS()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public disableMountItemReorderingAndroid()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public disableTextLayoutManagerCacheAndroid()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableAccessibilityOrder()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableAccumulatedUpdatesInRawPropsAndroid()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableAndroidTextMeasurementOptimizations()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableCppPropsIteratorSetter()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableCustomFocusSearchOnClippedElementsAndroid()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public enableDestroyShadowTreeRevisionAsync()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableDoubleMeasurementFixAndroid()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableEagerRootViewAttachment()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableFabricLogs()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableFixForParentTagDuringReparenting()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableFontScaleChangesUpdatingLayout()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableIOSTextBaselineOffsetPerLine()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableIOSViewClipToPaddingBox()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableInteropViewManagerClassLookUpOptimizationIOS()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableLayoutAnimationsOnAndroid()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableLayoutAnimationsOnIOS()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public enableMainQueueCoordinatorOnIOS()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableMainQueueModulesOnIOS()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableModuleArgumentNSNullConversionIOS()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableNativeCSSParsing()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableNetworkEventReporting()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableNewBackgroundAndBorderDrawables()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public enablePreparedTextLayout()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enablePropsUpdateReconciliationAndroid()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableResourceTimingAPI()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableSynchronousStateUpdates()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableViewCulling()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableViewRecycling()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableViewRecyclingForText()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public enableViewRecyclingForView()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public enableVirtualViewDebugFeatures()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableVirtualViewRenderState()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public enableVirtualViewWindowFocusDetection()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public fixMappingOfEventPrioritiesBetweenFabricAndReact()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public fuseboxEnabledRelease()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public fuseboxNetworkInspectionEnabled()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public hideOffscreenVirtualViewsOnIOS()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public abstract o()Ljava/lang/Object;
.end method

.method public preparedTextCacheSize()D
    .locals 2

    const-wide/high16 v0, 0x4069000000000000L    # 200.0

    return-wide v0
.end method

.method public preventShadowTreeCommitExhaustion()Z
    .locals 1

    instance-of v0, p0, LLA1;

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, LY51;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-virtual {p0}, LY51;->o()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_0
    .end packed-switch
.end method

.method public traceTurboModulePromiseRejectionsOnAndroid()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public updateRuntimeShadowNodeReferencesOnCommit()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public useAlwaysAvailableJSErrorHandling()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public useFabricInterop()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public useNativeEqualsInNativeReadableArrayAndroid()Z
    .locals 1

    instance-of v0, p0, LLA1;

    return v0
.end method

.method public useNativeTransformHelperAndroid()Z
    .locals 1

    instance-of v0, p0, LLA1;

    return v0
.end method

.method public useOptimizedEventBatchingOnAndroid()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public useRawPropsJsiValue()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public useShadowNodeStateOnClone()Z
    .locals 1

    instance-of v0, p0, LMA1;

    return v0
.end method

.method public virtualViewPrerenderRatio()D
    .locals 2

    const-wide/high16 v0, 0x4014000000000000L    # 5.0

    return-wide v0
.end method
