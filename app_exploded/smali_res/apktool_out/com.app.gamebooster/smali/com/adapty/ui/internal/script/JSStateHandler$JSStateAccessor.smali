.class final Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/script/StateAccessor;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/script/JSStateHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "JSStateAccessor"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096\u0002\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;",
        "Lcom/adapty/ui/internal/script/StateAccessor;",
        "(Lcom/adapty/ui/internal/script/JSStateHandler;)V",
        "get",
        "",
        "key",
        "",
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
.field final synthetic this$0:Lcom/adapty/ui/internal/script/JSStateHandler;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/script/JSStateHandler;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;->this$0:Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public get(Ljava/lang/String;)Ljava/lang/Object;
    .locals 4

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/internal/script/JSPathUtils;->parsePath(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/script/PathComponent;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lcom/adapty/ui/internal/script/PathComponent;->getValue()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    iget-object v2, p0, Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;->this$0:Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {v2, v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->access$cell(Lcom/adapty/ui/internal/script/JSStateHandler;Ljava/lang/String;)LV31;

    move-result-object v0

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->N0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/script/PathComponent;

    instance-of v3, v0, Ljava/util/Map;

    if-eqz v3, :cond_2

    check-cast v0, Ljava/util/Map;

    goto :goto_0

    :cond_2
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_3

    invoke-virtual {v2}, Lcom/adapty/ui/internal/script/PathComponent;->getValue()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_1

    :cond_3
    move-object v0, v1

    :goto_1
    if-nez v0, :cond_1

    :cond_4
    return-object v0

    :cond_5
    :goto_2
    return-object v1
.end method
