.class final Lwl;
.super Ll11;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll11;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "Lwl;",
        "Ll11;",
        "LHl;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:J

.field public final b:LRq;

.field public final c:F

.field public final d:LAS1;

.field public final e:LqL;


# direct methods
.method public constructor <init>(JLRq;LAS1;I)V
    .locals 2

    sget-object v0, LqL;->A:LqL;

    and-int/lit8 v1, p5, 0x1

    if-eqz v1, :cond_0

    sget-wide p1, Lzz;->g:J

    :cond_0
    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_1

    const/4 p3, 0x0

    :cond_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lwl;->a:J

    iput-object p3, p0, Lwl;->b:LRq;

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, Lwl;->c:F

    iput-object p4, p0, Lwl;->d:LAS1;

    iput-object v0, p0, Lwl;->e:LqL;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 3

    new-instance v0, LHl;

    invoke-direct {v0}, Lg11;-><init>()V

    iget-wide v1, p0, Lwl;->a:J

    iput-wide v1, v0, LHl;->a:J

    iget-object v1, p0, Lwl;->b:LRq;

    iput-object v1, v0, LHl;->b:LRq;

    iget v1, p0, Lwl;->c:F

    iput v1, v0, LHl;->c:F

    iget-object v1, p0, Lwl;->d:LAS1;

    iput-object v1, v0, LHl;->d:LAS1;

    const-wide v1, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v1, v0, LHl;->e:J

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 5

    instance-of v0, p1, Lwl;

    if-eqz v0, :cond_0

    check-cast p1, Lwl;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    const/4 v0, 0x0

    if-nez p1, :cond_1

    return v0

    :cond_1
    iget-wide v1, p0, Lwl;->a:J

    iget-wide v3, p1, Lwl;->a:J

    invoke-static {v1, v2, v3, v4}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lwl;->b:LRq;

    iget-object v2, p1, Lwl;->b:LRq;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget v1, p0, Lwl;->c:F

    iget v2, p1, Lwl;->c:F

    cmpg-float v1, v1, v2

    if-nez v1, :cond_2

    iget-object v1, p0, Lwl;->d:LAS1;

    iget-object p1, p1, Lwl;->d:LAS1;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 3

    sget v0, Lzz;->h:I

    iget-wide v0, p0, Lwl;->a:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lwl;->b:LRq;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget v2, p0, Lwl;->c:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget-object v1, p0, Lwl;->d:LAS1;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 0

    iget-object p1, p0, Lwl;->e:LqL;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final update(Lg11;)V
    .locals 2

    check-cast p1, LHl;

    iget-wide v0, p0, Lwl;->a:J

    iput-wide v0, p1, LHl;->a:J

    iget-object v0, p0, Lwl;->b:LRq;

    iput-object v0, p1, LHl;->b:LRq;

    iget v0, p0, Lwl;->c:F

    iput v0, p1, LHl;->c:F

    iget-object v0, p1, LHl;->d:LAS1;

    iget-object v1, p0, Lwl;->d:LAS1;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object v1, p1, LHl;->d:LAS1;

    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_0
    invoke-static {p1}, Laz0;->u(LHW;)V

    return-void
.end method
