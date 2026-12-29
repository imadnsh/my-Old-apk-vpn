.class public final Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;
.super Landroidx/fragment/app/i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;,
        Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\n\u001a\u00020\t2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;",
        "Landroidx/fragment/app/i;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "LTi2;",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "Landroid/app/Dialog;",
        "onCreateDialog",
        "(Landroid/os/Bundle;)Landroid/app/Dialog;",
        "Landroid/content/DialogInterface;",
        "dialog",
        "onCancel",
        "(Landroid/content/DialogInterface;)V",
        "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;",
        "flowUiManager$delegate",
        "Lcom/adapty/internal/crossplatform/RetryLazyVal;",
        "getFlowUiManager",
        "()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;",
        "flowUiManager",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;",
        "getListener",
        "()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;",
        "listener",
        "Companion",
        "Listener",
        "crossplatform_release"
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
.field private static final CONFIG:Ljava/lang/String; = "config"

.field public static final Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Companion;

.field public static final PRIMARY_ACTION:Ljava/lang/String; = "primary"

.field public static final SECONDARY_ACTION:Ljava/lang/String; = "secondary"

.field public static final TAG:Ljava/lang/String; = "AdaptyUIDialog"


# instance fields
.field private final flowUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroidx/fragment/app/i;-><init>()V

    sget-object v0, Lcom/adapty/internal/crossplatform/ui/Dependencies;->INSTANCE:Lcom/adapty/internal/crossplatform/ui/Dependencies;

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$special$$inlined$safeInject$crossplatform_release$default$1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$special$$inlined$safeInject$crossplatform_release$default$1;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/RetryLazyValKt;->retryLazy(Lte0;)Lcom/adapty/internal/crossplatform/RetryLazyVal;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->flowUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

    return-void
.end method

.method private final getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->flowUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    return-object v0
.end method

.method private final getListener()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;
    .locals 1

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->getOnDialogActionListener()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public static synthetic i(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;Landroid/content/DialogInterface;I)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->onCreateDialog$lambda$6$lambda$5$lambda$4(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static synthetic j(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;Landroid/content/DialogInterface;I)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->onCreateDialog$lambda$6$lambda$3$lambda$2(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;Landroid/content/DialogInterface;I)V

    return-void
.end method

.method private static final onCreateDialog$lambda$6$lambda$3$lambda$2(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;Landroid/content/DialogInterface;I)V
    .locals 0

    const-string p1, "this$0"

    invoke-static {p0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->getListener()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;

    move-result-object p0

    if-eqz p0, :cond_0

    const-string p1, "primary"

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;->onDialogAction(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method private static final onCreateDialog$lambda$6$lambda$5$lambda$4(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;Landroid/content/DialogInterface;I)V
    .locals 0

    const-string p1, "this$0"

    invoke-static {p0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->getListener()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;

    move-result-object p0

    if-eqz p0, :cond_0

    const-string p1, "secondary"

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;->onDialogAction(Ljava/lang/String;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public onCancel(Landroid/content/DialogInterface;)V
    .locals 2

    const-string v0, "dialog"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->getListener()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "primary"

    invoke-interface {v0, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;->onDialogAction(Ljava/lang/String;)V

    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/i;->onCancel(Landroid/content/DialogInterface;)V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    invoke-super {p0, p1}, Landroidx/fragment/app/i;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->getListener()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;

    move-result-object p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Landroidx/fragment/app/i;->dismissAllowingStateLoss()V

    :cond_0
    return-void
.end method

.method public onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 4

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "config"

    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v1

    check-cast v1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    goto :goto_1

    :goto_0
    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    :goto_1
    instance-of v2, v1, LiI1;

    if-eqz v2, :cond_1

    goto :goto_2

    :cond_1
    move-object v0, v1

    :goto_2
    check-cast v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;

    if-nez v0, :cond_2

    invoke-virtual {p0}, Landroidx/fragment/app/i;->dismissAllowingStateLoss()V

    invoke-super {p0, p1}, Landroidx/fragment/app/i;->onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;

    move-result-object p1

    return-object p1

    :cond_2
    new-instance p1, Landroid/app/AlertDialog$Builder;

    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    move-result-object v1

    sget v2, Lcom/adapty/internal/crossplatform/R$style;->AdaptyAlertDialogTheme:I

    invoke-direct {p1, v1, v2}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;->getTitle()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;->getContent()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;->getDefaultActionTitle()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_3

    new-instance v2, Ld6;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Ld6;-><init>(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;I)V

    invoke-virtual {p1, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    :cond_3
    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;->getSecondaryActionTitle()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v1, Ld6;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Ld6;-><init>(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;I)V

    invoke-virtual {p1, v0, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    :cond_4
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p1

    const-string v0, "Builder(requireContext()\u2026  }\n            .create()"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method
