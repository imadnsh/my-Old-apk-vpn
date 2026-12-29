.class public final Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J<\u0010\u0010\u001a\u00020\u001124\u0008\u0002\u0010\u0012\u001a.\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0014\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u0014j\u0002`\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;",
        "",
        "()V",
        "ANDROID_LOCALE_ID",
        "",
        "ASSETS",
        "DATA",
        "DEFAULT_LOCALIZATION",
        "ID",
        "IS_HARD_PAYWALL",
        "LANG",
        "LOCALIZATIONS",
        "PAYWALL_BUILDER_CONFIG",
        "PAYWALL_BUILDER_ID",
        "TYPE",
        "URL",
        "createDefault",
        "Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;",
        "videoMapperFn",
        "Lkotlin/Function2;",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;-><init>()V

    return-void
.end method

.method public static synthetic createDefault$default(Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    :cond_0
    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;->createDefault(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final createDefault(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2;",
            ")",
            "Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;"
        }
    .end annotation

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/element/IfElementMappingKt;->setHasVideoSupport(Z)V

    new-instance v0, LGV0;

    invoke-direct {v0}, LGV0;-><init>()V

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$1;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$1;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "image"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$2;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$2;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "text"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$3;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$3;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "space"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$4;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$4;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "timer"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$5;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$5;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "toggle"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$6;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$6;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "text_field"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$7;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$7;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "text_editor"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$8;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$8;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "slider"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$9;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$9;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "horizontal_progress"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$10;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$10;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "vertical_progress"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$11;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$11;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "radial_progress"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$12;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$12;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "text_progress"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$13;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$13;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "wheel_picker"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$14;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$14;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "wheel_items_picker"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$15;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$15;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "wheel_range_picker"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$16;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$16;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "compact_datetime_picker"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$17;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$17;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "wheel_datetime_picker"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$18;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$18;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "graphical_datetime_picker"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$19;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$19;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object v1

    const-string v2, "screen_holder"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$20;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$20;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "box"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$21;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$21;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "button"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$22;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$22;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "legacy_button"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$23;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$23;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "column"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$24;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$24;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "legacy_column"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$25;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$25;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "v_stack"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$26;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$26;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "h_stack"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$27;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$27;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "z_stack"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$28;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$28;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "row"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$29;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$29;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "legacy_row"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$30;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$30;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "pager"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$31;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$31;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "section"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$32;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$32;

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object v1

    const-string v2, "if"

    invoke-virtual {v0, v2, v1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_1

    const-string v1, "video"

    invoke-static {p1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;->leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    invoke-virtual {v0}, LGV0;->b()LGV0;

    move-result-object p1

    new-instance v0, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;

    new-instance v1, Lcom/adapty/ui/internal/mapping/element/UIElementFactory;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/mapping/element/UIElementFactory;-><init>(Ljava/util/Map;)V

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;-><init>(Lcom/adapty/ui/internal/mapping/element/UIElementFactory;)V

    return-object v0
.end method
