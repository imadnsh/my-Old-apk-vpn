.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $closingEntries$delegate:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $navEntries$delegate:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $navigatorConfigs:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ld02;Ljava/util/Map;Ld02;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
            ">;",
            "Ld02;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1;->$navEntries$delegate:Ld02;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1;->$navigatorConfigs:Ljava/util/Map;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1;->$closingEntries$delegate:Ld02;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/VisibleNavigator;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1;->$navEntries$delegate:Ld02;

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->access$invoke$lambda$2(Ld02;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1;->$navigatorConfigs:Ljava/util/Map;

    .line 3
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 4
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 5
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Ljava/lang/String;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v9, v3

    check-cast v9, Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 6
    invoke-interface {v1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object v8, v3

    check-cast v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    if-eqz v8, :cond_1

    .line 7
    new-instance v6, Lcom/adapty/ui/internal/ui/VisibleNavigator;

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-direct/range {v6 .. v11}, Lcom/adapty/ui/internal/ui/VisibleNavigator;-><init>(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/internal/ui/NavigationEntry;ZLjava/lang/String;)V

    move-object v4, v6

    :cond_1
    if-eqz v4, :cond_0

    .line 8
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 9
    :cond_2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1;->$closingEntries$delegate:Ld02;

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->access$invoke$lambda$4(Ld02;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1;->$navigatorConfigs:Ljava/util/Map;

    .line 10
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 11
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    .line 12
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    move-object v8, v6

    check-cast v8, Ljava/lang/String;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/ui/internal/store/ClosingNavigator;

    .line 13
    invoke-interface {v1, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object v9, v6

    check-cast v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    if-eqz v9, :cond_4

    .line 14
    new-instance v7, Lcom/adapty/ui/internal/ui/VisibleNavigator;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/store/ClosingNavigator;->getEntry()Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v10

    const/4 v11, 0x1

    invoke-virtual {v5}, Lcom/adapty/ui/internal/store/ClosingNavigator;->getAppearanceKey()Ljava/lang/String;

    move-result-object v12

    invoke-direct/range {v7 .. v12}, Lcom/adapty/ui/internal/ui/VisibleNavigator;-><init>(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/internal/ui/NavigationEntry;ZLjava/lang/String;)V

    goto :goto_2

    :cond_4
    move-object v7, v4

    :goto_2
    if-eqz v7, :cond_3

    .line 15
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 16
    :cond_5
    invoke-static {v3, v2}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v0

    .line 17
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 18
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 19
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 20
    move-object v4, v3

    check-cast v4, Lcom/adapty/ui/internal/ui/VisibleNavigator;

    .line 21
    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/VisibleNavigator;->getNavId()Ljava/lang/String;

    move-result-object v4

    .line 22
    invoke-virtual {v1, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    .line 23
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 24
    :cond_7
    new-instance v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1$invoke$$inlined$sortedBy$1;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1$invoke$$inlined$sortedBy$1;-><init>()V

    invoke-static {v0, v2}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
