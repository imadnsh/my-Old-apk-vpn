.class public final Lcom/ironsource/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/n6;


# instance fields
.field private final a:Lcom/ironsource/yd;


# direct methods
.method public constructor <init>(Lcom/ironsource/yd;)V
    .locals 1

    const-string v0, "folderRootUrl"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/d;->a:Lcom/ironsource/yd;

    return-void
.end method


# virtual methods
.method public value()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lcom/ironsource/d;->a:Lcom/ironsource/yd;

    invoke-virtual {v0}, Lcom/ironsource/yd;->a()Ljava/lang/String;

    move-result-object v0

    const-string v1, "/abTestMap.json"

    invoke-static {v0, v1}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
