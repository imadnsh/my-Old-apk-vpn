.class public final Li61;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Li61;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "expo-modules-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ln11;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lq11;
    .locals 14

    const-class v0, Lcom/facebook/react/bridge/ReadableArray;

    const-class v1, Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-class v3, Li61;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ".ModuleDefinition"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "[ExpoModulesCore] "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    new-instance v2, LXw;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, LXw;-><init>(Ln11;Z)V

    const-string v4, "NativeModulesProxy"

    iput-object v4, v2, LXw;->k:Ljava/lang/String;

    new-instance v4, Li2;

    const/16 v5, 0x1b

    invoke-direct {v4, p0, v5}, Li2;-><init>(Ljava/lang/Object;I)V

    iput-object v4, v2, LXw;->b:Lte0;

    const-string v4, "callMethod"

    new-instance v5, LIi;

    sget-object v6, Lme;->a:LGV0;

    new-instance v6, Lkotlin/Pair;

    sget-object v7, LIF1;->a:LJF1;

    invoke-virtual {v7, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v6, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v8, Lme;->a:LGV0;

    invoke-virtual {v8, v6}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lje;

    const/4 v10, 0x0

    if-nez v6, :cond_0

    sget-object v6, Lh61;->b:Lh61;

    new-instance v11, Lje;

    new-instance v12, LqL0;

    invoke-virtual {v7, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-direct {v12, v13, v3, v6}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v11, v12, v10}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v6, v11

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    new-instance v11, Lkotlin/Pair;

    invoke-virtual {v7, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-direct {v11, v12, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v8, v11}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lje;

    if-nez v11, :cond_1

    sget-object v11, Lh61;->c:Lh61;

    new-instance v12, Lje;

    new-instance v13, LqL0;

    invoke-virtual {v7, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-direct {v13, v1, v3, v11}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v12, v13, v10}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v11, v12

    :cond_1
    new-instance v1, Lkotlin/Pair;

    invoke-virtual {v7, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-direct {v1, v12, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v8, v1}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lje;

    if-nez v1, :cond_2

    sget-object v1, Lh61;->d:Lh61;

    new-instance v8, Lje;

    new-instance v9, LqL0;

    invoke-virtual {v7, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-direct {v9, v0, v3, v1}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v8, v9, v10}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v1, v8

    :cond_2
    filled-new-array {v6, v11, v1}, [Lje;

    move-result-object v0

    new-instance v1, Lgh;

    const/4 v3, 0x6

    invoke-direct {v1, p0, v3}, Lgh;-><init>(Ln11;I)V

    invoke-direct {v5, v4, v0, v1}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    iget-object v0, v2, LXw;->f:Ljava/util/LinkedHashMap;

    invoke-interface {v0, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v2}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method
