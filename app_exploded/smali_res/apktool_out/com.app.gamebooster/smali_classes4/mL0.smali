.class public final LmL0;
.super Luh0;
.source "SourceFile"


# instance fields
.field public final synthetic f:Ldx;

.field public final synthetic g:Ljava/util/Set;

.field public final synthetic h:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Ldx;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LmL0;->f:Ldx;

    iput-object p2, p0, LmL0;->g:Ljava/util/Set;

    iput-object p3, p0, LmL0;->h:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final bridge synthetic O()Ljava/lang/Object;
    .locals 1

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final i(Ljava/lang/Object;)Z
    .locals 1

    check-cast p1, Ldx;

    const-string v0, "current"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LmL0;->f:Ldx;

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Ldx;->a0()LaZ0;

    move-result-object p1

    const-string v0, "getStaticScope(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LoL0;

    if-eqz v0, :cond_1

    iget-object v0, p0, LmL0;->h:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    iget-object v0, p0, LmL0;->g:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method
