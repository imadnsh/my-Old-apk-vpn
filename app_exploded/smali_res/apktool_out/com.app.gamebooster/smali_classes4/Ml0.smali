.class public final LMl0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LYs0;

.field public final synthetic j:Lht0;


# direct methods
.method public constructor <init>(LYs0;Lht0;)V
    .locals 0

    iput-object p1, p0, LMl0;->i:LYs0;

    iput-object p2, p0, LMl0;->j:Lht0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, LDm0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LPt0;

    const-string v0, "message"

    iget-object v1, p0, LMl0;->i:LYs0;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "page"

    iget-object v2, p0, LMl0;->j:Lht0;

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, v1, LYs0;->k:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, LUt0;

    const/4 v3, 0x0

    invoke-direct {v0, p1, v1, v2, v3}, LUt0;-><init>(LPt0;LYs0;Lht0;LyF;)V

    const/4 p1, 0x1

    invoke-static {v0, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
