.class public final Lcom/adapty/ui/internal/ui/FlowViewModelFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lro2;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\'\u0010\n\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010\u0007*\u00020\u00062\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/FlowViewModelFactory;",
        "Lro2;",
        "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;",
        "vmArgs",
        "<init>",
        "(Lcom/adapty/ui/internal/ui/FlowViewModelArgs;)V",
        "Lno2;",
        "T",
        "Ljava/lang/Class;",
        "modelClass",
        "create",
        "(Ljava/lang/Class;)Lno2;",
        "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;",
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


# instance fields
.field private final vmArgs:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/FlowViewModelArgs;)V
    .locals 1

    const-string v0, "vmArgs"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/FlowViewModelFactory;->vmArgs:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    return-void
.end method


# virtual methods
.method public bridge synthetic create(LXD0;LtH;)Lno2;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lro2;->create(LXD0;LtH;)Lno2;

    move-result-object p1

    return-object p1
.end method

.method public create(Ljava/lang/Class;)Lno2;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lno2;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    const-class v0, Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    new-instance p1, Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 5
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModelFactory;->vmArgs:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getFlowKey()Ljava/lang/String;

    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/FlowViewModelFactory;->vmArgs:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->isObserverMode()Z

    move-result v1

    .line 7
    iget-object v2, p0, Lcom/adapty/ui/internal/ui/FlowViewModelFactory;->vmArgs:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getTextResolver()Lcom/adapty/ui/internal/text/TextResolver;

    move-result-object v2

    .line 8
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/FlowViewModelFactory;->vmArgs:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getStateHandler()Lcom/adapty/ui/internal/script/StateHandler;

    move-result-object v3

    .line 9
    invoke-direct {p1, v0, v1, v2, v3}, Lcom/adapty/ui/internal/ui/FlowViewModel;-><init>(Ljava/lang/String;ZLcom/adapty/ui/internal/text/TextResolver;Lcom/adapty/ui/internal/script/StateHandler;)V

    .line 10
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModelFactory;->vmArgs:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/ui/FlowViewModelKt;->access$buildEffectHandlers(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/internal/ui/FlowViewModelArgs;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/ui/FlowViewModel;->setEffectHandlers$adapty_ui_release(Ljava/util/List;)V

    return-object p1

    .line 11
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v1, "Unknown ViewModel class: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public bridge synthetic create(Ljava/lang/Class;LtH;)Lno2;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lro2;->create(Ljava/lang/Class;LtH;)Lno2;

    move-result-object p1

    return-object p1
.end method
