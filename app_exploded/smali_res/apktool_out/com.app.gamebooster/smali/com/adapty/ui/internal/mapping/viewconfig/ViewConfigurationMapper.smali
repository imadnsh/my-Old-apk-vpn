.class public final Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J2\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\"\u0010\u0008\u001a\u001e\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nj\u0002`\u000b0\tj\u0002`\u000cH\u0002J(\u0010\r\u001a\u00020\u000e2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nj\u0002`\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J(\u0010\r\u001a\u00020\u000e2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nj\u0002`\u000b2\u0006\u0010\u0012\u001a\u00020\u0013J2\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u00060\u00152\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nj\u0002`\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;",
        "",
        "uiElementFactory",
        "Lcom/adapty/ui/internal/mapping/element/UIElementFactory;",
        "(Lcom/adapty/ui/internal/mapping/element/UIElementFactory;)V",
        "findMediaUrls",
        "",
        "",
        "assets",
        "",
        "",
        "Lcom/adapty/ui/internal/mapping/viewconfig/JsonObject;",
        "Lcom/adapty/ui/internal/mapping/viewconfig/JsonArray;",
        "map",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "data",
        "flow",
        "Lcom/adapty/models/AdaptyFlow;",
        "mode",
        "Lcom/adapty/ui/internal/utils/FlowMode;",
        "mapToMediaUrls",
        "Lkotlin/Pair;",
        "Companion",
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


# static fields
.field public static final ANDROID_LOCALE_ID:Ljava/lang/String; = "android_locale_id"

.field public static final ASSETS:Ljava/lang/String; = "assets"

.field public static final Companion:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;

.field public static final DATA:Ljava/lang/String; = "data"

.field public static final DEFAULT_LOCALIZATION:Ljava/lang/String; = "default_localization"

.field public static final ID:Ljava/lang/String; = "id"

.field public static final IS_HARD_PAYWALL:Ljava/lang/String; = "is_hard_paywall"

.field public static final LANG:Ljava/lang/String; = "lang"

.field public static final LOCALIZATIONS:Ljava/lang/String; = "localizations"

.field public static final PAYWALL_BUILDER_CONFIG:Ljava/lang/String; = "paywall_builder_config"

.field public static final PAYWALL_BUILDER_ID:Ljava/lang/String; = "paywall_builder_id"

.field public static final TYPE:Ljava/lang/String; = "type"

.field public static final URL:Ljava/lang/String; = "url"


# instance fields
.field private final uiElementFactory:Lcom/adapty/ui/internal/mapping/element/UIElementFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;->Companion:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/ui/internal/mapping/element/UIElementFactory;)V
    .locals 1

    const-string v0, "uiElementFactory"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;->uiElementFactory:Lcom/adapty/ui/internal/mapping/element/UIElementFactory;

    return-void
.end method

