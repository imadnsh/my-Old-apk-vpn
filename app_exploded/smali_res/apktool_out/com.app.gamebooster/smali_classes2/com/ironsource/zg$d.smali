.class public final Lcom/ironsource/zg$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/zg$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/zg;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/zg$b;)Lcom/ironsource/zg;
    .locals 4

    const-string v0, "timerConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/ironsource/zg$e;

    new-instance v1, Lcom/ironsource/Bg;

    invoke-virtual {p1}, Lcom/ironsource/zg$b;->b()J

    move-result-wide v2

    invoke-direct {v1, v2, v3}, Lcom/ironsource/Bg;-><init>(J)V

    invoke-direct {v0, v1}, Lcom/ironsource/zg$e;-><init>(Lcom/ironsource/Bg;)V

    return-object v0
.end method
