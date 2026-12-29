.class public final LkH;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic a:Ljava/util/Comparator;

.field public final synthetic b:LmH;

.field public final synthetic c:J


# direct methods
.method public constructor <init>(Ljava/util/Comparator;LmH;J)V
    .locals 0

    iput-object p1, p0, LkH;->a:Ljava/util/Comparator;

    iput-object p2, p0, LkH;->b:LmH;

    iput-wide p3, p0, LkH;->c:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 6

    const-wide/high16 v0, -0x8000000000000000L

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iget-object v1, p0, LkH;->a:Ljava/util/Comparator;

    invoke-interface {v1, p1, p2}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v1

    if-eqz v1, :cond_0

    return v1

    :cond_0
    check-cast p2, LgH;

    sget-object v1, LlH;->a:LlH;

    iget-object p2, p2, LgH;->a:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p0, LkH;->b:LmH;

    invoke-static {p2, v1}, LlH;->e(Ljava/lang/String;LmH;)Ljava/lang/Long;

    move-result-object p2

    iget-wide v2, p0, LkH;->c:J

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    cmp-long p2, v4, v2

    if-lez p2, :cond_1

    move-wide v4, v2

    :cond_1
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    goto :goto_0

    :cond_2
    move-object p2, v0

    :goto_0
    check-cast p1, LgH;

    iget-object p1, p1, LgH;->a:Ljava/lang/String;

    invoke-static {p1, v1}, LlH;->e(Ljava/lang/String;LmH;)Ljava/lang/Long;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long p1, v0, v2

    if-lez p1, :cond_3

    goto :goto_1

    :cond_3
    move-wide v2, v0

    :goto_1
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    :cond_4
    invoke-static {p2, v0}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1
.end method
