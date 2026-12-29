.class public final synthetic Lcom/margelo/nitro/core/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/margelo/nitro/core/Promise$OnRejectedCallback;
.implements LPe0;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/margelo/nitro/core/b;->a:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lcom/margelo/nitro/core/Promise$OnRejectedCallback;

    if-eqz v0, :cond_0

    instance-of v0, p1, LPe0;

    if-eqz v0, :cond_0

    check-cast p1, LPe0;

    invoke-interface {p1}, LPe0;->getFunctionDelegate()LGe0;

    move-result-object p1

    iget-object v0, p0, Lcom/margelo/nitro/core/b;->a:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final getFunctionDelegate()LGe0;
    .locals 1

    iget-object v0, p0, Lcom/margelo/nitro/core/b;->a:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/margelo/nitro/core/b;->a:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final synthetic onRejected(Ljava/lang/Throwable;)V
    .locals 1

    iget-object v0, p0, Lcom/margelo/nitro/core/b;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
