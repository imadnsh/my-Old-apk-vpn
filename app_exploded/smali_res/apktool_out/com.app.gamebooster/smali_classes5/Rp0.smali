.class public final LRp0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/net/InetAddress;

.field public b:J

.field public c:J

.field public d:J

.field public e:I

.field public f:I


# direct methods
.method public constructor <init>(Ljava/net/InetAddress;)V
    .locals 2

    const-string v0, "ip"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRp0;->a:Ljava/net/InetAddress;

    const-wide v0, 0x7fffffffffffffffL

    iput-wide v0, p0, LRp0;->c:J

    const-wide/high16 v0, -0x8000000000000000L

    iput-wide v0, p0, LRp0;->d:J

    return-void
.end method


# virtual methods
.method public final a(LCg2;)LCp0;
    .locals 14

    instance-of v0, p1, LBp0;

    if-eqz v0, :cond_1

    iget-wide v1, p0, LRp0;->b:J

    move-object v3, p1

    check-cast v3, LBp0;

    iget-wide v3, v3, LBp0;->i:J

    add-long/2addr v1, v3

    iput-wide v1, p0, LRp0;->b:J

    iget-wide v1, p0, LRp0;->c:J

    cmp-long v1, v1, v3

    if-lez v1, :cond_0

    iput-wide v3, p0, LRp0;->c:J

    :cond_0
    iget-wide v1, p0, LRp0;->d:J

    cmp-long v1, v1, v3

    if-gez v1, :cond_1

    iput-wide v3, p0, LRp0;->d:J

    :cond_1
    iget v1, p0, LRp0;->e:I

    add-int/lit8 v4, v1, 0x1

    iput v4, p0, LRp0;->e:I

    if-eqz v0, :cond_2

    iget v0, p0, LRp0;->f:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, LRp0;->f:I

    :cond_2
    iget v5, p0, LRp0;->f:I

    const/high16 v0, 0x3f800000    # 1.0f

    if-eqz v4, :cond_3

    int-to-float v1, v5

    int-to-float v2, v4

    div-float/2addr v1, v2

    sub-float/2addr v0, v1

    :cond_3
    move v6, v0

    if-lez v5, :cond_4

    iget-wide v8, p0, LRp0;->c:J

    iget-wide v12, p0, LRp0;->d:J

    iget-wide v0, p0, LRp0;->b:J

    long-to-float v0, v0

    int-to-float v1, v5

    div-float/2addr v0, v1

    float-to-double v0, v0

    invoke-static {v0, v1}, Lfk0;->m0(D)J

    move-result-wide v10

    new-instance v7, Lvp0;

    invoke-direct/range {v7 .. v13}, Lvp0;-><init>(JJJ)V

    goto :goto_0

    :cond_4
    const/4 v7, 0x0

    :goto_0
    new-instance v2, LCp0;

    iget-object v3, p0, LRp0;->a:Ljava/net/InetAddress;

    move-object v8, p1

    invoke-direct/range {v2 .. v8}, LCp0;-><init>(Ljava/net/InetAddress;IIFLvp0;LCg2;)V

    return-object v2
.end method
