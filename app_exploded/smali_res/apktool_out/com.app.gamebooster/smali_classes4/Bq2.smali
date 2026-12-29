.class public final LBq2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LNq2;


# direct methods
.method public constructor <init>(LNq2;LyF;)V
    .locals 0

    iput-object p1, p0, LBq2;->g:LNq2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LBq2;

    iget-object v1, p0, LBq2;->g:LNq2;

    invoke-direct {v0, v1, p2}, LBq2;-><init>(LNq2;LyF;)V

    iput-object p1, v0, LBq2;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LBq2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LBq2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LBq2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, LBq2;->f:Ljava/lang/Object;

    check-cast v0, LSG;

    sget-object v1, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LBq2;->g:LNq2;

    iget-object v1, p1, LNq2;->f:LIO;

    new-instance v2, Lzq2;

    const/4 v3, 0x0

    invoke-direct {v2, p1, v3}, Lzq2;-><init>(LNq2;LyF;)V

    const/4 v4, 0x2

    invoke-static {v0, v1, v3, v2, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance v2, LAq2;

    invoke-direct {v2, p1, v3}, LAq2;-><init>(LNq2;LyF;)V

    invoke-static {v0, v1, v3, v2, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
