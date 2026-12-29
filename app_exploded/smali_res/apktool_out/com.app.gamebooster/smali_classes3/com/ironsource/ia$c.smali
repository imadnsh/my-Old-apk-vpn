.class Lcom/ironsource/ia$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/ia;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/ironsource/gd;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Lcom/ironsource/i5;

.field final synthetic d:Lcom/ironsource/ia;


# direct methods
.method public constructor <init>(Lcom/ironsource/ia;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/i5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ironsource/ia$c;->d:Lcom/ironsource/ia;

    iput-object p2, p0, Lcom/ironsource/ia$c;->a:Ljava/lang/String;

    iput-object p3, p0, Lcom/ironsource/ia$c;->b:Ljava/lang/String;

    iput-object p4, p0, Lcom/ironsource/ia$c;->c:Lcom/ironsource/i5;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    iget-object v0, p0, Lcom/ironsource/ia$c;->d:Lcom/ironsource/ia;

    invoke-static {v0}, Lcom/ironsource/ia;->a(Lcom/ironsource/ia;)Lcom/ironsource/sdk/controller/e;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/ia$c;->a:Ljava/lang/String;

    iget-object v3, p0, Lcom/ironsource/ia$c;->b:Ljava/lang/String;

    iget-object v4, p0, Lcom/ironsource/ia$c;->c:Lcom/ironsource/i5;

    invoke-virtual {v1, v2, v3, v4, v0}, Lcom/ironsource/sdk/controller/e;->a(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/i5;Lcom/ironsource/I4;)V

    return-void
.end method
