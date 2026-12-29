.class public final LtG;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LYp1;

.field public final synthetic h:LB72;

.field public final synthetic i:Lq82;


# direct methods
.method public constructor <init>(LYp1;LB72;Lq82;LyF;)V
    .locals 0

    iput-object p1, p0, LtG;->g:LYp1;

    iput-object p2, p0, LtG;->h:LB72;

    iput-object p3, p0, LtG;->i:Lq82;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LtG;

    iget-object v1, p0, LtG;->h:LB72;

    iget-object v2, p0, LtG;->i:Lq82;

    iget-object v3, p0, LtG;->g:LYp1;

    invoke-direct {v0, v3, v1, v2, p2}, LtG;-><init>(LYp1;LB72;Lq82;LyF;)V

    iput-object p1, v0, LtG;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LtG;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LtG;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LtG;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LtG;->f:Ljava/lang/Object;

    check-cast p1, LSG;

    sget-object v0, LVG;->d:LVG;

    new-instance v1, LrG;

    iget-object v2, p0, LtG;->h:LB72;

    iget-object v3, p0, LtG;->g:LYp1;

    const/4 v4, 0x0

    invoke-direct {v1, v3, v2, v4}, LrG;-><init>(LYp1;LB72;LyF;)V

    const/4 v2, 0x1

    invoke-static {p1, v4, v0, v1, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance v1, LsG;

    iget-object v5, p0, LtG;->i:Lq82;

    invoke-direct {v1, v3, v5, v4}, LsG;-><init>(LYp1;Lq82;LyF;)V

    invoke-static {p1, v4, v0, v1, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
