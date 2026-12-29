.class public final LzC1;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LzC1;Lsz1;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Lsz1;->getStagedInputType()I

    move-result p0

    and-int/lit16 p0, p0, 0x3002

    if-eqz p0, :cond_0

    invoke-virtual {p1}, Lsz1;->getStagedInputType()I

    move-result p0

    const/16 v0, 0x80

    and-int/2addr p0, v0

    if-eqz p0, :cond_0

    const/16 p0, 0x10

    invoke-static {p1, v0, p0}, LzC1;->c(Lsz1;II)V

    :cond_0
    return-void
.end method

.method public static final b(LzC1;)Z
    .locals 3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    const-string v0, "MANUFACTURER"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "toLowerCase(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    const-string/jumbo v0, "xiaomi"

    invoke-static {p0, v0, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    return v2
.end method

.method public static c(Lsz1;II)V
    .locals 1

    invoke-virtual {p0}, Lsz1;->getStagedInputType()I

    move-result v0

    not-int p1, p1

    and-int/2addr p1, v0

    or-int/2addr p1, p2

    invoke-virtual {p0, p1}, Lsz1;->setStagedInputType(I)V

    return-void
.end method
