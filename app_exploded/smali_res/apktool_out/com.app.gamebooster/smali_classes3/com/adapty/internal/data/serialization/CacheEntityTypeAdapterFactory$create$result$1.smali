.class public final Lcom/adapty/internal/data/serialization/CacheEntityTypeAdapterFactory$create$result$1;
.super Lpf2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/data/serialization/CacheEntityTypeAdapterFactory;->create(LTi0;LRg2;)Lpf2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lpf2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "com/adapty/internal/data/serialization/CacheEntityTypeAdapterFactory$create$result$1",
        "Lpf2;",
        "LHC0;",
        "out",
        "value",
        "LTi2;",
        "write",
        "(LHC0;Ljava/lang/Object;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;)Ljava/lang/Object;",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $delegateAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field

.field final synthetic $elementAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lpf2;Lpf2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lpf2;",
            "Lpf2;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/data/serialization/CacheEntityTypeAdapterFactory$create$result$1;->$delegateAdapter:Lpf2;

    iput-object p2, p0, Lcom/adapty/internal/data/serialization/CacheEntityTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public read(LpC0;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpC0;",
            ")TT;"
        }
    .end annotation

    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "cached_at"

    const-string v2, "version"

    const-string v3, "in"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, Lcom/adapty/internal/data/serialization/CacheEntityTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-virtual {v3, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1

    const/4 v3, 0x0

    :try_start_0
    invoke-virtual {p1, v1}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, LPB0;->l()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v4

    goto :goto_0

    :cond_0
    move-object v4, v3

    goto :goto_1

    :goto_0
    invoke-static {v4}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v4

    :goto_1
    instance-of v5, v4, LiI1;

    if-eqz v5, :cond_1

    move-object v4, v3

    :cond_1
    check-cast v4, Ljava/lang/Long;

    :try_start_1
    invoke-virtual {p1, v2}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v5

    if-eqz v5, :cond_2

    invoke-virtual {v5}, LPB0;->d()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v5

    goto :goto_2

    :cond_2
    move-object v5, v3

    goto :goto_3

    :goto_2
    invoke-static {v5}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v5

    :goto_3
    instance-of v6, v5, LiI1;

    if-eqz v6, :cond_3

    goto :goto_4

    :cond_3
    move-object v3, v5

    :goto_4
    check-cast v3, Ljava/lang/Integer;

    if-eqz v4, :cond_4

    if-nez v3, :cond_5

    invoke-virtual {p1, v0, v2}, LgC0;->q(Ljava/lang/Number;Ljava/lang/String;)V

    goto :goto_5

    :cond_4
    new-instance v3, LgC0;

    invoke-direct {v3}, LgC0;-><init>()V

    const-string v4, "value"

    invoke-virtual {v3, v4, p1}, LgC0;->o(Ljava/lang/String;LPB0;)V

    const-wide/16 v4, 0x0

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-virtual {v3, p1, v1}, LgC0;->q(Ljava/lang/Number;Ljava/lang/String;)V

    invoke-virtual {v3, v0, v2}, LgC0;->q(Ljava/lang/Number;Ljava/lang/String;)V

    move-object p1, v3

    :cond_5
    :goto_5
    iget-object v0, p0, Lcom/adapty/internal/data/serialization/CacheEntityTypeAdapterFactory$create$result$1;->$delegateAdapter:Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHC0;",
            "TT;)V"
        }
    .end annotation

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/serialization/CacheEntityTypeAdapterFactory$create$result$1;->$delegateAdapter:Lpf2;

    invoke-virtual {v0, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method
