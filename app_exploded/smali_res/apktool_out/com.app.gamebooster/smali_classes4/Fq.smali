.class public final LFq;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LGq;

.field public final synthetic h:Lk91;

.field public final synthetic i:Lf3;

.field public final synthetic j:Lrl;


# direct methods
.method public constructor <init>(LGq;Lk91;Lf3;Lrl;LyF;)V
    .locals 0

    iput-object p1, p0, LFq;->g:LGq;

    iput-object p2, p0, LFq;->h:Lk91;

    iput-object p3, p0, LFq;->i:Lf3;

    iput-object p4, p0, LFq;->j:Lrl;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LFq;

    iget-object v3, p0, LFq;->i:Lf3;

    iget-object v4, p0, LFq;->j:Lrl;

    iget-object v1, p0, LFq;->g:LGq;

    iget-object v2, p0, LFq;->h:Lk91;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LFq;-><init>(LGq;Lk91;Lf3;Lrl;LyF;)V

    iput-object p1, v0, LFq;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LFq;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LFq;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LFq;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LFq;->f:Ljava/lang/Object;

    check-cast p1, LSG;

    new-instance v0, LDq;

    iget-object v1, p0, LFq;->h:Lk91;

    iget-object v2, p0, LFq;->i:Lf3;

    iget-object v3, p0, LFq;->g:LGq;

    const/4 v4, 0x0

    invoke-direct {v0, v3, v1, v2, v4}, LDq;-><init>(LGq;Lk91;Lf3;LyF;)V

    const/4 v1, 0x3

    invoke-static {p1, v4, v4, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance v0, LEq;

    iget-object v2, p0, LFq;->j:Lrl;

    invoke-direct {v0, v3, v2, v4}, LEq;-><init>(LGq;Lrl;LyF;)V

    invoke-static {p1, v4, v4, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    return-object p1
.end method
