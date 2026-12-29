.class public final LF7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lxb2;


# instance fields
.field public final a:Lxb2;

.field public b:F

.field public c:F

.field public d:LMb;

.field public final e:Lg41;


# direct methods
.method public constructor <init>(Lxb2;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LF7;->a:Lxb2;

    invoke-interface {p1}, Lxb2;->h()I

    move-result v0

    rem-int/lit8 v0, v0, 0xc

    int-to-float v0, v0

    const v1, 0x3f060a92

    mul-float/2addr v0, v1

    const v1, 0x3fc90fdb

    sub-float/2addr v0, v1

    iput v0, p0, LF7;->b:F

    invoke-interface {p1}, Lxb2;->f()I

    move-result p1

    int-to-float p1, p1

    const v0, 0x3dd67750

    mul-float/2addr p1, v0

    sub-float/2addr p1, v1

    iput p1, p0, LF7;->c:F

    iget p1, p0, LF7;->b:F

    invoke-static {p1}, Lrh0;->a(F)LMb;

    move-result-object p1

    iput-object p1, p0, LF7;->d:LMb;

    new-instance p1, Lg41;

    invoke-direct {p1}, Lg41;-><init>()V

    iput-object p1, p0, LF7;->e:Lg41;

    return-void
.end method

.method public static k(F)F
    .locals 6

    float-to-double v0, p0

    const-wide v2, 0x401921fb54442d18L    # 6.283185307179586

    rem-double/2addr v0, v2

    const-wide/16 v4, 0x0

    cmpg-double p0, v0, v4

    if-gez p0, :cond_0

    add-double/2addr v0, v2

    :cond_0
    double-to-float p0, v0

    return p0
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    iget-object v0, p0, LF7;->a:Lxb2;

    invoke-interface {v0, p1}, Lxb2;->a(Z)V

    return-void
.end method

.method public final b(I)V
    .locals 1

    iget-object v0, p0, LF7;->a:Lxb2;

    invoke-interface {v0, p1}, Lxb2;->b(I)V

    return-void
.end method

.method public final c()I
    .locals 1

    iget-object v0, p0, LF7;->a:Lxb2;

    invoke-interface {v0}, Lxb2;->c()I

    move-result v0

    return v0
.end method

.method public final d(I)V
    .locals 2

    rem-int/lit8 v0, p1, 0xc

    int-to-float v0, v0

    const v1, 0x3f060a92

    mul-float/2addr v0, v1

    const v1, 0x3fc90fdb

    sub-float/2addr v0, v1

    iput v0, p0, LF7;->b:F

    iget-object v0, p0, LF7;->a:Lxb2;

    invoke-interface {v0, p1}, Lxb2;->d(I)V

    invoke-interface {v0}, Lxb2;->c()I

    move-result p1

    if-nez p1, :cond_0

    iget p1, p0, LF7;->b:F

    invoke-static {p1}, Lrh0;->a(F)LMb;

    move-result-object p1

    iput-object p1, p0, LF7;->d:LMb;

    :cond_0
    return-void
.end method

.method public final e(I)V
    .locals 4

    const v0, 0x3dd67750

    int-to-float v1, p1

    mul-float/2addr v1, v0

    const v0, 0x3fc90fdb

    sub-float/2addr v1, v0

    iput v1, p0, LF7;->c:F

    iget-object v0, p0, LF7;->a:Lxb2;

    invoke-interface {v0, p1}, Lxb2;->e(I)V

    invoke-interface {v0}, Lxb2;->c()I

    move-result p1

    const/4 v1, 0x1

    if-ne p1, v1, :cond_0

    iget p1, p0, LF7;->c:F

    invoke-static {p1}, Lrh0;->a(F)LMb;

    move-result-object p1

    iput-object p1, p0, LF7;->d:LMb;

    :cond_0
    invoke-static {}, LeM;->J()LOW1;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    invoke-static {p1}, LeM;->c0(LOW1;)LOW1;

    move-result-object v2

    :try_start_0
    invoke-interface {v0}, Lxb2;->f()I

    move-result v3

    invoke-interface {v0, v3}, Lxb2;->e(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {p1, v2, v1}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    return-void

    :catchall_0
    move-exception v0

    invoke-static {p1, v2, v1}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw v0
.end method

.method public final f()I
    .locals 1

    iget-object v0, p0, LF7;->a:Lxb2;

    invoke-interface {v0}, Lxb2;->f()I

    move-result v0

    return v0
.end method

.method public final g()Z
    .locals 1

    iget-object v0, p0, LF7;->a:Lxb2;

    invoke-interface {v0}, Lxb2;->g()Z

    move-result v0

    return v0
.end method

.method public final h()I
    .locals 1

    iget-object v0, p0, LF7;->a:Lxb2;

    invoke-interface {v0}, Lxb2;->h()I

    move-result v0

    return v0
.end method

.method public final i()Z
    .locals 1

    iget-object v0, p0, LF7;->a:Lxb2;

    invoke-interface {v0}, Lxb2;->i()Z

    move-result v0

    return v0
.end method

.method public final j(F)F
    .locals 2

    iget-object v0, p0, LF7;->d:LMb;

    invoke-virtual {v0}, LMb;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    sub-float/2addr v0, p1

    :goto_0
    const p1, 0x40490fdb    # (float)Math.PI

    cmpl-float p1, v0, p1

    const v1, 0x40c90fdb

    if-lez p1, :cond_0

    sub-float/2addr v0, v1

    goto :goto_0

    :cond_0
    :goto_1
    const p1, -0x3fb6f025

    cmpg-float p1, v0, p1

    if-gtz p1, :cond_1

    add-float/2addr v0, v1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LF7;->d:LMb;

    invoke-virtual {p1}, LMb;->d()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    sub-float/2addr p1, v0

    return p1
.end method
