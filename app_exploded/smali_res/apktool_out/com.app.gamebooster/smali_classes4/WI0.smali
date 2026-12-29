.class public final LWI0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LXI0;


# direct methods
.method public constructor <init>(LXI0;LyF;)V
    .locals 0

    iput-object p1, p0, LWI0;->g:LXI0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LWI0;

    iget-object v1, p0, LWI0;->g:LXI0;

    invoke-direct {v0, v1, p2}, LWI0;-><init>(LXI0;LyF;)V

    iput-object p1, v0, LWI0;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LNJ0;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LWI0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LWI0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LWI0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LWI0;->f:Ljava/lang/Object;

    check-cast p1, LNJ0;

    const/4 v0, 0x5

    invoke-virtual {p1, v0}, LNJ0;->b(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGf0;

    iget-object v1, v0, LGf0;->a:Landroidx/glance/appwidget/protobuf/e;

    invoke-virtual {v1, p1}, Landroidx/glance/appwidget/protobuf/e;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LGf0;->c()V

    iget-object v1, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    invoke-static {v1, p1}, LGf0;->d(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_0
    check-cast v0, LMJ0;

    iget-object p1, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast p1, LNJ0;

    invoke-virtual {p1}, LNJ0;->p()I

    move-result p1

    invoke-virtual {v0}, LGf0;->c()V

    iget-object v1, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v1, LNJ0;

    invoke-static {v1, p1}, LNJ0;->m(LNJ0;I)V

    invoke-virtual {v0}, LGf0;->c()V

    iget-object p1, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast p1, LNJ0;

    invoke-static {p1}, LNJ0;->l(LNJ0;)V

    iget-object p1, p0, LWI0;->g:LXI0;

    iget-object v1, p1, LXI0;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LRJ0;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    iget-object v4, p1, LXI0;->e:Ljava/util/LinkedHashSet;

    new-instance v5, Ljava/lang/Integer;

    invoke-direct {v5, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-interface {v4, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-static {}, LPJ0;->o()LOJ0;

    move-result-object v4

    invoke-virtual {v4}, LGf0;->c()V

    iget-object v5, v4, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v5, LPJ0;

    invoke-static {v5, v3}, LPJ0;->k(LPJ0;LRJ0;)V

    invoke-virtual {v4}, LGf0;->c()V

    iget-object v3, v4, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v3, LPJ0;

    invoke-static {v3, v2}, LPJ0;->l(LPJ0;I)V

    invoke-virtual {v0}, LGf0;->c()V

    iget-object v2, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v2, LNJ0;

    invoke-virtual {v4}, LGf0;->a()Landroidx/glance/appwidget/protobuf/e;

    move-result-object v3

    check-cast v3, LPJ0;

    invoke-static {v2, v3}, LNJ0;->k(LNJ0;LPJ0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, LGf0;->a()Landroidx/glance/appwidget/protobuf/e;

    move-result-object p1

    return-object p1
.end method
