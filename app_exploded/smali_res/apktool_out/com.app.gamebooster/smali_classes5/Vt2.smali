.class public abstract LVt2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(I)Ljava/lang/Integer;
    .locals 2

    const/4 v0, 0x0

    if-ltz p0, :cond_1

    const/16 v1, 0x61

    if-le p0, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_1

    :cond_1
    :goto_0
    move-object v1, v0

    :goto_1
    if-nez v1, :cond_2

    return-object v0

    :cond_2
    add-int/lit16 v0, p0, -0x8f

    add-int/lit16 p0, p0, -0x8c

    add-int/2addr p0, v0

    div-int/lit8 p0, p0, 0x2

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method public static b(I)Ljava/lang/Integer;
    .locals 1

    const/16 v0, -0x8c

    if-lt p0, v0, :cond_1

    const/16 v0, -0x2c

    if-le p0, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static d(I)Ljava/lang/Integer;
    .locals 1

    const/16 v0, -0x14

    if-lt p0, v0, :cond_1

    const/4 v0, -0x3

    if-le p0, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static e(I)Ljava/lang/Integer;
    .locals 1

    const/16 v0, -0x71

    if-lt p0, v0, :cond_1

    const/16 v0, -0x33

    if-le p0, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static f(I)Ljava/lang/Integer;
    .locals 1

    const/16 v0, -0xa

    if-lt p0, v0, :cond_1

    const/16 v0, 0x28

    if-le p0, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static g(I)Ljava/lang/Integer;
    .locals 1

    if-ltz p0, :cond_1

    const/16 v0, 0xf

    if-le p0, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static h(I)Ljava/lang/Integer;
    .locals 1

    if-ltz p0, :cond_1

    const/4 v0, 0x4

    if-le p0, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static j(I)Ljava/lang/Integer;
    .locals 1

    if-ltz p0, :cond_1

    const/16 v0, 0x502

    if-le p0, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public abstract c(Landroid/view/animation/LinearInterpolator;Landroid/os/CancellationSignal;LiG0;)V
.end method

.method public abstract i(I)V
.end method

.method public abstract k()Z
.end method

.method public abstract l(Z)V
.end method

.method public abstract m(Z)V
.end method

.method public abstract n()V
.end method

.method public abstract o(I)V
.end method
