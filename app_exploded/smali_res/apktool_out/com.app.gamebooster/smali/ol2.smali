.class public abstract Lol2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:J


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    int-to-long v0, v0

    const/16 v2, 0xc

    shl-long/2addr v0, v2

    .line 2
    iput-wide v0, p0, Lol2;->a:J

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    int-to-long v0, p1

    const/16 p1, 0xc

    shl-long/2addr v0, p1

    .line 5
    iput-wide v0, p0, Lol2;->a:J

    return-void
.end method


# virtual methods
.method public abstract a()Ljava/util/UUID;
.end method

.method public final b(JJ)Ljava/util/UUID;
    .locals 2

    const-wide/32 v0, -0xf001

    and-long/2addr p1, v0

    iget-wide v0, p0, Lol2;->a:J

    or-long/2addr p1, v0

    const-wide v0, 0x3fffffffffffffffL    # 1.9999999999999998

    and-long/2addr p3, v0

    const-wide/high16 v0, -0x8000000000000000L

    or-long/2addr p3, v0

    new-instance v0, Ljava/util/UUID;

    invoke-direct {v0, p1, p2, p3, p4}, Ljava/util/UUID;-><init>(JJ)V

    return-object v0
.end method
