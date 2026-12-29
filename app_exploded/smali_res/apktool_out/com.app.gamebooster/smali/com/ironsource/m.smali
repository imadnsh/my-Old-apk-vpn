.class public abstract Lcom/ironsource/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/Y8;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->f()Lcom/ironsource/Y8;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/m;->a:Lcom/ironsource/Y8;

    return-void
.end method


# virtual methods
.method public final l()Lcom/ironsource/Y8;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/m;->a:Lcom/ironsource/Y8;

    return-object v0
.end method
