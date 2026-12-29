.class public final Lcom/ironsource/l7$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/l7;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/l7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Lcom/ironsource/n7;


# direct methods
.method public constructor <init>(Lcom/ironsource/n7;)V
    .locals 1

    const-string v0, "strategy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/l7$a;->a:Lcom/ironsource/n7;

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    const-string v0, "WebView is unavailable"

    return-object v0
.end method

.method public b()Lcom/ironsource/n7;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/l7$a;->a:Lcom/ironsource/n7;

    return-object v0
.end method

.method public final c()Lcom/ironsource/n7;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/l7$a;->a:Lcom/ironsource/n7;

    return-object v0
.end method
