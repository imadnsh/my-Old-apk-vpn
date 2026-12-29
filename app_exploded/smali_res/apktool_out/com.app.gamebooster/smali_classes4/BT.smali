.class public final LBT;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroidx/fragment/app/x;

.field public b:Lj7;

.field public final synthetic c:Lcom/facebook/react/modules/dialog/DialogModule;


# direct methods
.method public constructor <init>(Lcom/facebook/react/modules/dialog/DialogModule;Landroidx/fragment/app/x;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBT;->c:Lcom/facebook/react/modules/dialog/DialogModule;

    iput-object p2, p0, LBT;->a:Landroidx/fragment/app/x;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, LBT;->c:Lcom/facebook/react/modules/dialog/DialogModule;

    invoke-static {v0}, Lcom/facebook/react/modules/dialog/DialogModule;->access$isInForeground$p(Lcom/facebook/react/modules/dialog/DialogModule;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LBT;->a:Landroidx/fragment/app/x;

    const-string v1, "com.facebook.catalyst.react.dialog.DialogModule"

    invoke-virtual {v0, v1}, Landroidx/fragment/app/x;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object v0

    check-cast v0, Lj7;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/fragment/app/o;->isResumed()Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    invoke-virtual {v0}, Landroidx/fragment/app/i;->dismiss()V

    :cond_1
    return-void
.end method
