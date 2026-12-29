.class public abstract Lcom/vungle/ads/internal/embeddedbrowser/e0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Ljava/lang/String;Ljava/util/List;)Lcom/vungle/ads/internal/embeddedbrowser/d0;
    .locals 0

    if-nez p1, :cond_0

    .line 1
    sget-object p0, Lcom/vungle/ads/internal/embeddedbrowser/c0;->a:Lcom/vungle/ads/internal/embeddedbrowser/c0;

    return-object p0

    :cond_0
    if-nez p0, :cond_1

    const/4 p0, 0x0

    goto :goto_0

    .line 2
    :cond_1
    invoke-static {p0}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p0

    if-eqz p0, :cond_2

    .line 3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    .line 4
    :goto_0
    invoke-static {p1, p0}, Lcom/vungle/ads/internal/embeddedbrowser/e0;->a(Ljava/util/List;I)Lcom/vungle/ads/internal/embeddedbrowser/d0;

    move-result-object p0

    return-object p0

    .line 5
    :cond_2
    sget-boolean p0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p0, "index is not an integer, original click behavior"

    const-string p1, "EmbeddedBrowser"

    invoke-static {p1, p0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    new-instance p0, Lcom/vungle/ads/internal/embeddedbrowser/b0;

    const-string p1, "non_integer"

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/b0;-><init>(Ljava/lang/String;)V

    return-object p0
.end method

.method public static a(Ljava/util/List;I)Lcom/vungle/ads/internal/embeddedbrowser/d0;
    .locals 4

    if-nez p0, :cond_0

    .line 7
    sget-object p0, Lcom/vungle/ads/internal/embeddedbrowser/c0;->a:Lcom/vungle/ads/internal/embeddedbrowser/c0;

    return-object p0

    :cond_0
    const-string v0, ", original click behavior"

    const-string v1, "index "

    const-string v2, "EmbeddedBrowser"

    if-gez p1, :cond_1

    .line 8
    const-string p0, " is negative"

    .line 9
    invoke-static {p1, v1, p0}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 10
    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    new-instance p0, Lcom/vungle/ads/internal/embeddedbrowser/b0;

    const-string p1, "negative"

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/b0;-><init>(Ljava/lang/String;)V

    return-object p0

    .line 12
    :cond_1
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v3

    if-lt p1, v3, :cond_2

    .line 13
    const-string v3, " out of bounds ("

    .line 14
    invoke-static {p1, v1, v3}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 15
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 p0, 0x29

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 16
    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    new-instance p0, Lcom/vungle/ads/internal/embeddedbrowser/b0;

    const-string p1, "out_of_bounds"

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/b0;-><init>(Ljava/lang/String;)V

    return-object p0

    .line 18
    :cond_2
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/model/s;

    invoke-static {p0}, Lcom/vungle/ads/internal/embeddedbrowser/v;->a(Lcom/vungle/ads/internal/model/s;)Lcom/vungle/ads/internal/embeddedbrowser/x;

    move-result-object p0

    if-nez p0, :cond_3

    .line 19
    sget-boolean p0, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v0, "configs["

    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "] is {}, original click behavior"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    sget-object p0, Lcom/vungle/ads/internal/embeddedbrowser/z;->a:Lcom/vungle/ads/internal/embeddedbrowser/z;

    return-object p0

    .line 21
    :cond_3
    new-instance p1, Lcom/vungle/ads/internal/embeddedbrowser/a0;

    invoke-direct {p1, p0}, Lcom/vungle/ads/internal/embeddedbrowser/a0;-><init>(Lcom/vungle/ads/internal/embeddedbrowser/x;)V

    return-object p1
.end method
