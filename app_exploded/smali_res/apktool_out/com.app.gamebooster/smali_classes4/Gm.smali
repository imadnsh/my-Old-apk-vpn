.class public final LGm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements LwE0;


# instance fields
.field public a:Ljava/util/Map$Entry;

.field public final synthetic b:Ljava/util/Iterator;

.field public final synthetic c:LHm;

.field public final synthetic d:Lcom/facebook/react/bridge/ReactApplicationContext;


# direct methods
.method public constructor <init>(Ljava/util/Iterator;LHm;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGm;->b:Ljava/util/Iterator;

    iput-object p2, p0, LGm;->c:LHm;

    iput-object p3, p0, LGm;->d:Lcom/facebook/react/bridge/ReactApplicationContext;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    :goto_0
    iget-object v0, p0, LGm;->b:Ljava/util/Iterator;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/module/model/ReactModuleInfo;

    sget-object v2, LZI;->f:LIA1;

    check-cast v2, LJA1;

    invoke-virtual {v2}, LJA1;->useTurboModules()Z

    move-result v2

    if-eqz v2, :cond_0

    iget-boolean v1, v1, Lcom/facebook/react/module/model/ReactModuleInfo;->f:Z

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iput-object v0, p0, LGm;->a:Ljava/util/Map$Entry;

    return-void

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, LGm;->a:Ljava/util/Map$Entry;

    return-void
.end method

.method public final hasNext()Z
    .locals 1

    iget-object v0, p0, LGm;->a:Ljava/util/Map$Entry;

    if-nez v0, :cond_0

    invoke-virtual {p0}, LGm;->a()V

    :cond_0
    iget-object v0, p0, LGm;->a:Ljava/util/Map$Entry;

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, LGm;->a:Ljava/util/Map$Entry;

    if-nez v0, :cond_0

    invoke-virtual {p0}, LGm;->a()V

    :cond_0
    iget-object v0, p0, LGm;->a:Ljava/util/Map$Entry;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LGm;->a()V

    new-instance v1, Lcom/facebook/react/bridge/ModuleHolder;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/module/model/ReactModuleInfo;

    new-instance v3, LHS;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    const-string v4, "name"

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, p0, LGm;->c:LHm;

    iput-object v4, v3, LHS;->c:Ljava/lang/Object;

    iput-object v0, v3, LHS;->a:Ljava/lang/Object;

    iget-object v0, p0, LGm;->d:Lcom/facebook/react/bridge/ReactApplicationContext;

    iput-object v0, v3, LHS;->b:Ljava/lang/Object;

    invoke-direct {v1, v2, v3}, Lcom/facebook/react/bridge/ModuleHolder;-><init>(Lcom/facebook/react/module/model/ReactModuleInfo;Ljavax/inject/Provider;)V

    return-object v1

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v1, "ModuleHolder not found"

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final remove()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
