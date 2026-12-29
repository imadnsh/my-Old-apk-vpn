.class public final LGq;
.super Lg11;
.source "SourceFile"

# interfaces
.implements Luq;
.implements LTI0;


# instance fields
.field public a:LQE;

.field public b:Z


# direct methods
.method public static final r0(LGq;Lk91;Lf3;)LiE1;
    .locals 2

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-boolean v0, p0, LGq;->b:Z

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {p0}, LIK1;->r0(LJQ;)Lk91;

    move-result-object p0

    invoke-virtual {p1}, Lk91;->k()Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v1

    :goto_0
    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {p2}, Lf3;->invoke()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LiE1;

    if-nez p2, :cond_4

    :goto_1
    return-object v1

    :cond_4
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lk91;->C(LYI0;Z)LiE1;

    move-result-object p0

    invoke-virtual {p0}, LiE1;->d()J

    move-result-wide p0

    invoke-virtual {p2, p0, p1}, LiE1;->i(J)LiE1;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final N(LYI0;)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, LGq;->b:Z

    return-void
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final i0(Lk91;Lf3;LAF;)Ljava/lang/Object;
    .locals 6

    new-instance v4, Lrl;

    const/4 v0, 0x1

    invoke-direct {v4, p0, p1, p2, v0}, Lrl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v0, LFq;

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v0 .. v5}, LFq;-><init>(LGq;Lk91;Lf3;Lrl;LyF;)V

    invoke-static {v0, p3}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
