.class Lcom/ironsource/z3$d;
.super Lcom/ironsource/environment/thread/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/z3;->onAdLoadSuccess()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic b:Lcom/ironsource/z3;


# direct methods
.method public constructor <init>(Lcom/ironsource/z3;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/z3$d;->b:Lcom/ironsource/z3;

    invoke-direct {p0}, Lcom/ironsource/environment/thread/a;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/z3$d;->b:Lcom/ironsource/z3;

    invoke-static {v0}, Lcom/ironsource/z3;->b(Lcom/ironsource/z3;)V

    return-void
.end method
