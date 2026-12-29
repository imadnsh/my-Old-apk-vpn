.class public abstract Ldu2;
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

.method public static c(I)Ljava/lang/Integer;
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

.method public static d(I)Ljava/lang/Integer;
    .locals 1

    const/16 v0, -0x17

    if-lt p0, v0, :cond_1

    const/16 v0, 0x17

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

.method public static f(I)Ljava/lang/Integer;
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

.method public static g(I)Ljava/lang/Integer;
    .locals 1

    const/16 v0, -0x17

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

.method public static final h(LSw0;)Lax0;
    .locals 4

    new-instance v0, Lax0;

    iget v1, p0, LSw0;->a:I

    iget v2, p0, LSw0;->b:I

    iget v3, p0, LSw0;->c:I

    iget p0, p0, LSw0;->d:I

    invoke-direct {v0, v1, v2, v3, p0}, Lax0;-><init>(IIII)V

    return-object v0
.end method
