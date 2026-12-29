.class public final Lcom/ironsource/wb$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/wb;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Lcom/ironsource/wb;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ironsource/wb;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/wb;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v0, p0, Lcom/ironsource/wb$a;->a:Lcom/ironsource/wb;

    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/Ab;)Lcom/ironsource/wb$a;
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/wb$a;->a:Lcom/ironsource/wb;

    invoke-virtual {v0, p1}, Lcom/ironsource/wb;->a(Lcom/ironsource/Ab;)V

    return-object p0
.end method

.method public final a(Ljava/lang/String;)Lcom/ironsource/wb$a;
    .locals 1

    const-string v0, "adUnitId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/wb$a;->a:Lcom/ironsource/wb;

    invoke-static {v0, p1}, Lcom/ironsource/wb;->a(Lcom/ironsource/wb;Ljava/lang/String;)V

    return-object p0
.end method

.method public final a()Lcom/ironsource/wb;
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/ironsource/wb$a;->a:Lcom/ironsource/wb;

    return-object v0
.end method

.method public final b(Ljava/lang/String;)Lcom/ironsource/wb$a;
    .locals 1

    const-string v0, "placementName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/wb$a;->a:Lcom/ironsource/wb;

    invoke-static {v0, p1}, Lcom/ironsource/wb;->b(Lcom/ironsource/wb;Ljava/lang/String;)V

    return-object p0
.end method
