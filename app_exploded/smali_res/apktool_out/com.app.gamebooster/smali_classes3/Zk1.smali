.class public abstract LZk1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:LYk1;

.field public static final c:LKk1;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    const/16 v0, 0x38

    int-to-float v0, v0

    sput v0, LZk1;->a:F

    new-instance v11, LYk1;

    const/4 v0, 0x0

    invoke-direct {v11, v0}, LYk1;-><init>(I)V

    sput-object v11, LZk1;->b:LYk1;

    sget-object v1, LFg1;->a:LFg1;

    sget-object v8, LeZ;->i:LeZ;

    new-instance v9, LJK0;

    const/4 v1, 0x2

    invoke-direct {v9, v1}, LJK0;-><init>(I)V

    sget-object v1, Lp00;->a:Lp00;

    invoke-static {v1}, LZI;->b(LHG;)LuF;

    move-result-object v10

    const/16 v1, 0xf

    invoke-static {v0, v0, v1}, LtE;->b(III)J

    move-result-wide v12

    new-instance v1, LKk1;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v13}, LKk1;-><init>(IIIIIILMW1;LoX0;LSG;LcR;J)V

    sput-object v1, LZk1;->c:LKk1;

    return-void
.end method

.method public static final a(LKk1;I)J
    .locals 8

    iget v0, p0, LKk1;->c:I

    iget v1, p0, LKk1;->b:I

    add-int/2addr v1, v0

    int-to-long v2, p1

    int-to-long v4, v1

    mul-long/2addr v2, v4

    iget p1, p0, LKk1;->f:I

    neg-int p1, p1

    int-to-long v4, p1

    add-long/2addr v2, v4

    iget v1, p0, LKk1;->d:I

    int-to-long v4, v1

    add-long/2addr v2, v4

    int-to-long v4, v0

    sub-long/2addr v2, v4

    iget-object v0, p0, LKk1;->e:LFg1;

    sget-object v4, LFg1;->b:LFg1;

    if-ne v0, v4, :cond_0

    invoke-virtual {p0}, LKk1;->e()J

    move-result-wide v4

    const/16 v0, 0x20

    shr-long/2addr v4, v0

    :goto_0
    long-to-int v0, v4

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, LKk1;->e()J

    move-result-wide v4

    const-wide v6, 0xffffffffL

    and-long/2addr v4, v6

    goto :goto_0

    :goto_1
    iget-object v4, p0, LKk1;->n:LMW1;

    iget p0, p0, LKk1;->b:I

    invoke-interface {v4, v0, p0, p1, v1}, LMW1;->h(IIII)I

    move-result p0

    const/4 p1, 0x0

    invoke-static {p0, p1, v0}, Lfk0;->r(III)I

    move-result p0

    sub-int/2addr v0, p0

    int-to-long p0, v0

    sub-long/2addr v2, p0

    const-wide/16 p0, 0x0

    cmp-long v0, v2, p0

    if-gez v0, :cond_1

    return-wide p0

    :cond_1
    return-wide v2
.end method
