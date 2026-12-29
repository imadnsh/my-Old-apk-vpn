.class Lcom/ironsource/ia$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/ia;->a(Landroid/app/Activity;Lcom/ironsource/da;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/i5;

.field final synthetic b:Ljava/util/Map;

.field final synthetic c:Lcom/ironsource/ia;


# direct methods
.method public constructor <init>(Lcom/ironsource/ia;Lcom/ironsource/i5;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ironsource/ia$g;->c:Lcom/ironsource/ia;

    iput-object p2, p0, Lcom/ironsource/ia$g;->a:Lcom/ironsource/i5;

    iput-object p3, p0, Lcom/ironsource/ia$g;->b:Ljava/util/Map;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    iget-object v0, p0, Lcom/ironsource/ia$g;->c:Lcom/ironsource/ia;

    invoke-static {v0}, Lcom/ironsource/ia;->a(Lcom/ironsource/ia;)Lcom/ironsource/sdk/controller/e;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/ia$g;->a:Lcom/ironsource/i5;

    iget-object v3, p0, Lcom/ironsource/ia$g;->b:Ljava/util/Map;

    invoke-virtual {v1, v2, v3, v0}, Lcom/ironsource/sdk/controller/e;->a(Lcom/ironsource/i5;Ljava/util/Map;Lcom/ironsource/I4;)V

    return-void
.end method
