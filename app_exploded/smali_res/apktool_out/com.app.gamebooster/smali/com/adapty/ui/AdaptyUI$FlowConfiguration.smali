.class public final Lcom/adapty/ui/AdaptyUI$FlowConfiguration;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyUI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "FlowConfiguration"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;,
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;,
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;,
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;,
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;,
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u00002\u00020\u0001:\u0006<=>?@AB\u00a3\u0001\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u000c\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000c\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u000c\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010!\u001a\u0004\u0008\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010$\u001a\u0004\u0008\u0007\u0010%R\u001a\u0010\u0008\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010$\u001a\u0004\u0008&\u0010%R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\'\u001a\u0004\u0008(\u0010)R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u001e\u001a\u0004\u0008*\u0010 R&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u000c8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010+\u001a\u0004\u0008,\u0010-R&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000c8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010+\u001a\u0004\u0008.\u0010-R\u001a\u0010\u0012\u001a\u00020\u00118\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010/\u001a\u0004\u00080\u00101R&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u000c8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010+\u001a\u0004\u00082\u0010-R\u001a\u0010\u0015\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u001e\u001a\u0004\u00083\u0010 R\u001a\u0010\u0016\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010$\u001a\u0004\u00084\u0010%R\u001a\u0010\u0017\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010$\u001a\u0004\u00085\u0010%R\u001a\u0010\u0018\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010$\u001a\u0004\u00086\u0010%R\u001a\u00108\u001a\u0002078@X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00088\u00109\u001a\u0004\u0008:\u0010;\u00a8\u0006B"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "",
        "",
        "id",
        "Lcom/adapty/ui/internal/utils/FlowMode;",
        "mode",
        "",
        "isHard",
        "isRtl",
        "Ljava/util/Locale;",
        "locale",
        "localizationId",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "assets",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
        "texts",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;",
        "screens",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
        "navigators",
        "initialScript",
        "showPurchaseLoader",
        "showRestoreLoader",
        "isLegacyFormat",
        "<init>",
        "(Ljava/lang/String;Lcom/adapty/ui/internal/utils/FlowMode;ZZLjava/util/Locale;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Ljava/util/Map;Ljava/lang/String;ZZZ)V",
        "LTi2;",
        "prepareForReuse",
        "()V",
        "Ljava/lang/String;",
        "getId$adapty_ui_release",
        "()Ljava/lang/String;",
        "Lcom/adapty/ui/internal/utils/FlowMode;",
        "getMode$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/FlowMode;",
        "Z",
        "()Z",
        "isRtl$adapty_ui_release",
        "Ljava/util/Locale;",
        "getLocale$adapty_ui_release",
        "()Ljava/util/Locale;",
        "getLocalizationId$adapty_ui_release",
        "Ljava/util/Map;",
        "getAssets$adapty_ui_release",
        "()Ljava/util/Map;",
        "getTexts$adapty_ui_release",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;",
        "getScreens$adapty_ui_release",
        "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;",
        "getNavigators$adapty_ui_release",
        "getInitialScript$adapty_ui_release",
        "getShowPurchaseLoader$adapty_ui_release",
        "getShowRestoreLoader$adapty_ui_release",
        "isLegacyFormat$adapty_ui_release",
        "Lcom/adapty/ui/internal/store/FlowRuntimeState;",
        "runtimeState",
        "Lcom/adapty/ui/internal/store/FlowRuntimeState;",
        "getRuntimeState$adapty_ui_release",
        "()Lcom/adapty/ui/internal/store/FlowRuntimeState;",
        "Asset",
        "NavigatorConfig",
        "RichText",
        "Screen",
        "ScreenBundle",
        "TextItem",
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
.field public static final $stable:I = 0x8


# instance fields
.field private final assets:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;"
        }
    .end annotation
.end field

.field private final id:Ljava/lang/String;

.field private final initialScript:Ljava/lang/String;

.field private final isHard:Z

.field private final isLegacyFormat:Z

.field private final isRtl:Z

.field private final locale:Ljava/util/Locale;

.field private final localizationId:Ljava/lang/String;

.field private final mode:Lcom/adapty/ui/internal/utils/FlowMode;

.field private final navigators:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
            ">;"
        }
    .end annotation
.end field

.field private final runtimeState:Lcom/adapty/ui/internal/store/FlowRuntimeState;

.field private final screens:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

.field private final showPurchaseLoader:Z

.field private final showRestoreLoader:Z

