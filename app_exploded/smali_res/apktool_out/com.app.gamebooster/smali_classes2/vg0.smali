.class public final Lvg0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LId2;


# instance fields
.field public final b:LId2;


# direct methods
.method public constructor <init>(LId2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "Argument must not be null"

    invoke-static {p1, v0}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lvg0;->b:LId2;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lvg0;

    if-eqz v0, :cond_0

    check-cast p1, Lvg0;

    iget-object v0, p0, Lvg0;->b:LId2;

    iget-object p1, p1, Lvg0;->b:LId2;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lvg0;->b:LId2;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final transform(Landroid/content/Context;LJH1;II)LJH1;
    .locals 4

    invoke-interface {p2}, LJH1;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ltg0;

    invoke-static {p1}, Lcom/bumptech/glide/a;->a(Landroid/content/Context;)Lcom/bumptech/glide/a;

    move-result-object v1

    iget-object v1, v1, Lcom/bumptech/glide/a;->a:LJo;

    iget-object v2, v0, Ltg0;->a:LHc;

    iget-object v2, v2, LHc;->b:Ljava/lang/Object;

    check-cast v2, LAg0;

    iget-object v2, v2, LAg0;->l:Landroid/graphics/Bitmap;

    new-instance v3, LKo;

    invoke-direct {v3, v1, v2}, LKo;-><init>(LJo;Landroid/graphics/Bitmap;)V

    iget-object v1, p0, Lvg0;->b:LId2;

    invoke-interface {v1, p1, v3, p3, p4}, LId2;->transform(Landroid/content/Context;LJH1;II)LJH1;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_0

    invoke-virtual {v3}, LKo;->recycle()V

    :cond_0
    invoke-interface {p1}, LJH1;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/Bitmap;

    iget-object p3, v0, Ltg0;->a:LHc;

    iget-object p3, p3, LHc;->b:Ljava/lang/Object;

    check-cast p3, LAg0;

    invoke-virtual {p3, v1, p1}, LAg0;->c(LId2;Landroid/graphics/Bitmap;)V

    return-object p2
.end method

.method public final updateDiskCacheKey(Ljava/security/MessageDigest;)V
    .locals 1

    iget-object v0, p0, Lvg0;->b:LId2;

    invoke-interface {v0, p1}, LKF0;->updateDiskCacheKey(Ljava/security/MessageDigest;)V

    return-void
.end method
