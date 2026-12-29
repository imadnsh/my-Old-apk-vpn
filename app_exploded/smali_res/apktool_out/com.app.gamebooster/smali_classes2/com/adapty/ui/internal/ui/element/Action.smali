.class public final Lcom/adapty/ui/internal/ui/element/Action;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u00002\u00020\u0001B-\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u0008R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/Action;",
        "",
        "func",
        "",
        "params",
        "",
        "scope",
        "Lcom/adapty/ui/internal/utils/Scope;",
        "(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;)V",
        "getFunc$adapty_ui_release",
        "()Ljava/lang/String;",
        "getParams$adapty_ui_release",
        "()Ljava/util/Map;",
        "getScope$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/Scope;",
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
.field private final func:Ljava/lang/String;

.field private final params:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final scope:Lcom/adapty/ui/internal/utils/Scope;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/adapty/ui/internal/utils/Scope;",
            ")V"
        }
    .end annotation

    const-string v0, "func"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "params"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/Action;->func:Ljava/lang/String;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/Action;->params:Ljava/util/Map;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/Action;->scope:Lcom/adapty/ui/internal/utils/Scope;

    return-void
.end method


# virtual methods
.method public final getFunc$adapty_ui_release()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/Action;->func:Ljava/lang/String;

    return-object v0
.end method

.method public final getParams$adapty_ui_release()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/Action;->params:Ljava/util/Map;

    return-object v0
.end method

.method public final getScope$adapty_ui_release()Lcom/adapty/ui/internal/utils/Scope;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/Action;->scope:Lcom/adapty/ui/internal/utils/Scope;

    return-object v0
.end method
