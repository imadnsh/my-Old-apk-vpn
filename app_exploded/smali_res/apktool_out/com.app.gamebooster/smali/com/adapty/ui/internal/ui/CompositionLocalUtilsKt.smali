.class public final Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b0\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u001a3\u0010\u0006\u001a\u00020\u0004\"\u0004\u0008\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a9\u0010\u0006\u001a\u00020\u00042\u001a\u0010\t\u001a\u000e\u0012\n\u0008\u0001\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u0008\"\u0006\u0012\u0002\u0008\u00030\u00012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\n\u001a\u001f\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000eH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u0011H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\"*\u0010\u0015\u001a\u0012\u0012\u000e\u0012\u000c\u0012\u0004\u0012\u00020\u00110\u0003j\u0002`\u00140\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\":\u0010\u001a\u001a\"\u0012\u001e\u0012\u001c\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000e0\u0003j\u0002`\u00190\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u0016\u001a\u0004\u0008\u001b\u0010\u0018\":\u0010!\u001a\"\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001cj\u0002` 0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008!\u0010\u0016\u001a\u0004\u0008\"\u0010\u0018\"\u001a\u0010$\u001a\u00020#8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'\" \u0010(\u001a\u0008\u0012\u0004\u0012\u00020#0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008(\u0010\u0016\u001a\u0004\u0008)\u0010\u0018\" \u0010*\u001a\u0008\u0012\u0004\u0012\u00020#0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008*\u0010\u0016\u001a\u0004\u0008+\u0010\u0018\" \u0010-\u001a\u0008\u0012\u0004\u0012\u00020,0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008-\u0010\u0016\u001a\u0004\u0008.\u0010\u0018\"\"\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00080\u0010\u0016\u001a\u0004\u00081\u0010\u0018\"\"\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00083\u0010\u0016\u001a\u0004\u00084\u0010\u0018\",\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u0002050\u000b0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00086\u0010\u0016\u001a\u0004\u00087\u0010\u0018\"0\u0010:\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u0002080\u000bj\u0002`90\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008:\u0010\u0016\u001a\u0004\u0008;\u0010\u0018\"\"\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008=\u0010\u0016\u001a\u0004\u0008>\u0010\u0018\"\"\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008?\u0010\u0016\u001a\u0004\u0008@\u0010\u0018\",\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u00040A0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008C\u0010\u0016\u001a\u0004\u0008D\u0010\u0018\" \u0010F\u001a\u0008\u0012\u0004\u0012\u00020E0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008F\u0010\u0016\u001a\u0004\u0008G\u0010\u0018\"4\u0010L\u001a\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001cj\u0002` 8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008J\u0010K\u001a\u0004\u0008H\u0010I\u00a8\u0006M"
    }
    d2 = {
        "T",
        "Ldv1;",
        "local",
        "Lkotlin/Function0;",
        "LTi2;",
        "content",
        "ClearCompositionLocalProvider",
        "(Ldv1;Lkotlin/jvm/functions/Function2;LXB;I)V",
        "",
        "locals",
        "([Ldv1;Lkotlin/jvm/functions/Function2;LXB;I)V",
        "",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "resolveAssets",
        "(LXB;I)Ljava/util/Map;",
        "Lcom/adapty/ui/internal/script/StateAccessor;",
        "resolveState",
        "(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;",
        "Lcom/adapty/ui/internal/ui/element/ResolveState;",
        "LocalResolveState",
        "Ldv1;",
        "getLocalResolveState",
        "()Ldv1;",
        "Lcom/adapty/ui/internal/ui/element/ResolveAssets;",
        "LocalResolveAssets",
        "getLocalResolveAssets",
        "Lkotlin/Function2;",
        "Lcom/adapty/ui/internal/text/StringId;",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "Lcom/adapty/ui/internal/text/StringWrapper;",
        "Lcom/adapty/ui/internal/ui/element/ResolveText;",
        "LocalResolveText",
        "getLocalResolveText",
        "Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "FAKE_NAVIGATOR_ENTRY",
        "Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "getFAKE_NAVIGATOR_ENTRY",
        "()Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "LocalScreenInstance",
        "getLocalScreenInstance",
        "LocalNavigatorEntry",
        "getLocalNavigatorEntry",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;",
        "LocalScreenBundle",
        "getLocalScreenBundle",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
        "LocalNavigatorConfig",
        "getLocalNavigatorConfig",
        "Lcom/adapty/ui/internal/store/ScrollCommand;",
        "LocalScrollCommand",
        "getLocalScrollCommand",
        "Lcom/adapty/ui/internal/store/TimerSetCommand;",
        "LocalTimerCommands",
        "getLocalTimerCommands",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
        "Lcom/adapty/ui/internal/mapping/element/Texts;",
        "LocalTexts",
        "getLocalTexts",
        "Lcom/adapty/ui/internal/store/FocusCommand;",
        "LocalFocusCommand",
        "getLocalFocusCommand",
        "LocalCurrentFocusId",
        "getLocalCurrentFocusId",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LocalDispatch",
        "getLocalDispatch",
        "",
        "LocalUiEnabled",
        "getLocalUiEnabled",
        "getResolveText",
        "(LXB;I)LIe0;",
        "getResolveText$annotations",
        "()V",
        "resolveText",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final FAKE_NAVIGATOR_ENTRY:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field private static final LocalCurrentFocusId:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalDispatch:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalFocusCommand:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalNavigatorConfig:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalNavigatorEntry:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalResolveAssets:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalResolveState:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalResolveText:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalScreenBundle:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalScreenInstance:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalScrollCommand:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalTexts:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalTimerCommands:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalUiEnabled:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 12

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveState$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveState$1;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalResolveState:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveAssets$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveAssets$1;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalResolveAssets:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalResolveText:Ldv1;

    new-instance v2, Lcom/adapty/ui/internal/ui/NavigationEntry;

    const/16 v10, 0x20

    const/4 v11, 0x0

    const-string v3, "fake"

    const-string v4, "fake"

    const/4 v5, 0x0

    const-string v6, "fake"

    const/4 v7, 0x0

    const-wide/16 v8, 0x0

    invoke-direct/range {v2 .. v11}, Lcom/adapty/ui/internal/ui/NavigationEntry;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v2, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->FAKE_NAVIGATOR_ENTRY:Lcom/adapty/ui/internal/ui/NavigationEntry;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalScreenInstance$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalScreenInstance$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalScreenInstance:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalNavigatorEntry$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalNavigatorEntry$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalNavigatorEntry:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalScreenBundle$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalScreenBundle$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalScreenBundle:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalNavigatorConfig$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalNavigatorConfig$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalNavigatorConfig:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalScrollCommand$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalScrollCommand$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalScrollCommand:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalTimerCommands$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalTimerCommands$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalTimerCommands:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalTexts$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalTexts$1;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalTexts:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalFocusCommand$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalFocusCommand$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalFocusCommand:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalCurrentFocusId$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalCurrentFocusId$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalCurrentFocusId:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalDispatch$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalDispatch$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalDispatch:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalUiEnabled$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalUiEnabled$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalUiEnabled:Ldv1;

    return-void
.end method

.method public static final ClearCompositionLocalProvider(Ldv1;Lkotlin/jvm/functions/Function2;LXB;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ldv1;",
            "Lkotlin/jvm/functions/Function2;",
            "LXB;",
            "I)V"
        }
    .end annotation

    const-string v0, "local"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "content"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    check-cast p2, LfC;

    const v0, -0x478c9f47

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0xe

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x70

    if-nez v1, :cond_3

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, v0, 0x5b

    const/16 v2, 0x12

    if-ne v1, v2, :cond_5

    invoke-virtual {p2}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    .line 2
    :cond_4
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_4

    :cond_5
    :goto_3
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v1}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v1

    .line 4
    new-instance v2, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$1;

    invoke-direct {v2, p1, v0}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$1;-><init>(Lkotlin/jvm/functions/Function2;I)V

    const v0, -0x7886fa87

    invoke-static {p2, v0, v2}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v0

    const/16 v2, 0x38

    invoke-static {v1, v0, p2, v2}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    .line 5
    :goto_4
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-nez p2, :cond_6

    return-void

    :cond_6
    new-instance v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$2;

    invoke-direct {v0, p0, p1, p3}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$2;-><init>(Ldv1;Lkotlin/jvm/functions/Function2;I)V

    .line 6
    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public static final ClearCompositionLocalProvider([Ldv1;Lkotlin/jvm/functions/Function2;LXB;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ldv1;",
            "Lkotlin/jvm/functions/Function2;",
            "LXB;",
            "I)V"
        }
    .end annotation

    const-string v0, "locals"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "content"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    check-cast p2, LfC;

    const v0, -0x238934b3

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x70

    if-nez v0, :cond_1

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x20

    goto :goto_0

    :cond_0
    const/16 v0, 0x10

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    array-length v1, p0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const v2, -0x68bcea41

    .line 8
    invoke-virtual {p2, v2, v1}, LfC;->V(ILjava/lang/Object;)V

    array-length v1, p0

    const/4 v2, 0x0

    move v3, v2

    :goto_2
    if-ge v3, v1, :cond_3

    aget-object v4, p0, v3

    invoke-virtual {p2, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/4 v4, 0x4

    goto :goto_3

    :cond_2
    move v4, v2

    :goto_3
    or-int/2addr v0, v4

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    .line 9
    :cond_3
    invoke-virtual {p2, v2}, LfC;->p(Z)V

    and-int/lit8 v1, v0, 0xe

    if-nez v1, :cond_4

    or-int/lit8 v0, v0, 0x2

    :cond_4
    and-int/lit8 v1, v0, 0x5b

    const/16 v3, 0x12

    if-ne v1, v3, :cond_6

    .line 10
    invoke-virtual {p2}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_4

    .line 11
    :cond_5
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_6

    .line 12
    :cond_6
    :goto_4
    new-instance v1, Ljava/util/ArrayList;

    array-length v3, p0

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    array-length v3, p0

    move v4, v2

    :goto_5
    if-ge v4, v3, :cond_7

    aget-object v5, p0, v4

    .line 14
    const-string v6, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>"

    invoke-static {v5, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v6, 0x0

    .line 15
    invoke-virtual {v5, v6}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v5

    .line 16
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_5

    .line 17
    :cond_7
    new-array v2, v2, [Lfv1;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    .line 18
    check-cast v1, [Lfv1;

    .line 19
    array-length v2, v1

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Lfv1;

    new-instance v2, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$3;

    invoke-direct {v2, p1, v0}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$3;-><init>(Lkotlin/jvm/functions/Function2;I)V

    const v0, 0x49dbae8d

    invoke-static {p2, v0, v2}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v0

    const/16 v2, 0x38

    invoke-static {v1, v0, p2, v2}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    .line 20
    :goto_6
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-nez p2, :cond_8

    return-void

    :cond_8
    new-instance v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$4;

    invoke-direct {v0, p0, p1, p3}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$4;-><init>([Ldv1;Lkotlin/jvm/functions/Function2;I)V

    .line 21
    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public static final getFAKE_NAVIGATOR_ENTRY()Lcom/adapty/ui/internal/ui/NavigationEntry;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->FAKE_NAVIGATOR_ENTRY:Lcom/adapty/ui/internal/ui/NavigationEntry;

    return-object v0
.end method

.method public static final getLocalCurrentFocusId()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalCurrentFocusId:Ldv1;

    return-object v0
.end method

.method public static final getLocalDispatch()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalDispatch:Ldv1;

    return-object v0
.end method

.method public static final getLocalFocusCommand()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalFocusCommand:Ldv1;

    return-object v0
.end method

.method public static final getLocalNavigatorConfig()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalNavigatorConfig:Ldv1;

    return-object v0
.end method

.method public static final getLocalNavigatorEntry()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalNavigatorEntry:Ldv1;

    return-object v0
.end method

.method public static final getLocalResolveAssets()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalResolveAssets:Ldv1;

    return-object v0
.end method

.method public static final getLocalResolveState()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalResolveState:Ldv1;

    return-object v0
.end method

.method public static final getLocalResolveText()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalResolveText:Ldv1;

    return-object v0
.end method

.method public static final getLocalScreenBundle()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalScreenBundle:Ldv1;

    return-object v0
.end method

.method public static final getLocalScreenInstance()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalScreenInstance:Ldv1;

    return-object v0
.end method

.method public static final getLocalScrollCommand()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalScrollCommand:Ldv1;

    return-object v0
.end method

.method public static final getLocalTexts()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalTexts:Ldv1;

    return-object v0
.end method

.method public static final getLocalTimerCommands()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalTimerCommands:Ldv1;

    return-object v0
.end method

.method public static final getLocalUiEnabled()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalUiEnabled:Ldv1;

    return-object v0
.end method

.method public static final getResolveText(LXB;I)LIe0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LXB;",
            "I)",
            "LIe0;"
        }
    .end annotation

    check-cast p0, LfC;

    const p1, 0x69108034

    invoke-virtual {p0, p1}, LfC;->Z(I)V

    sget-object p1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalResolveText:Ldv1;

    invoke-virtual {p0, p1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LIe0;

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LfC;->p(Z)V

    return-object p1
.end method

.method public static synthetic getResolveText$annotations()V
    .locals 0
    .annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
    .end annotation

    return-void
.end method

.method public static final resolveAssets(LXB;I)Ljava/util/Map;
    .locals 1
    .annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LXB;",
            "I)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;"
        }
    .end annotation

    check-cast p0, LfC;

    const p1, -0x4d46d3f8

    invoke-virtual {p0, p1}, LfC;->Z(I)V

    sget-object p1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalResolveAssets:Ldv1;

    invoke-virtual {p0, p1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LfC;->p(Z)V

    return-object p1
.end method

.method public static final resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;
    .locals 2
    .annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
    .end annotation

    check-cast p0, LfC;

    const p1, 0x33be9312

    invoke-virtual {p0, p1}, LfC;->Z(I)V

    sget-object p1, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->LocalResolveState:Ldv1;

    invoke-virtual {p0, p1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/jvm/functions/Function2;

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {p1, p0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/script/StateAccessor;

    invoke-virtual {p0, v0}, LfC;->p(Z)V

    return-object p1
.end method