.field private final texts:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/adapty/ui/internal/utils/FlowMode;ZZLjava/util/Locale;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Ljava/util/Map;Ljava/lang/String;ZZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/utils/FlowMode;",
            "ZZ",
            "Ljava/util/Locale;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
            ">;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
            ">;",
            "Ljava/lang/String;",
            "ZZZ)V"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mode"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "assets"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "texts"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "screens"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "navigators"

    invoke-static {p10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "initialScript"

    invoke-static {p11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->id:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->mode:Lcom/adapty/ui/internal/utils/FlowMode;

    .line 4
    iput-boolean p3, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->isHard:Z

    .line 5
    iput-boolean p4, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->isRtl:Z

    .line 6
    iput-object p5, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->locale:Ljava/util/Locale;

    .line 7
    iput-object p6, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->localizationId:Ljava/lang/String;

    .line 8
    iput-object p7, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->assets:Ljava/util/Map;

    .line 9
    iput-object p8, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->texts:Ljava/util/Map;

    .line 10
    iput-object p9, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->screens:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    .line 11
    iput-object p10, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->navigators:Ljava/util/Map;

    .line 12
    iput-object p11, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->initialScript:Ljava/lang/String;

    .line 13
    iput-boolean p12, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->showPurchaseLoader:Z

    .line 14
    iput-boolean p13, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->showRestoreLoader:Z

    .line 15
    iput-boolean p14, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->isLegacyFormat:Z

    .line 16
    new-instance p1, Lcom/adapty/ui/internal/store/FlowRuntimeState;

    invoke-direct {p1}, Lcom/adapty/ui/internal/store/FlowRuntimeState;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->runtimeState:Lcom/adapty/ui/internal/store/FlowRuntimeState;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/adapty/ui/internal/utils/FlowMode;ZZLjava/util/Locale;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Ljava/util/Map;Ljava/lang/String;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 17

    move/from16 v0, p15

    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    move-object v8, v1

    goto :goto_0

    :cond_0
    move-object/from16 v8, p6

    :goto_0
    and-int/lit16 v0, v0, 0x2000

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    move/from16 v16, v0

    :goto_1
    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move/from16 v5, p3

    move/from16 v6, p4

    move-object/from16 v7, p5

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    move-object/from16 v12, p10

    move-object/from16 v13, p11

    move/from16 v14, p12

    move/from16 v15, p13

    goto :goto_2

    :cond_1
    move/from16 v16, p14

    goto :goto_1

    .line 17
    :goto_2
    invoke-direct/range {v2 .. v16}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/utils/FlowMode;ZZLjava/util/Locale;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Ljava/util/Map;Ljava/lang/String;ZZZ)V

    return-void
.end method


# virtual methods
.method public final synthetic getAssets$adapty_ui_release()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->assets:Ljava/util/Map;

    return-object v0
.end method

.method public final synthetic getId$adapty_ui_release()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final synthetic getInitialScript$adapty_ui_release()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->initialScript:Ljava/lang/String;

    return-object v0
.end method

.method public final synthetic getLocale$adapty_ui_release()Ljava/util/Locale;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->locale:Ljava/util/Locale;

    return-object v0
.end method

.method public final synthetic getLocalizationId$adapty_ui_release()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->localizationId:Ljava/lang/String;

    return-object v0
.end method

.method public final synthetic getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->mode:Lcom/adapty/ui/internal/utils/FlowMode;

    return-object v0
.end method

.method public final synthetic getNavigators$adapty_ui_release()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->navigators:Ljava/util/Map;

    return-object v0
.end method

.method public final synthetic getRuntimeState$adapty_ui_release()Lcom/adapty/ui/internal/store/FlowRuntimeState;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->runtimeState:Lcom/adapty/ui/internal/store/FlowRuntimeState;

    return-object v0
.end method

.method public final synthetic getScreens$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->screens:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    return-object v0
.end method

.method public final synthetic getShowPurchaseLoader$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->showPurchaseLoader:Z

    return v0
.end method

.method public final synthetic getShowRestoreLoader$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->showRestoreLoader:Z

    return v0
.end method

.method public final synthetic getTexts$adapty_ui_release()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->texts:Ljava/util/Map;

    return-object v0
.end method

.method public final isHard()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->isHard:Z

    return v0
.end method

.method public final synthetic isLegacyFormat$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->isLegacyFormat:Z

    return v0
.end method

.method public final synthetic isRtl$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->isRtl:Z

    return v0
.end method

.method public final prepareForReuse()V
    .locals 4

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->runtimeState:Lcom/adapty/ui/internal/store/FlowRuntimeState;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowRuntimeState;->clear()V

    const/4 v0, 0x0

    :try_start_0
    sget-object v1, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    const-class v2, Lcom/adapty/ui/internal/script/StateHandler;

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v1, v0, v2, v0}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/script/StateHandler;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    :goto_0
    instance-of v2, v1, LiI1;

    if-eqz v2, :cond_0

    move-object v1, v0

    :cond_0
    check-cast v1, Lcom/adapty/ui/internal/script/StateHandler;

    if-eqz v1, :cond_1

    invoke-interface {v1}, Lcom/adapty/ui/internal/script/StateHandler;->getStateOwner()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, p0, :cond_1

    invoke-interface {v1, v0}, Lcom/adapty/ui/internal/script/StateHandler;->setStateOwner(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method
