.class public final LiH;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:LmH;


# direct methods
.method public constructor <init>(JLmH;)V
    .locals 0

    iput-wide p1, p0, LiH;->a:J

    iput-object p3, p0, LiH;->b:LmH;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 12

    check-cast p2, LgH;

    sget-object v0, LlH;->a:LlH;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LiH;->b:LmH;

    invoke-static {p2, v0}, LlH;->a(LgH;LmH;)Ljava/lang/Long;

    move-result-object v1

    iget-wide v2, v0, LmH;->a:J

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    const/4 v7, 0x0

    iget-wide v8, p0, LiH;->a:J

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    sub-long/2addr v10, v8

    cmp-long v1, v10, v2

    if-lez v1, :cond_0

    move p2, v7

    goto :goto_0

    :cond_0
    invoke-static {p2, v0}, LlH;->a(LgH;LmH;)Ljava/lang/Long;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    sub-long v10, v8, v10

    cmp-long v1, v10, v2

    if-lez v1, :cond_1

    move p2, v6

    goto :goto_0

    :cond_1
    invoke-static {p2, v0}, LlH;->a(LgH;LmH;)Ljava/lang/Long;

    move-result-object p2

    if-nez p2, :cond_2

    move p2, v5

    goto :goto_0

    :cond_2
    move p2, v4

    :goto_0
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    check-cast p1, LgH;

    invoke-static {p1, v0}, LlH;->a(LgH;LmH;)Ljava/lang/Long;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    sub-long/2addr v10, v8

    cmp-long v1, v10, v2

    if-lez v1, :cond_3

    move v4, v7

    goto :goto_1

    :cond_3
    invoke-static {p1, v0}, LlH;->a(LgH;LmH;)Ljava/lang/Long;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    sub-long/2addr v8, v10

    cmp-long v1, v8, v2

    if-lez v1, :cond_4

    move v4, v6

    goto :goto_1

    :cond_4
    invoke-static {p1, v0}, LlH;->a(LgH;LmH;)Ljava/lang/Long;

    move-result-object p1

    if-nez p1, :cond_5

    move v4, v5

    :cond_5
    :goto_1
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p2, p1}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1
.end method
