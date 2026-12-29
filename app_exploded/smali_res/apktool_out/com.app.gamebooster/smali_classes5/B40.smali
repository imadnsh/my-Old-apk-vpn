.class public final LB40;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "LB40;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "expo-linking_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static d:Landroid/net/Uri;

.field public static final e:Ljava/util/LinkedHashSet;


# instance fields
.field public c:LH;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    sput-object v0, LB40;->e:Ljava/util/LinkedHashSet;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ln11;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lq11;
    .locals 10

    const-class v0, Ljava/lang/Object;

    const-string v1, "onURLReceived"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-class v3, LB40;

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

    iget-object v3, v2, LXw;->j:Ljava/util/ArrayList;

    const-string v4, "ExpoLinking"

    iput-object v4, v2, LXw;->k:Ljava/lang/String;

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, LXw;->b([Ljava/lang/String;)V

    const-string v1, "getLinkingURL"

    new-instance v4, Lr42;

    const/4 v5, 0x0

    new-array v5, v5, [Lje;

    sget-object v6, LvI1;->a:Ljava/util/LinkedHashMap;

    sget-object v7, LIF1;->a:LJF1;

    invoke-virtual {v7, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LuI1;

    if-nez v8, :cond_0

    new-instance v8, LuI1;

    invoke-virtual {v7, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-direct {v8, v9}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v7, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v6, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    new-instance v0, LMH;

    const/16 v6, 0xf

    invoke-direct {v0, v6}, LMH;-><init>(I)V

    invoke-direct {v4, v1, v5, v8, v0}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    iget-object v0, v2, LXw;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v0, v1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LA40;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LA40;-><init>(LB40;I)V

    new-instance v1, LC20;

    sget-object v4, LB20;->b:LB20;

    new-instance v5, LU81;

    const/16 v6, 0x15

    invoke-direct {v5, v6}, LU81;-><init>(I)V

    invoke-direct {v1, v4, v5, v0}, LC20;-><init>(LB20;LU81;Lte0;)V

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, LA40;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LA40;-><init>(LB40;I)V

    new-instance v1, LC20;

    sget-object v4, LB20;->c:LB20;

    new-instance v5, LU81;

    const/16 v6, 0x15

    invoke-direct {v5, v6}, LU81;-><init>(I)V

    invoke-direct {v1, v4, v5, v0}, LC20;-><init>(LB20;LU81;Lte0;)V

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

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
