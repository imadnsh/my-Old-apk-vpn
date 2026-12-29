.class public final Lur0;
.super Lcom/facebook/react/bridge/GuardedAsyncTask;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lcom/facebook/react/bridge/Promise;

.field public final synthetic b:Lcom/facebook/react/modules/image/ImageLoaderModule;

.field public final synthetic c:Lcom/facebook/react/bridge/ReadableArray;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/Promise;Lcom/facebook/react/modules/image/ImageLoaderModule;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    iput-object p1, p0, Lur0;->a:Lcom/facebook/react/bridge/Promise;

    iput-object p2, p0, Lur0;->b:Lcom/facebook/react/modules/image/ImageLoaderModule;

    iput-object p3, p0, Lur0;->c:Lcom/facebook/react/bridge/ReadableArray;

    invoke-static {p4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {p0, p4}, Lcom/facebook/react/bridge/GuardedAsyncTask;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    return-void
.end method


# virtual methods
.method public final doInBackgroundGuarded([Ljava/lang/Object;)V
    .locals 10

    check-cast p1, [Ljava/lang/Void;

    const-string v0, "params"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "createMap(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v0, p1}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    iget-object v1, p0, Lur0;->b:Lcom/facebook/react/modules/image/ImageLoaderModule;

    invoke-static {v1}, Lcom/facebook/react/modules/image/ImageLoaderModule;->access$getImagePipeline(Lcom/facebook/react/modules/image/ImageLoaderModule;)Lxr0;

    move-result-object v1

    iget-object v2, p0, Lur0;->c:Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v3

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v5, v3, :cond_6

    invoke-interface {v2, v5}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_5

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_0

    goto :goto_4

    :cond_0
    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v7

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v7, :cond_1

    move v8, v4

    goto :goto_1

    :cond_1
    new-instance v8, Lm;

    const/16 v9, 0x1a

    invoke-direct {v8, v7, v9}, Lm;-><init>(Ljava/lang/Object;I)V

    iget-object v9, v1, Lxr0;->f:LdZ0;

    invoke-interface {v9, v8}, LdZ0;->b(Lm;)Z

    move-result v8

    :goto_1
    if-eqz v8, :cond_2

    const-string v7, "memory"

    invoke-virtual {v0, v6, v7}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_4

    :cond_2
    sget-object v8, LGr0;->a:LGr0;

    invoke-virtual {v1, v7, v8}, Lxr0;->b(Landroid/net/Uri;LGr0;)Z

    move-result v8

    if-nez v8, :cond_4

    sget-object v8, LGr0;->b:LGr0;

    invoke-virtual {v1, v7, v8}, Lxr0;->b(Landroid/net/Uri;LGr0;)Z

    move-result v8

    if-nez v8, :cond_4

    sget-object v8, LGr0;->c:LGr0;

    invoke-virtual {v1, v7, v8}, Lxr0;->b(Landroid/net/Uri;LGr0;)Z

    move-result v7

    if-eqz v7, :cond_3

    goto :goto_2

    :cond_3
    move v7, v4

    goto :goto_3

    :cond_4
    :goto_2
    const/4 v7, 0x1

    :goto_3
    if-eqz v7, :cond_5

    const-string v7, "disk"

    invoke-virtual {v0, v6, v7}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    :goto_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_6
    iget-object v0, p0, Lur0;->a:Lcom/facebook/react/bridge/Promise;

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method
