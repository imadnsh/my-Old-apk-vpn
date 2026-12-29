.class public final LPD0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:LQD0;

.field public final synthetic g:Ljava/lang/String;


# direct methods
.method public constructor <init>(LQD0;Ljava/lang/String;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQD0;",
            "Ljava/lang/String;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LPD0;->f:LQD0;

    iput-object p2, p0, LPD0;->g:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LPD0;

    iget-object v1, p0, LPD0;->f:LQD0;

    iget-object v2, p0, LPD0;->g:Ljava/lang/String;

    invoke-direct {v0, v1, v2, p1}, LPD0;-><init>(LQD0;Ljava/lang/String;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LPD0;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LPD0;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LPD0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LPD0;->f:LQD0;

    iget-object v0, p1, LQD0;->e:LF20;

    new-instance v1, LOD0;

    iget-object v2, p0, LPD0;->g:Ljava/lang/String;

    invoke-direct {v1, p1, v2}, LOD0;-><init>(LQD0;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
