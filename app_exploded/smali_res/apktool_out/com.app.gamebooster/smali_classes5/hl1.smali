.class public abstract Lhl1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Laa;

.field public b:LDz;

.field public c:F

.field public d:LbJ0;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lhl1;->c:F

    sget-object v0, LbJ0;->a:LbJ0;

    iput-object v0, p0, Lhl1;->d:LbJ0;

    new-instance v0, LUc1;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LUc1;-><init>(Ljava/lang/Object;I)V

    return-void
.end method


# virtual methods
.method public abstract a(F)V
.end method

.method public abstract b(LDz;)V
.end method

.method public final c(LwJ0;JFLDz;)V
    .locals 6

    iget-object v0, p1, LwJ0;->a:Lvu;

    iget v1, p0, Lhl1;->c:F

    cmpg-float v1, v1, p4

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p4}, Lhl1;->a(F)V

    iput p4, p0, Lhl1;->c:F

    :goto_0
    iget-object v1, p0, Lhl1;->b:LDz;

    invoke-static {v1, p5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p0, p5}, Lhl1;->b(LDz;)V

    iput-object p5, p0, Lhl1;->b:LDz;

    :cond_1
    invoke-virtual {p1}, LwJ0;->getLayoutDirection()LbJ0;

    move-result-object p5

    iget-object v1, p0, Lhl1;->d:LbJ0;

    if-eq v1, p5, :cond_2

    iput-object p5, p0, Lhl1;->d:LbJ0;

    :cond_2
    invoke-interface {v0}, LIW;->b()J

    move-result-wide v1

    const/16 p5, 0x20

    shr-long/2addr v1, p5

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    shr-long v2, p2, p5

    long-to-int p5, v2

    invoke-static {p5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    sub-float/2addr v1, v2

    invoke-interface {v0}, LIW;->b()J

    move-result-wide v2

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    and-long/2addr p2, v4

    long-to-int p2, p2

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    sub-float/2addr v2, p3

    iget-object p3, v0, Lvu;->b:LHS;

    iget-object p3, p3, LHS;->a:Ljava/lang/Object;

    check-cast p3, LQ71;

    const/4 v3, 0x0

    invoke-virtual {p3, v3, v3, v1, v2}, LQ71;->w(FFFF)V

    cmpl-float p3, p4, v3

    const/high16 p4, -0x80000000

    if-lez p3, :cond_3

    :try_start_0
    invoke-static {p5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    cmpl-float p3, p3, v3

    if-lez p3, :cond_3

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    cmpl-float p2, p2, v3

    if-lez p2, :cond_3

    invoke-virtual {p0, p1}, Lhl1;->e(LIW;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    iget-object p2, v0, Lvu;->b:LHS;

    iget-object p2, p2, LHS;->a:Ljava/lang/Object;

    check-cast p2, LQ71;

    neg-float p3, v1

    neg-float p5, v2

    invoke-virtual {p2, p4, p4, p3, p5}, LQ71;->w(FFFF)V

    throw p1

    :cond_3
    :goto_1
    iget-object p1, v0, Lvu;->b:LHS;

    iget-object p1, p1, LHS;->a:Ljava/lang/Object;

    check-cast p1, LQ71;

    neg-float p2, v1

    neg-float p3, v2

    invoke-virtual {p1, p4, p4, p2, p3}, LQ71;->w(FFFF)V

    return-void
.end method

.method public abstract d()J
.end method

.method public abstract e(LIW;)V
.end method
