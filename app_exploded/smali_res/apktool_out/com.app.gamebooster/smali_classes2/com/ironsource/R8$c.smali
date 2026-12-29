.class public final Lcom/ironsource/R8$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/W8$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/R8;->g()Lcom/ironsource/R8$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/R8$c$a;
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/R8;


# direct methods
.method public constructor <init>(Lcom/ironsource/R8;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/R8$c;->a:Lcom/ironsource/R8;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/Ug;)V
    .locals 1

    const-string v0, "viewVisibilityParams"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, Lcom/ironsource/R8$c;->a:Lcom/ironsource/R8;

    invoke-static {v0}, Lcom/ironsource/R8;->b(Lcom/ironsource/R8;)Lcom/ironsource/pc;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/ironsource/pc;->a(Lcom/ironsource/Ug;)V

    return-void
.end method

.method public a(Lcom/ironsource/W8$b;)V
    .locals 3

    const-string v0, "viewName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/ironsource/R8$c$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v1, v1, v2

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    .line 2
    iget-object p1, p0, Lcom/ironsource/R8$c;->a:Lcom/ironsource/R8;

    invoke-static {p1}, Lcom/ironsource/R8;->b(Lcom/ironsource/R8;)Lcom/ironsource/pc;

    move-result-object p1

    invoke-interface {p1}, Lcom/ironsource/pc;->c()V

    return-void

    .line 3
    :cond_0
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {p1}, Lcom/ironsource/W8$b;->c()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    .line 4
    iget-object v0, p0, Lcom/ironsource/R8$c;->a:Lcom/ironsource/R8;

    invoke-static {v0}, Lcom/ironsource/R8;->b(Lcom/ironsource/R8;)Lcom/ironsource/pc;

    move-result-object v0

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, p1}, Lcom/ironsource/pc;->a(Lorg/json/JSONObject;)V

    return-void
.end method
