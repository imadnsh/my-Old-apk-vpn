.class public final Lcom/ironsource/u4$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/u4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field static final synthetic a:Lcom/ironsource/u4$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ironsource/u4$c;

    invoke-direct {v0}, Lcom/ironsource/u4$c;-><init>()V

    sput-object v0, Lcom/ironsource/u4$c;->a:Lcom/ironsource/u4$c;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/u4;
    .locals 1

    .line 9
    sget-object v0, Lcom/ironsource/u4$b;->b:Lcom/ironsource/u4$b;

    return-object v0
.end method

.method public final a(Lcom/ironsource/m7;)Lcom/ironsource/u4;
    .locals 3

    const-string v0, "featureFlag"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lcom/ironsource/m7;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    new-instance v0, Lcom/ironsource/j7;

    invoke-direct {v0, p1}, Lcom/ironsource/j7;-><init>(Lcom/ironsource/m7;)V

    .line 3
    new-instance p1, Lcom/ironsource/zg$b;

    invoke-direct {p1}, Lcom/ironsource/zg$b;-><init>()V

    .line 4
    invoke-virtual {v0}, Lcom/ironsource/j7;->a()J

    move-result-wide v1

    invoke-virtual {p1, v1, v2}, Lcom/ironsource/zg$b;->b(J)V

    .line 5
    invoke-virtual {v0}, Lcom/ironsource/j7;->a()J

    move-result-wide v1

    invoke-virtual {p1, v1, v2}, Lcom/ironsource/zg$b;->a(J)V

    .line 6
    new-instance v1, Lcom/ironsource/zg$d;

    invoke-direct {v1}, Lcom/ironsource/zg$d;-><init>()V

    invoke-virtual {v1, p1}, Lcom/ironsource/zg$d;->a(Lcom/ironsource/zg$b;)Lcom/ironsource/zg;

    move-result-object p1

    .line 7
    new-instance v1, Lcom/ironsource/u4$a;

    invoke-direct {v1, v0, p1}, Lcom/ironsource/u4$a;-><init>(Lcom/ironsource/k7;Lcom/ironsource/zg;)V

    return-object v1

    .line 8
    :cond_0
    sget-object p1, Lcom/ironsource/u4$b;->b:Lcom/ironsource/u4$b;

    return-object p1
.end method
