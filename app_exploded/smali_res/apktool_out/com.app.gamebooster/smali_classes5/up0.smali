.class public final synthetic Lup0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/ironsource/mb;

.field public final synthetic b:Lcom/ironsource/w5;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/mb;Lcom/ironsource/w5;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lup0;->a:Lcom/ironsource/mb;

    iput-object p2, p0, Lup0;->b:Lcom/ironsource/w5;

    iput-wide p3, p0, Lup0;->c:J

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lup0;->b:Lcom/ironsource/w5;

    iget-wide v1, p0, Lup0;->c:J

    iget-object v3, p0, Lup0;->a:Lcom/ironsource/mb;

    invoke-static {v3, v0, v1, v2}, Lcom/ironsource/Ib;->b(Lcom/ironsource/mb;Lcom/ironsource/w5;J)LTi2;

    move-result-object v0

    return-object v0
.end method
