.class public final LGK0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LHK0;

.field public final synthetic g:I


# direct methods
.method public constructor <init>(LHK0;ILyF;)V
    .locals 0

    iput-object p1, p0, LGK0;->f:LHK0;

    iput p2, p0, LGK0;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LGK0;

    iget-object v0, p0, LGK0;->f:LHK0;

    iget v1, p0, LGK0;->g:I

    invoke-direct {p1, v0, v1, p2}, LGK0;-><init>(LHK0;ILyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LFN1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LGK0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LGK0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LGK0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LGK0;->f:LHK0;

    iget-object v0, p1, LHK0;->d:LzK0;

    iget-object v1, v0, LzK0;->b:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    iget v2, p0, LGK0;->g:I

    const/4 v3, 0x0

    if-ne v1, v2, :cond_0

    iget-object v1, v0, LzK0;->c:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    iget-object v1, p1, LHK0;->m:LBL0;

    invoke-virtual {v1}, LBL0;->f()V

    iput-object v3, v1, LBL0;->b:Ljava/lang/Object;

    iget-object v1, p1, LHK0;->a:LQO;

    :cond_1
    const/4 v1, 0x0

    invoke-virtual {v0, v2, v1}, LzK0;->a(II)V

    iput-object v3, v0, LzK0;->e:Ljava/lang/Object;

    iget-object p1, p1, LHK0;->j:Landroidx/compose/ui/node/LayoutNode;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->l()V

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
