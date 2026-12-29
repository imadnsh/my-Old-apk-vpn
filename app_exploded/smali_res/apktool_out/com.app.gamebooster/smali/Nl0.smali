.class public final LNl0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LYs0;


# direct methods
.method public constructor <init>(LYs0;)V
    .locals 0

    iput-object p1, p0, LNl0;->i:LYs0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LDm0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LPt0;

    const-string v0, "message"

    iget-object v1, p0, LNl0;->i:LYs0;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LVt0;

    const/4 v2, 0x0

    invoke-direct {v0, p1, v1, v2}, LVt0;-><init>(LPt0;LYs0;LyF;)V

    const/4 p1, 0x1

    invoke-static {v0, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
