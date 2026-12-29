.class public final LLT0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LYp1;

.field public final synthetic h:LB72;


# direct methods
.method public constructor <init>(LYp1;LB72;LyF;)V
    .locals 0

    iput-object p1, p0, LLT0;->g:LYp1;

    iput-object p2, p0, LLT0;->h:LB72;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LLT0;

    iget-object v1, p0, LLT0;->g:LYp1;

    iget-object v2, p0, LLT0;->h:LB72;

    invoke-direct {v0, v1, v2, p2}, LLT0;-><init>(LYp1;LB72;LyF;)V

    iput-object p1, v0, LLT0;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LLT0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LLT0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LLT0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LLT0;->f:Ljava/lang/Object;

    check-cast p1, LSG;

    sget-object v0, LVG;->d:LVG;

    new-instance v1, LJT0;

    iget-object v2, p0, LLT0;->g:LYp1;

    iget-object v3, p0, LLT0;->h:LB72;

    const/4 v4, 0x0

    invoke-direct {v1, v2, v3, v4}, LJT0;-><init>(LYp1;LB72;LyF;)V

    const/4 v5, 0x1

    invoke-static {p1, v4, v0, v1, v5}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance v1, LKT0;

    invoke-direct {v1, v2, v3, v4}, LKT0;-><init>(LYp1;LB72;LyF;)V

    invoke-static {p1, v4, v0, v1, v5}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    return-object p1
.end method
