.class public final LTl2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZO1;


# instance fields
.field public final a:[J

.field public final b:[J

.field public final c:J

.field public final d:J

.field public final e:I


# direct methods
.method public constructor <init>([J[JJJI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTl2;->a:[J

    iput-object p2, p0, LTl2;->b:[J

    iput-wide p3, p0, LTl2;->c:J

    iput-wide p5, p0, LTl2;->d:J

    iput p7, p0, LTl2;->e:I

    return-void
.end method


# virtual methods
.method public final d(J)LUO1;
    .locals 9

    iget-object v0, p0, LTl2;->a:[J

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1, v1}, Landroidx/media3/common/util/Util;->binarySearchFloor([JJZZ)I

    move-result v2

    new-instance v3, LXO1;

    aget-wide v4, v0, v2

    iget-object v6, p0, LTl2;->b:[J

    aget-wide v7, v6, v2

    invoke-direct {v3, v4, v5, v7, v8}, LXO1;-><init>(JJ)V

    cmp-long p1, v4, p1

    if-gez p1, :cond_1

    array-length p1, v0

    sub-int/2addr p1, v1

    if-ne v2, p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, LXO1;

    add-int/2addr v2, v1

    aget-wide v4, v0, v2

    aget-wide v0, v6, v2

    invoke-direct {p1, v4, v5, v0, v1}, LXO1;-><init>(JJ)V

    new-instance p2, LUO1;

    invoke-direct {p2, v3, p1}, LUO1;-><init>(LXO1;LXO1;)V

    return-object p2

    :cond_1
    :goto_0
    new-instance p1, LUO1;

    invoke-direct {p1, v3, v3}, LUO1;-><init>(LXO1;LXO1;)V

    return-object p1
.end method

.method public final f()J
    .locals 2

    iget-wide v0, p0, LTl2;->d:J

    return-wide v0
.end method

.method public final g()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final h(J)J
    .locals 2

    iget-object v0, p0, LTl2;->b:[J

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1, v1}, Landroidx/media3/common/util/Util;->binarySearchFloor([JJZZ)I

    move-result p1

    iget-object p2, p0, LTl2;->a:[J

    aget-wide p1, p2, p1

    return-wide p1
.end method

.method public final j()I
    .locals 1

    iget v0, p0, LTl2;->e:I

    return v0
.end method

.method public final k()J
    .locals 2

    iget-wide v0, p0, LTl2;->c:J

    return-wide v0
.end method
