.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertActionButton$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->AlertActionButton(Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;Lkotlin/jvm/functions/Function1;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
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
.field final synthetic $action:Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertActionButton$2;->$action:Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LkK1;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertActionButton$2;->invoke(LkK1;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LkK1;LXB;I)V
    .locals 24

    const-string v0, "$this$TextButton"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v0, p3, 0x51

    const/16 v1, 0x10

    if-ne v0, v1, :cond_0

    .line 2
    move-object/from16 v0, p2

    check-cast v0, LfC;

    invoke-virtual {v0}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_1

    :cond_0
    move-object/from16 v0, p0

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, LfC;->R()V

    return-void

    :goto_0
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertActionButton$2;->$action:Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;->getTitle()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_2

    const-string v1, ""

    :cond_2
    move-object v2, v1

    const/16 v22, 0x0

    const v23, 0x1fffe

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    move-object/from16 v20, p2

    invoke-static/range {v2 .. v23}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    return-void
.end method