.method private final findMediaUrls(Ljava/lang/Iterable;)Ljava/util/Set;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;)",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    const-string v2, "type"

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/String;

    const/4 v4, 0x0

    if-nez v3, :cond_1

    move-object v2, v4

    :cond_1
    check-cast v2, Ljava/lang/String;

    const-string v3, "image"

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    const-string v6, "url"

    if-eqz v5, :cond_3

    invoke-interface {v1, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_2

    goto :goto_1

    :cond_2
    move-object v4, v1

    :goto_1
    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_0

    invoke-interface {v0, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    const-string v5, "video"

    invoke-static {v2, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/util/Map;

    if-nez v2, :cond_4

    move-object v1, v4

    :cond_4
    check-cast v1, Ljava/util/Map;

    if-eqz v1, :cond_0

    invoke-interface {v1, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_5

    goto :goto_2

    :cond_5
    move-object v4, v1

    :goto_2
    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_0

    invoke-interface {v0, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_6
    return-object v0
.end method


# virtual methods
.method public final map(Ljava/util/Map;Lcom/adapty/models/AdaptyFlow;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/adapty/models/AdaptyFlow;",
            ")",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;"
        }
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flow"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/adapty/ui/internal/utils/FlowMode$Live;

    invoke-direct {v0, p2}, Lcom/adapty/ui/internal/utils/FlowMode$Live;-><init>(Lcom/adapty/models/AdaptyFlow;)V

    invoke-virtual {p0, p1, v0}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;->map(Ljava/util/Map;Lcom/adapty/ui/internal/utils/FlowMode;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object p1

    return-object p1
.end method

.method public final map(Ljava/util/Map;Lcom/adapty/ui/internal/utils/FlowMode;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/adapty/ui/internal/utils/FlowMode;",
            ")",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    const-string v2, "data"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "mode"

    move-object/from16 v6, p2

    invoke-static {v6, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/util/Map;

    if-nez v3, :cond_0

    const/4 v2, 0x0

    :cond_0
    check-cast v2, Ljava/util/Map;

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    move-object v0, v2

    .line 3
    :goto_0
    const-string v2, "paywall_builder_id"

    .line 4
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/String;

    if-nez v3, :cond_2

    const/4 v2, 0x0

    :cond_2
    move-object v5, v2

    check-cast v5, Ljava/lang/String;

    if-eqz v5, :cond_2c

    .line 5
    const-string v3, "paywall_builder_config"

    .line 6
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v7, v3, Ljava/util/Map;

    if-nez v7, :cond_3

    const/4 v3, 0x0

    :cond_3
    check-cast v3, Ljava/util/Map;

    if-eqz v3, :cond_2b

    .line 7
    const-string v7, "default_localization"

    invoke-interface {v3, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    instance-of v9, v8, Ljava/lang/String;

    if-nez v9, :cond_4

    const/4 v8, 0x0

    :cond_4
    check-cast v8, Ljava/lang/String;

    .line 8
    const-string v9, "lang"

    .line 9
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v9, v0, Ljava/lang/String;

    if-nez v9, :cond_5

    const/4 v0, 0x0

    :cond_5
    check-cast v0, Ljava/lang/String;

    filled-new-array {v8, v0}, [Ljava/lang/String;

    move-result-object v0

    .line 10
    new-instance v8, Ljava/util/LinkedHashSet;

    invoke-direct {v8}, Ljava/util/LinkedHashSet;-><init>()V

    const/4 v10, 0x0

    :goto_1
    const/4 v11, 0x2

    if-ge v10, v11, :cond_7

    .line 11
    aget-object v11, v0, v10

    if-eqz v11, :cond_6

    invoke-interface {v8, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_6
    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    .line 12
    :cond_7
    new-instance v10, Ljava/util/LinkedHashMap;

    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    .line 13
    invoke-static {v3, v8}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationAssetMappingKt;->mapAssets(Ljava/util/Map;Ljava/util/Set;)Ljava/util/Map;

    move-result-object v11

    .line 14
    invoke-static {v3}, Lcom/adapty/ui/internal/mapping/viewconfig/ConfigNormalizerKt;->normalizeViewConfig(Ljava/util/Map;)Lcom/adapty/ui/internal/mapping/viewconfig/NormalizedConfig;

    move-result-object v12

    .line 15
    const-string v0, "localizations"

    .line 16
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v13, v0, Ljava/lang/Iterable;

    if-nez v13, :cond_8

    const/4 v0, 0x0

    :cond_8
    check-cast v0, Ljava/lang/Iterable;

    .line 17
    invoke-static {v8}, Ltz;->a1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    .line 18
    invoke-interface {v3, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    instance-of v14, v7, Ljava/lang/String;

    if-nez v14, :cond_9

    const/4 v7, 0x0

    :cond_9
    check-cast v7, Ljava/lang/String;

    .line 19
    const-string v14, "id"

    if-eqz v0, :cond_d

    .line 20
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :cond_a
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_c

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v9, v16

    check-cast v9, Ljava/util/Map;

    .line 21
    invoke-interface {v9, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    const/16 v17, 0x1

    instance-of v2, v9, Ljava/lang/String;

    if-nez v2, :cond_b

    const/4 v9, 0x0

    :cond_b
    check-cast v9, Ljava/lang/String;

    .line 22
    invoke-static {v9, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a

    goto :goto_2

    :cond_c
    const/16 v17, 0x1

    const/16 v16, 0x0

    .line 23
    :goto_2
    check-cast v16, Ljava/util/Map;

    move-object/from16 v2, v16

    goto :goto_3

    :cond_d
    const/16 v17, 0x1

    const/4 v2, 0x0

    :goto_3
    if-eqz v0, :cond_11

    .line 24
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_10

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v15, v9

    check-cast v15, Ljava/util/Map;

    .line 25
    invoke-interface {v15, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    instance-of v4, v15, Ljava/lang/String;

    if-nez v4, :cond_f

    const/4 v15, 0x0

    :cond_f
    check-cast v15, Ljava/lang/String;

    .line 26
    invoke-static {v15, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_e

    goto :goto_4

    :cond_10
    const/4 v9, 0x0

    .line 27
    :goto_4
    check-cast v9, Ljava/util/Map;

    goto :goto_5

    :cond_11
    const/4 v9, 0x0

    .line 28
    :goto_5
    const-string v0, "android_locale_id"

    if-eqz v2, :cond_13

    .line 29
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v7, v4, Ljava/lang/String;

    if-nez v7, :cond_12

    const/4 v4, 0x0

    :cond_12
    check-cast v4, Ljava/lang/String;

    if-nez v4, :cond_16

    :cond_13
    if-eqz v9, :cond_15

    .line 30
    invoke-interface {v9, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v4, v0, Ljava/lang/String;

    if-nez v4, :cond_14

    const/4 v0, 0x0

    :cond_14
    move-object v4, v0

    check-cast v4, Ljava/lang/String;

    goto :goto_6

    :cond_15
    const/4 v4, 0x0

    :cond_16
    :goto_6
    if-eqz v4, :cond_1a

    .line 31
    :try_start_0
    invoke-static {v4}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_7

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    .line 32
    :goto_7
    instance-of v4, v0, LiI1;

    if-eqz v4, :cond_17

    const/4 v0, 0x0

    .line 33
    :cond_17
    check-cast v0, Ljava/util/Locale;

    if-eqz v0, :cond_1a

    .line 34
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_18

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_19

    :cond_18
    const/4 v0, 0x0

    :cond_19
    if-eqz v0, :cond_1a

    goto :goto_8

    .line 35
    :cond_1a
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    .line 36
    :goto_8
    const-string v4, "behavior"

    .line 37
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v7, v4, Ljava/util/Map;

    if-nez v7, :cond_1b

    const/4 v4, 0x0

    :cond_1b
    check-cast v4, Ljava/util/Map;

    if-eqz v4, :cond_1d

    .line 38
    const-string v7, "show_purchase_loader"

    .line 39
    invoke-interface {v4, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    instance-of v15, v7, Ljava/lang/Boolean;

    if-nez v15, :cond_1c

    const/4 v7, 0x0

    :cond_1c
    check-cast v7, Ljava/lang/Boolean;

    if-eqz v7, :cond_1d

    .line 40
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    goto :goto_9

    :cond_1d
    move/from16 v7, v17

    :goto_9
    if-eqz v4, :cond_1f

    .line 41
    const-string v15, "show_restore_loader"

    .line 42
    invoke-interface {v4, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v15, v4, Ljava/lang/Boolean;

    if-nez v15, :cond_1e

    const/4 v4, 0x0

    :cond_1e
    check-cast v4, Ljava/lang/Boolean;

    if-eqz v4, :cond_1f

    .line 43
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    goto :goto_a

    :cond_1f
    move/from16 v4, v17

    .line 44
    :goto_a
    const-string v15, "format"

    .line 45
    invoke-interface {v3, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    move-object/from16 v18, v2

    instance-of v2, v15, Ljava/lang/String;

    if-nez v2, :cond_20

    const/4 v15, 0x0

    :cond_20
    check-cast v15, Ljava/lang/String;

    .line 46
    const-string v2, "5.0.0"

    if-nez v15, :cond_21

    move-object v15, v2

    .line 47
    :cond_21
    invoke-static {v15, v2}, Lcom/adapty/ui/internal/utils/ConstsKt;->isSameOrNewerVersionThan(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    xor-int/lit8 v2, v2, 0x1

    move/from16 v17, v4

    .line 48
    new-instance v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    .line 49
    const-string v15, "is_hard_paywall"

    .line 50
    invoke-interface {v3, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    move/from16 v19, v2

    instance-of v2, v15, Ljava/lang/Boolean;

    if-nez v2, :cond_22

    const/4 v15, 0x0

    :cond_22
    check-cast v15, Ljava/lang/Boolean;

    if-eqz v15, :cond_23

    .line 51
    invoke-virtual {v15}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    goto :goto_b

    :cond_23
    const/4 v2, 0x0

    :goto_b
    if-nez v18, :cond_24

    move-object v15, v9

    goto :goto_c

    :cond_24
    move-object/from16 v15, v18

    :goto_c
    move/from16 v20, v2

    if-eqz v15, :cond_26

    .line 52
    const-string v2, "is_right_to_left"

    .line 53
    invoke-interface {v15, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v15, v2, Ljava/lang/Boolean;

    if-nez v15, :cond_25

    const/4 v2, 0x0

    :cond_25
    check-cast v2, Ljava/lang/Boolean;

    if-eqz v2, :cond_26

    .line 54
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    goto :goto_d

    :cond_26
    const/4 v2, 0x0

    .line 55
    :goto_d
    const-string v15, "converterLocale"

    invoke-static {v0, v15}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez v18, :cond_27

    goto :goto_e

    :cond_27
    move-object/from16 v9, v18

    :goto_e
    if-eqz v9, :cond_2a

    .line 56
    invoke-interface {v9, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    instance-of v14, v9, Ljava/lang/String;

    if-nez v14, :cond_28

    const/16 v16, 0x0

    goto :goto_f

    :cond_28
    move-object/from16 v16, v9

    :goto_f
    check-cast v16, Ljava/lang/String;

    if-nez v16, :cond_29

    goto :goto_10

    :cond_29
    move-object/from16 v13, v16

    .line 57
    :cond_2a
    :goto_10
    invoke-static {v3, v8}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationTextMappingKt;->mapTexts(Ljava/util/Map;Ljava/util/Set;)Ljava/util/Map;

    move-result-object v3

    .line 58
    invoke-virtual {v12}, Lcom/adapty/ui/internal/mapping/viewconfig/NormalizedConfig;->getScreensConfig()Ljava/util/Map;

    move-result-object v8

    iget-object v9, v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;->uiElementFactory:Lcom/adapty/ui/internal/mapping/element/UIElementFactory;

    invoke-virtual {v12}, Lcom/adapty/ui/internal/mapping/viewconfig/NormalizedConfig;->getTemplates()Ljava/util/Map;

    move-result-object v14

    invoke-static {v8, v11, v10, v9, v14}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationScreenMappingKt;->mapScreens(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Lcom/adapty/ui/internal/mapping/element/UIElementFactory;Ljava/util/Map;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    move-result-object v8

    .line 59
    invoke-virtual {v12}, Lcom/adapty/ui/internal/mapping/viewconfig/NormalizedConfig;->getNavigatorsConfig()Ljava/util/Map;

    move-result-object v9

    iget-object v14, v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;->uiElementFactory:Lcom/adapty/ui/internal/mapping/element/UIElementFactory;

    invoke-virtual {v12}, Lcom/adapty/ui/internal/mapping/viewconfig/NormalizedConfig;->getTemplates()Ljava/util/Map;

    move-result-object v15

    invoke-static {v9, v11, v10, v14, v15}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationScreenMappingKt;->mapNavigators(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Lcom/adapty/ui/internal/mapping/element/UIElementFactory;Ljava/util/Map;)Ljava/util/Map;

    move-result-object v14

    .line 60
    invoke-virtual {v12}, Lcom/adapty/ui/internal/mapping/viewconfig/NormalizedConfig;->getInitialScript()Ljava/lang/String;

    move-result-object v15

    move-object v9, v0

    move-object v12, v3

    move/from16 v16, v7

    move-object v10, v13

    move/from16 v18, v19

    move/from16 v7, v20

    move-object v13, v8

    move v8, v2

    .line 61
    invoke-direct/range {v4 .. v18}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/utils/FlowMode;ZZLjava/util/Locale;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Ljava/util/Map;Ljava/lang/String;ZZZ)V

    return-object v4

    :cond_2b
    const/16 v17, 0x1

    .line 62
    const-string v0, "config in ViewConfiguration should not be null"

    .line 63
    sget-object v2, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    move/from16 v3, v17

    const/4 v4, 0x0

    .line 64
    invoke-static {v4, v0, v2, v3, v4}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0

    :cond_2c
    const/4 v3, 0x1

    const/4 v4, 0x0

    .line 65
    const-string v0, "id in ViewConfiguration should not be null"

    .line 66
    sget-object v2, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    .line 67
    invoke-static {v4, v0, v2, v3, v4}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0
.end method

.method public final mapToMediaUrls(Ljava/util/Map;)Lkotlin/Pair;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "paywall_builder_id"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move-object v0, v2

    :cond_0
    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_9

    const-string v1, "paywall_builder_config"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v1, p1, Ljava/util/Map;

    if-nez v1, :cond_1

    move-object p1, v2

    :cond_1
    check-cast p1, Ljava/util/Map;

    if-nez p1, :cond_2

    new-instance p1, Lkotlin/Pair;

    sget-object v1, Ly00;->a:Ly00;

    invoke-direct {p1, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :cond_2
    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    const-string v3, "assets"

    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/Iterable;

    if-nez v5, :cond_3

    move-object v4, v2

    :cond_3
    check-cast v4, Ljava/lang/Iterable;

    if-eqz v4, :cond_4

    invoke-direct {p0, v4}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;->findMediaUrls(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4, v1}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    :cond_4
    const-string v4, "localizations"

    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v4, p1, Ljava/lang/Iterable;

    if-nez v4, :cond_5

    move-object p1, v2

    :cond_5
    check-cast p1, Ljava/lang/Iterable;

    if-eqz p1, :cond_8

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_6
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map;

    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/Iterable;

    if-nez v5, :cond_7

    move-object v4, v2

    :cond_7
    check-cast v4, Ljava/lang/Iterable;

    if-eqz v4, :cond_6

    invoke-direct {p0, v4}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;->findMediaUrls(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4, v1}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_8
    new-instance p1, Lkotlin/Pair;

    invoke-direct {p1, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :cond_9
    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v0, 0x1

    const-string v1, "id in ViewConfiguration should not be null"

    invoke-static {v2, v1, p1, v0, v2}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p1

    throw p1
.end method
