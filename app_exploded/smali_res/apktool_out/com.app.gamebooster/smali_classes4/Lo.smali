.class public abstract LLo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LId2;


# virtual methods
.method public final transform(Landroid/content/Context;LJH1;II)LJH1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LJH1;",
            "II)",
            "LJH1;"
        }
    .end annotation

    .line 1
    invoke-static {p3, p4}, Lfl2;->i(II)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 2
    invoke-static {p1}, Lcom/bumptech/glide/a;->a(Landroid/content/Context;)Lcom/bumptech/glide/a;

    move-result-object p1

    .line 3
    iget-object p1, p1, Lcom/bumptech/glide/a;->a:LJo;

    .line 4
    invoke-interface {p2}, LJH1;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Bitmap;

    const/high16 v1, -0x80000000

    if-ne p3, v1, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result p3

    :cond_0
    if-ne p4, v1, :cond_1

    .line 6
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p4

    .line 7
    :cond_1
    invoke-virtual {p0, p1, v0, p3, p4}, LLo;->transform(LJo;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    move-result-object p3

    .line 8
    invoke-virtual {v0, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_2

    return-object p2

    .line 9
    :cond_2
    invoke-static {p1, p3}, LKo;->b(LJo;Landroid/graphics/Bitmap;)LKo;

    move-result-object p1

    return-object p1

    .line 10
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, " or height: "

    const-string v0, " less than or equal to zero and not Target.SIZE_ORIGINAL"

    .line 11
    const-string v1, "Cannot apply transformation on width: "

    invoke-static {p3, v1, p4, p2, v0}, LGD0;->g(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 12
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public abstract transform(LJo;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
.end method
