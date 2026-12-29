.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->AdaptyFlowInternal(Lcom/adapty/ui/internal/ui/FlowViewModel;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function2;"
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
.field final synthetic $insetsFallback$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $userArgs:Lcom/adapty/ui/internal/ui/UserArgs;

.field final synthetic $viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

.field final synthetic $viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/FlowViewModel;LV31;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/internal/ui/UserArgs;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/FlowViewModel;",
            "LV31;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Lcom/adapty/ui/internal/ui/UserArgs;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;->$insetsFallback$delegate:LV31;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;->$userArgs:Lcom/adapty/ui/internal/ui/UserArgs;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method private static final invoke$lambda$5$lambda$1(Ld02;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")Z"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method private static final invoke$lambda$5$lambda$3(Ld02;)Lcom/adapty/ui/internal/store/AlertDialogState;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")",
            "Lcom/adapty/ui/internal/store/AlertDialogState;"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/store/AlertDialogState;

    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 14

    move-object v3, p1

    and-int/lit8 v0, p2, 0xb

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    .line 2
    move-object v0, v3

    check-cast v0, LfC;

    invoke-virtual {v0}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v0}, LfC;->R()V

    return-void

    :cond_1
    :goto_0
    const/4 v6, 0x0

    .line 4
    invoke-static {p1, v6}, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->getInsets(LXB;I)Lcom/adapty/ui/internal/utils/InsetWrapper;

    move-result-object v8

    .line 5
    iget-object v9, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iget-object v10, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;->$insetsFallback$delegate:LV31;

    iget-object v11, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v12, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;->$userArgs:Lcom/adapty/ui/internal/ui/UserArgs;

    .line 6
    sget-object v0, LyV0;->b:LDn;

    .line 7
    invoke-static {v6, v0}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    .line 8
    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v1

    .line 9
    move-object v13, v3

    check-cast v13, LfC;

    .line 10
    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v2

    .line 11
    sget-object v4, Le11;->a:Le11;

    invoke-static {p1, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    .line 12
    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    sget-object v5, LTB;->b:LQC;

    .line 14
    invoke-virtual {v13}, LfC;->c0()V

    .line 15
    iget-boolean v7, v13, LfC;->S:Z

    if-eqz v7, :cond_2

    .line 16
    invoke-virtual {v13, v5}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 17
    :cond_2
    invoke-virtual {v13}, LfC;->m0()V

    .line 18
    :goto_1
    sget-object v5, LTB;->f:LAb;

    .line 19
    invoke-static {p1, v0, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 20
    sget-object v0, LTB;->e:LAb;

    .line 21
    invoke-static {p1, v2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 22
    sget-object v0, LTB;->g:LAb;

    .line 23
    iget-boolean v2, v13, LfC;->S:Z

    if-nez v2, :cond_3

    .line 24
    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    .line 25
    :cond_3
    invoke-static {v1, v13, v1, v0}, LLz;->s(ILfC;ILAb;)V

    .line 26
    :cond_4
    sget-object v0, LTB;->d:LAb;

    .line 27
    invoke-static {p1, v4, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 28
    new-instance v7, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;

    invoke-direct/range {v7 .. v12}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;-><init>(Lcom/adapty/ui/internal/utils/InsetWrapper;Lcom/adapty/ui/internal/ui/FlowViewModel;LV31;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/internal/ui/UserArgs;)V

    const v0, 0x19c8ed03

    invoke-static {p1, v0, v7}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v2

    const/16 v4, 0xc00

    const/4 v5, 0x7

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static/range {v0 .. v5}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    .line 29
    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    .line 30
    sget-object v1, LWB;->a:LZ81;

    if-ne v0, v1, :cond_5

    .line 31
    new-instance v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$isLoading$2$1;

    invoke-direct {v0, v9}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$isLoading$2$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-static {v0}, Lje0;->t(Lte0;)LrR;

    move-result-object v0

    .line 32
    invoke-virtual {v13, v0}, LfC;->j0(Ljava/lang/Object;)V

    .line 33
    :cond_5
    check-cast v0, Ld02;

    const v2, 0x7e41ddbe

    invoke-virtual {v13, v2}, LfC;->Z(I)V

    .line 34
    invoke-static {v0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;->invoke$lambda$5$lambda$1(Ld02;)Z

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_6

    const/4 v0, 0x0

    .line 35
    invoke-static {v0, p1, v6, v2}, Lcom/adapty/ui/internal/ui/LoadingKt;->Loading(Lh11;LXB;II)V

    .line 36
    :cond_6
    invoke-virtual {v13, v6}, LfC;->p(Z)V

    .line 37
    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_7

    .line 38
    new-instance v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$alertDialogState$2$1;

    invoke-direct {v0, v9}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$alertDialogState$2$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-static {v0}, Lje0;->t(Lte0;)LrR;

    move-result-object v0

    .line 39
    invoke-virtual {v13, v0}, LfC;->j0(Ljava/lang/Object;)V

    .line 40
    :cond_7
    check-cast v0, Ld02;

    .line 41
    invoke-static {v0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;->invoke$lambda$5$lambda$3(Ld02;)Lcom/adapty/ui/internal/store/AlertDialogState;

    move-result-object v0

    if-nez v0, :cond_8

    goto :goto_2

    .line 42
    :cond_8
    new-instance v1, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$2$1;

    invoke-direct {v1, v9, v0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$2$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/internal/store/AlertDialogState;)V

    const/16 v4, 0x8

    invoke-static {v0, v1, p1, v4}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->access$AlertDialogHost(Lcom/adapty/ui/internal/store/AlertDialogState;Lkotlin/jvm/functions/Function1;LXB;I)V

    .line 43
    :goto_2
    invoke-virtual {v13, v2}, LfC;->p(Z)V

    return-void
.end method
