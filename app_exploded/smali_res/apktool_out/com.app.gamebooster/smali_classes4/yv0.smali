.class public final Lyv0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LIv0;

.field public final synthetic g:LfG;


# direct methods
.method public constructor <init>(LIv0;LfG;LyF;)V
    .locals 0

    iput-object p1, p0, Lyv0;->f:LIv0;

    iput-object p2, p0, Lyv0;->g:LfG;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lyv0;

    iget-object v0, p0, Lyv0;->f:LIv0;

    iget-object v1, p0, Lyv0;->g:LfG;

    invoke-direct {p1, v0, v1, p2}, Lyv0;-><init>(LIv0;LfG;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lyv0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lyv0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lyv0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lyv0;->f:LIv0;

    iget-object v0, p1, LIv0;->d:Ltv0;

    iget-object v1, p1, LIv0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    iget-object v2, p0, Lyv0;->g:LfG;

    if-eqz v0, :cond_3

    const/4 v3, 0x1

    if-eq v0, v3, :cond_2

    const/4 v4, 0x2

    if-ne v0, v4, :cond_1

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iput-boolean v3, p1, LIv0;->g:Z

    iget-boolean v0, p1, LIv0;->h:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v3, p1, LIv0;->h:Z

    iget-object v0, p1, LIv0;->c:LuF;

    new-instance v1, LGv0;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, LGv0;-><init>(LIv0;LyF;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v0

    iput-object v0, p1, LIv0;->m:LzZ1;

    goto :goto_0

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iput-boolean v3, p1, LIv0;->g:Z

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, LfG;->invoke()Ljava/lang/Object;

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
