.class public final LLl0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LYs0;

.field public final synthetic j:Lbt0;


# direct methods
.method public constructor <init>(LYs0;Lbt0;)V
    .locals 0

    iput-object p1, p0, LLl0;->i:LYs0;

    iput-object p2, p0, LLl0;->j:Lbt0;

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

    iget-object v1, p0, LLl0;->i:LYs0;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "action"

    iget-object v2, p0, LLl0;->j:Lbt0;

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LTt0;

    const/4 v3, 0x0

    invoke-direct {v0, v2, v1, p1, v3}, LTt0;-><init>(Lbt0;LYs0;LPt0;LyF;)V

    const/4 p1, 0x1

    invoke-static {v0, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
