.class public final Lgv0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LX31;

.field public final b:LOl1;

.field public c:J

.field public final d:LOl1;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LX31;

    const/16 v1, 0x10

    new-array v1, v1, [Ldv0;

    invoke-direct {v0, v1}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object v0, p0, Lgv0;->a:LX31;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p0, Lgv0;->b:LOl1;

    const-wide/high16 v0, -0x8000000000000000L

    iput-wide v0, p0, Lgv0;->c:J

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p0, Lgv0;->d:LOl1;

    return-void
.end method


# virtual methods
.method public final a(LXB;I)V
    .locals 6

    check-cast p1, LfC;

    const v0, -0x12f4f699

    invoke-virtual {p1, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p1, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, p2

    and-int/lit8 v2, v0, 0x3

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eq v2, v1, :cond_1

    move v1, v3

    goto :goto_1

    :cond_1
    move v1, v4

    :goto_1
    and-int/2addr v0, v3

    invoke-virtual {p1, v0, v1}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    sget-object v2, LWB;->a:LZ81;

    if-ne v0, v2, :cond_2

    invoke-static {v1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    invoke-virtual {p1, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2
    check-cast v0, LV31;

    iget-object v3, p0, Lgv0;->d:LOl1;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_4

    iget-object v3, p0, Lgv0;->b:LOl1;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_3

    :cond_3
    const v0, -0x90e1985

    invoke-virtual {p1, v0}, LfC;->Y(I)V

    :goto_2
    invoke-virtual {p1, v4}, LfC;->p(Z)V

    goto :goto_4

    :cond_4
    :goto_3
    const v3, -0x8a21ce8

    invoke-virtual {p1, v3}, LfC;->Y(I)V

    invoke-virtual {p1, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_5

    if-ne v5, v2, :cond_6

    :cond_5
    new-instance v5, Lfv0;

    invoke-direct {v5, v0, p0, v1}, Lfv0;-><init>(LV31;Lgv0;LyF;)V

    invoke-virtual {p1, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    check-cast v5, Lkotlin/jvm/functions/Function2;

    invoke-static {p1, p0, v5}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    goto :goto_2

    :cond_7
    invoke-virtual {p1}, LfC;->R()V

    :goto_4
    invoke-virtual {p1}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_8

    new-instance v0, Lca;

    const/4 v1, 0x6

    invoke-direct {v0, p0, p2, v1}, Lca;-><init>(Ljava/lang/Object;II)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_8
    return-void
.end method
