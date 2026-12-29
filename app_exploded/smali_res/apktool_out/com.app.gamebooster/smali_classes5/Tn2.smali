.class public final LTn2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lca;

.field public final c:Ljava/lang/Class;

.field public final d:Ljava/util/Map;

.field public final e:Ljava/util/List;

.field public final f:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lca;Ljava/lang/Class;Ljava/util/LinkedHashMap;Ljava/util/List;)V
    .locals 1

    const-string v0, "props"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTn2;->a:Ljava/lang/String;

    iput-object p2, p0, LTn2;->b:Lca;

    iput-object p3, p0, LTn2;->c:Ljava/lang/Class;

    iput-object p4, p0, LTn2;->d:Ljava/util/Map;

    iput-object p5, p0, LTn2;->e:Ljava/util/List;

    invoke-virtual {p4}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LTn2;->f:Ljava/util/List;

    return-void
.end method

.method public static a(Landroid/view/View;Lexpo/modules/kotlin/exception/CodedException;)V
    .locals 3

    const-string v0, "view"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p0

    instance-of v0, p0, Lcom/facebook/react/bridge/ReactContext;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p0, Lcom/facebook/react/bridge/ReactContext;

    goto :goto_0

    :cond_0
    move-object p0, v1

    :goto_0
    if-nez p0, :cond_1

    goto :goto_5

    :cond_1
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContext;->isBridgeless()Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContext;->getCatalystInstance()Lcom/facebook/react/bridge/CatalystInstance;

    move-result-object p0

    if-eqz p0, :cond_2

    const-string v0, "NativeUnimoduleProxy"

    invoke-interface {p0, v0}, Lcom/facebook/react/bridge/CatalystInstance;->getNativeModule(Ljava/lang/String;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object p0

    goto :goto_1

    :cond_2
    move-object p0, v1

    :goto_1
    instance-of v0, p0, Lexpo/modules/adapters/react/NativeModulesProxy;

    if-eqz v0, :cond_7

    move-object v1, p0

    check-cast v1, Lexpo/modules/adapters/react/NativeModulesProxy;

    goto :goto_4

    :cond_3
    check-cast p0, LS92;

    iget-object p0, p0, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContext;->getNativeModules()Ljava/util/Collection;

    move-result-object p0

    if-eqz p0, :cond_6

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/facebook/react/bridge/NativeModule;

    instance-of v2, v2, Lexpo/modules/adapters/react/NativeModulesProxy;

    if-eqz v2, :cond_4

    goto :goto_2

    :cond_5
    move-object v0, v1

    :goto_2
    check-cast v0, Lcom/facebook/react/bridge/NativeModule;

    goto :goto_3

    :cond_6
    move-object v0, v1

    :goto_3
    instance-of p0, v0, Lexpo/modules/adapters/react/NativeModulesProxy;

    if-eqz p0, :cond_7

    move-object v1, v0

    check-cast v1, Lexpo/modules/adapters/react/NativeModulesProxy;

    :cond_7
    :goto_4
    if-nez v1, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {v1}, Lexpo/modules/adapters/react/NativeModulesProxy;->getKotlinInteropModuleRegistry()LkI0;

    move-result-object p0

    iget-object p0, p0, LkI0;->a:Lhg;

    iget-object p0, p0, Lhg;->j:Lv42;

    invoke-virtual {p0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LIz0;

    if-eqz p0, :cond_9

    invoke-virtual {p0, p1}, LIz0;->d(Lexpo/modules/kotlin/exception/CodedException;)V

    :cond_9
    :goto_5
    return-void
.end method
